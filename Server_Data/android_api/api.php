<?php
// 1. Cấu hình Header để cho phép Android gọi API và nhận dữ liệu JSON
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=UTF-8");
header("Access-Control-Allow-Methods: GET, POST, PUT, DELETE");
header("Access-Control-Max-Age: 3600");
header("Access-Control-Allow-Headers: Content-Type, Access-Control-Allow-Headers, Authorization, X-Requested-With");

// 2. Thông tin kết nối CSDL MySQL (XAMPP mặc định là root và mật khẩu rỗng)
$host = "localhost";
$db_name = "goods";
$username = "root"; 
$password = "";     

// Kết nối CSDL bằng PDO
try {
    $conn = new PDO("mysql:host=" . $host . ";dbname=" . $db_name, $username, $password);
    $conn->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
    // Set charset UTF-8 để hiển thị tiếng Việt (Pizza Hải Sản, Mỳ Ý...) không bị lỗi font
    $conn->exec("set names utf8");
} catch(PDOException $exception) {
    echo json_encode(["status" => "error", "message" => "Lỗi kết nối CSDL: " . $exception->getMessage()]);
    exit();
}

// 3. Kiểm tra Android đang muốn làm gì (Đọc, Thêm, Sửa hay Xóa?)
$method = $_SERVER['REQUEST_METHOD'];
$data = json_decode(file_get_contents("php://input"));

switch($method) {
    case 'GET':
        // Lấy danh sách toàn bộ món ăn
        $stmt = $conn->prepare("SELECT id, ProductName, ProductDescription, ProductPrice FROM product ORDER BY id DESC");
        $stmt->execute();
        $products = $stmt->fetchAll(PDO::FETCH_ASSOC);
        echo json_encode($products);
        break;

    case 'POST':
        // Thêm một món ăn mới
        if(!empty($data->ProductName) && !empty($data->ProductPrice)) {
            $stmt = $conn->prepare("INSERT INTO product (ProductName, ProductDescription, ProductPrice) VALUES (:name, :desc, :price)");
            $stmt->bindParam(":name", $data->ProductName);
            $stmt->bindParam(":desc", $data->ProductDescription);
            $stmt->bindParam(":price", $data->ProductPrice);
            
            if($stmt->execute()) {
                echo json_encode(["status" => "success", "message" => "Thêm món ăn thành công."]);
            } else {
                echo json_encode(["status" => "error", "message" => "Lỗi hệ thống, không thể thêm."]);
            }
        } else {
            echo json_encode(["status" => "error", "message" => "Thiếu thông tin món ăn."]);
        }
        break;

    case 'PUT':
        // Sửa thông tin món ăn (khi có ID)
        if(!empty($data->id) && !empty($data->ProductName)) {
            $stmt = $conn->prepare("UPDATE product SET ProductName = :name, ProductDescription = :desc, ProductPrice = :price WHERE id = :id");
            $stmt->bindParam(":id", $data->id);
            $stmt->bindParam(":name", $data->ProductName);
            $stmt->bindParam(":desc", $data->ProductDescription);
            $stmt->bindParam(":price", $data->ProductPrice);
            
            if($stmt->execute()) {
                echo json_encode(["status" => "success", "message" => "Cập nhật thành công."]);
            } else {
                echo json_encode(["status" => "error", "message" => "Lỗi hệ thống, không thể cập nhật."]);
            }
        } else {
            echo json_encode(["status" => "error", "message" => "Thiếu ID hoặc Tên món ăn."]);
        }
        break;

    case 'DELETE':
        // Xóa món ăn
        if(!empty($data->id)) {
            $stmt = $conn->prepare("DELETE FROM product WHERE id = :id");
            $stmt->bindParam(":id", $data->id);
            
            if($stmt->execute()) {
                echo json_encode(["status" => "success", "message" => "Xóa món ăn thành công."]);
            } else {
                echo json_encode(["status" => "error", "message" => "Lỗi hệ thống, không thể xóa."]);
            }
        } else {
            echo json_encode(["status" => "error", "message" => "Thiếu mã món ăn cần xóa."]);
        }
        break;
        
    default:
        echo json_encode(["status" => "error", "message" => "Phương thức không được hỗ trợ."]);
        break;
}
?>