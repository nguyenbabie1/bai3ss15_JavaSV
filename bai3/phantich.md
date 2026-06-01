Vì project hiện tại chưa tích hợp Spring Security (spring-boot-starter-security chưa được thêm vào).

Khi có request gửi đến:

GET /products

Spring Boot sẽ chuyển trực tiếp request đến:

@GetMapping("/products")
public List<String> getAllProducts() {
return Arrays.asList(
"Laptop Thinkpad",
"Mouse Logitech",
"Keyboard Akko");
}

mà không thực hiện bất kỳ bước xác thực nào.

Do đó:

Mọi người đều truy cập được /products.
Không cần username/password.
Dữ liệu sản phẩm bị công khai.

Nguyên nhân gốc rễ là ứng dụng chưa có cơ chế bảo mật và chưa cấu hình Spring Security để kiểm tra người dùng trước khi cho phép truy cập.