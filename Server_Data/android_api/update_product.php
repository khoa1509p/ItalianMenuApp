<?php
$conn = new mysqli("localhost", "root", "", "goods");

if(isset($_POST['ProductID'])) {
    $id = $_POST['ProductID'];
    $name = $_POST['ProductName'];
    $desc = $_POST['ProductDescription'];
    $price = $_POST['ProductPrice'];

    $sql = "UPDATE product SET 
            ProductName = '$name', 
            ProductDescription = '$desc', 
            ProductPrice = '$price' 
            WHERE ProductID = $id";

    if ($conn->query($sql) === TRUE) {
        echo "Success";
    } else {
        echo "Error: " . $conn->error;
    }
}
$conn->close();
?>