# Bài 2 - Thiết kế trang danh sách món ăn động

## 1. Cấu trúc đối tượng Dish

Đối tượng `Dish` được đặt trong package `com.restaurant.common` để tái sử dụng cho các bài sau.

### Thuộc tính:
- `id`: mã định danh món ăn
- `name`: tên món ăn
- `price`: giá món ăn
- `isAvailable`: trạng thái còn hàng hay hết hàng

## 2. Luồng Input / Output

### Input:
Người dùng truy cập đường dẫn:
`/bai2/dishes`

### Xử lý:
1. `DishController` nhận request từ người dùng.
2. Controller gọi `DishService.getAllDishes()` để lấy danh sách món ăn.
3. Service trả về `List<Dish>`.
4. Controller đưa dữ liệu vào `Model` với tên là `dishes`.
5. Controller trả về View `dish-list`.
6. Thymeleaf render file `dish-list.html`.

### Output:
- Nếu danh sách có dữ liệu: hiển thị bảng món ăn.
- Nếu `dishes` là `null` hoặc rỗng: hiển thị thông báo:
  `Hiện tại nhà hàng đang cập nhật thực đơn, vui lòng quay lại sau`

## 3. Sơ đồ I/O

```text
Người dùng
   ↓
GET /bai2/dishes
   ↓
DishController
   ↓
DishService
   ↓
List<Dish>
   ↓
Model (attribute: dishes)
   ↓
dish-list.html
   ↓
Giao diện danh sách món ăn