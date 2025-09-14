# Spring Boot Demo Project

Đây là một Spring Boot project phức tạp được thiết kế để test tool parse project thành knowledge graph. Project bao gồm nhiều design patterns và các thành phần khác nhau.

## Cấu trúc Project

### Entities
- **User**: Quản lý người dùng với các role và status khác nhau
- **Product**: Quản lý sản phẩm với categories và stock
- **Order**: Quản lý đơn hàng với status và payment status
- **OrderItem**: Chi tiết các sản phẩm trong đơn hàng
- **Notification**: Hệ thống thông báo
- **OrderEvent**: Lưu trữ các sự kiện của đơn hàng

### Design Patterns
1. **Repository Pattern**: JPA repositories cho data access
2. **Strategy Pattern**: Pricing strategies (Standard, VIP, Bulk)
3. **Factory Pattern**: ServiceFactory để tạo các service instances
4. **Observer Pattern**: Event listeners và publishers
5. **Event-Driven Architecture**: Kafka integration

### Services
- **OrderService**: Quản lý đơn hàng với complex business logic
- **UserService**: Quản lý người dùng
- **NotificationService**: Hệ thống thông báo
- **PricingStrategy**: Các chiến lược tính giá khác nhau

### Controllers
- **OrderController**: REST APIs cho đơn hàng
- **UserController**: REST APIs cho người dùng
- **ProductController**: REST APIs cho sản phẩm
- **NotificationController**: REST APIs cho thông báo

### Event System
- **Kafka Integration**: Event publishing và consuming
- **Spring Events**: Observer pattern implementation
- **Event Consumers**: Xử lý các events từ Kafka

## Cách chạy

1. **Prerequisites**:
   - Java 17+
   - Maven 3.6+
   - Kafka (optional, có thể chạy mà không cần Kafka)

2. **Chạy application**:
   ```bash
   mvn spring-boot:run
   ```

3. **Access H2 Console**:
   - URL: http://localhost:8080/h2-console
   - JDBC URL: jdbc:h2:mem:testdb
   - Username: sa
   - Password: password

## API Endpoints

### Users
- `POST /api/users` - Tạo user mới
- `GET /api/users/username/{username}` - Lấy user theo username
- `GET /api/users/role/{role}` - Lấy users theo role
- `PUT /api/users/{userId}/status` - Cập nhật status
- `PUT /api/users/{userId}/role` - Cập nhật role

### Products
- `POST /api/products` - Tạo product mới
- `GET /api/products` - Lấy tất cả products
- `GET /api/products/category/{category}` - Lấy products theo category
- `GET /api/products/available` - Lấy products có sẵn
- `GET /api/products/search?keyword={keyword}` - Tìm kiếm products

### Orders
- `POST /api/orders` - Tạo order mới
- `GET /api/orders/user/{userId}` - Lấy orders của user
- `PUT /api/orders/{orderId}/status` - Cập nhật order status
- `PUT /api/orders/{orderId}/payment` - Xử lý payment

### Notifications
- `GET /api/notifications/user/{userId}` - Lấy notifications của user
- `GET /api/notifications/user/{userId}/unread` - Lấy unread notifications
- `PUT /api/notifications/{notificationId}/read` - Đánh dấu đã đọc

## Features

### Complex Business Logic
- **Pricing Strategies**: Tự động áp dụng discount dựa trên user role và order amount
- **Event-Driven**: Tự động gửi notifications khi có thay đổi
- **Transaction Management**: Đảm bảo data consistency
- **Error Handling**: Comprehensive error handling

### Event System
- **Kafka Events**: Order, User, Notification events
- **Spring Events**: Observer pattern implementation
- **Event Consumers**: Xử lý events từ Kafka topics

### Database
- **H2 In-Memory**: Database cho development
- **JPA/Hibernate**: ORM với complex relationships
- **Sample Data**: Dữ liệu mẫu để test

## Testing với Knowledge Graph Tool

Project này được thiết kế để test các tool parse project thành knowledge graph với:

1. **Complex Relationships**: Nhiều entities với relationships phức tạp
2. **Design Patterns**: Nhiều patterns khác nhau
3. **Event-Driven Architecture**: Kafka và Spring events
4. **Business Logic**: Complex business rules và workflows
5. **API Layer**: RESTful APIs với multiple endpoints
6. **Configuration**: Multiple configuration classes
7. **Dependencies**: External dependencies (Kafka, H2, etc.)

## Notes

- Project sử dụng H2 in-memory database, data sẽ mất khi restart
- Kafka integration là optional, có thể chạy mà không cần Kafka
- Tất cả APIs đều có logging để dễ debug
- Project có sample data để test ngay
