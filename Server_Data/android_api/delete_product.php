<?php
$conn = new mysqli("localhost", "root", "", "goods");

// Kiểm tra kết nối
if ($conn->connect_error) {
    die("Kết nối thất bại: " . $conn->connect_error);
}

// Kiểm tra xem Android có gửi ProductID lên không
if(isset($_POST['ProductID'])) {
    $id = $_POST['ProductID'];
    
    // Ép kiểu ID sang số nguyên để an toàn
    $id = intval($id);
    
    $sql = "DELETE FROM product WHERE id = $id";

    if ($conn->query($sql) === TRUE) {
        echo "Success";
    } else {
        echo "Error: " . $conn->error;
    }
} else {
    echo "Không nhận được ProductID";
}

$conn->close();
?>