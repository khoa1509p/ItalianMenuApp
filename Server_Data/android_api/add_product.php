<?php
// Kết nối Database (Giống hệt file api.php của bạn)
$host = "localhost";
$user = "root";
$password = "";
$database = "goods";

$conn = new mysqli($host, $user, $password, $database);
if ($conn->connect_error) {
    die("Kết nối thất bại: " . $conn->connect_error);
}

// Thiết lập để trả về chuẩn JSON và hỗ trợ tiếng Việt
header('Content-Type: application/json; charset=utf-8');

// Kiểm tra xem có dữ liệu POST gửi lên không
if(isset($_POST['ProductName']) && isset($_POST['ProductDescription']) && isset($_POST['ProductPrice'])) {
    
    $name = $_POST['ProductName'];
    $desc = $_POST['ProductDescription'];
    $price = $_POST['ProductPrice'];

    // Câu lệnh SQL để thêm dữ liệu vào bảng product
    $sql = "INSERT INTO product (ProductName, ProductDescription, ProductPrice) VALUES ('$name', '$desc', '$price')";

    if ($conn->query($sql) === TRUE) {
        echo json_encode(["status" => "success", "message" => "Đã thêm món ăn thành công!"]);
    } else {
        echo json_encode(["status" => "error", "message" => "Lỗi: " . $conn->error]);
    }
} else {
    echo json_encode(["status" => "error", "message" => "Vui lòng điền đầy đủ thông tin"]);
}

$conn->close();
?>