# Simple Task Management System

## ข้อกำหนดเบื้องต้น (Prerequisites)

- JDK 18+
- Maven 3.8+
- 
## การติดตั้ง Backend (Java Spring Boot)

### 1. Clone โปรเจค Backend
```bash
git clone <backend-repository-url>
cd simple-task-management-system-be
```

### 2. ตรวจสอบ Java Version
```bash
java -version
# ควรแสดง: openjdk version "18.x.x" หรือสูงกว่า
```

### 3. Build และ Run ด้วย Maven
```bash
# Build project
mvn clean install

# Run application
mvn spring-boot:run
```

### 4. ตรวจสอบ API
Backend จะรันที่ `http://localhost:8080`

ทดสอบ API:
```bash
curl http://localhost:8080/api/tasks
```