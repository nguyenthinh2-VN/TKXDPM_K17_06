# Nhân 2 Số - REST API & Web Application

Ứng dụng đã được chuyển đổi từ Swing Desktop sang REST API với Spring Boot và Web UI.

## 🏗️ Kiến trúc mới

```
HTTP Request (JSON)
    ↓
RestController (Spring Boot)
    ↓
Nhan2So (Business Logic)
    ↓
HTTP Response (JSON)
```

## 📋 Yêu cầu

- Java 17 hoặc cao hơn
- Maven 3.6+

## 🚀 Cách chạy

### 1. Build project
```bash
mvn clean install
```

### 2. Chạy ứng dụng
```bash
mvn spring-boot:run
```

Hoặc chạy file JAR:
```bash
java -jar target/tkxdpm-k17-06.jar
```

### 3. Truy cập

- **Web UI**: http://localhost:8080
- **API Health Check**: http://localhost:8080/api/health

## 🔌 API Endpoints

### POST /api/multiply
Nhân 2 số với nhau

**Request Body:**
```json
{
  "num1": 5,
  "num2": 3
}
```

**Response:**
```json
{
  "result": 15
}
```

**Ví dụ với curl:**
```bash
curl -X POST http://localhost:8080/api/multiply \
  -H "Content-Type: application/json" \
  -d '{"num1": 5, "num2": 3}'
```

**Ví dụ với PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/multiply" `
  -Method POST `
  -ContentType "application/json" `
  -Body '{"num1": 5, "num2": 3}'
```

### GET /api/health
Kiểm tra trạng thái API

**Response:**
```
API is running!
```

## 📁 Cấu trúc Project

```
src/main/java/
├── com/cgm/
│   ├── Application.java              # Spring Boot main class
│   └── controller/
│       └── Nhan2SoController.java    # REST Controller
├── nhan2so/
│   ├── Nhan2So.java                  # Business logic (không đổi)
│   ├── InputData.java                # Request DTO
│   └── OutputData.java               # Response DTO

src/main/resources/
└── static/
    └── index.html                     # Web UI

pom.xml                                # Spring Boot dependencies
```

## 🎨 Web UI Features

- Giao diện hiện đại với gradient design
- Responsive design
- Real-time validation
- Error handling
- Smooth animations

## 🔄 So sánh với kiến trúc cũ

### ❌ Đã loại bỏ (Swing Desktop)
- `GUIImpl` - Swing input dialogs
- `ResultDialogView` - Swing output dialogs
- `Publisher/Subscriber` - Observer pattern
- `Nhan2SoViewModel` - View model
- `InputBoundary.getNumber()` - Blocking input
- `OutputBoundary.present()` - GUI presentation

### ✅ Thêm mới (REST API)
- `Application.java` - Spring Boot entry point
- `Nhan2SoController` - REST endpoints
- `index.html` - Modern web UI
- JSON serialization/deserialization
- CORS support
- Health check endpoint

### ✅ Giữ nguyên
- `Nhan2So` - Business logic
- `InputData` - Data structure
- `OutputData` - Data structure
- Unit tests (có thể cập nhật)

## 🧪 Testing

### Test API với Browser
1. Mở http://localhost:8080
2. Nhập 2 số
3. Click "Tính toán"

### Test API với Postman
1. Import collection hoặc tạo request mới
2. POST http://localhost:8080/api/multiply
3. Body: `{"num1": 5, "num2": 3}`

## 📝 Notes

- API chạy trên port 8080 (mặc định)
- CORS đã được enable cho phép gọi từ mọi origin
- Web UI được serve từ `/static` folder
- Business logic (`Nhan2So`) không thay đổi, đảm bảo tính nhất quán

## 🔧 Configuration

Tạo file `application.properties` trong `src/main/resources` để tùy chỉnh:

```properties
# Server port
server.port=8080

# Application name
spring.application.name=nhan2so-api

# Logging
logging.level.com.cgm=DEBUG
```
