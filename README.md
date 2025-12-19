# Rapid Ambulance Service

A comprehensive emergency medical response system built with Spring Boot, featuring real-time GPS tracking, AI-powered health assistance, and emergency dispatch capabilities.

## 🚑 Features

### Core Functionality
- **Ambulance Fleet Management**: Complete CRUD operations for ambulance tracking
- **Real-time GPS Tracking**: Live location updates and status monitoring
- **Emergency Booking System**: Patient booking with priority classification
- **AI Health Tutor**: Symptom analysis and medical advice generation
- **SOS Emergency Dispatch**: Automated emergency alert processing
- **Customer Testimonials**: Feedback collection and management system

### Technical Features
- **RESTful API**: Comprehensive REST endpoints for all operations
- **Database Integration**: JPA/Hibernate with MySQL support
- **Security**: JWT-based authentication and authorization
- **WebSocket Support**: Real-time communication capabilities
- **CORS Configuration**: Cross-origin resource sharing enabled
- **Comprehensive Testing**: Unit and integration tests included

## 🛠️ Technology Stack

- **Backend**: Spring Boot 3.2.0
- **Database**: MySQL (Production) / H2 (Development)
- **ORM**: Hibernate/JPA
- **Security**: Spring Security with JWT
- **Build Tool**: Maven
- **Testing**: JUnit 5, Spring Boot Test
- **Documentation**: REST API with comprehensive examples

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+ (for production)
- Git

## 🚀 Quick Start

### Local Development Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/rapid-ambulance-service.git
   cd rapid-ambulance-service
   ```

2. **Configure Database**
   - For development (H2): No configuration needed
   - For production: Update `application-prod.properties` with MySQL credentials

3. **Build the application**
   ```bash
   cd backend
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

5. **Access the application**
   - API Base URL: `http://localhost:8082`
   - H2 Console (dev): `http://localhost:8082/h2-console`

## 📚 API Documentation

### Ambulance Management
```bash
# Get all ambulances
GET /api/ambulances

# Create new ambulance
POST /api/ambulances
Content-Type: application/json
{
  "vehicleNumber": "AMB-001",
  "type": "BASIC",
  "status": "AVAILABLE"
}

# Update ambulance GPS location (Real-time tracking)
PUT /api/ambulances/{id}/location
Content-Type: application/json

# Simple location update (latitude and longitude required)
{
  "latitude": 28.6139,
  "longitude": 77.2090
}

# Location update with status change
{
  "latitude": 28.6139,
  "longitude": 77.2090,
  "status": "BUSY"
}

# Response
{
  "message": "GPS location updated successfully",
  "ambulance": {
    "id": 1,
    "vehicleNumber": "AMB-001",
    "latitude": 28.6139,
    "longitude": 77.2090,
    "status": "BUSY"
  }
}

# Get available ambulances
GET /api/ambulances/available
```

### Emergency Booking System
```bash
# Create emergency booking
POST /api/bookings
Content-Type: application/json
{
  "name": "John Doe",
  "phone": "+91-9876543210",
  "email": "john.doe@example.com",
  "type": "EMERGENCY",
  "subject": "Heart Attack",
  "message": "Patient experiencing severe chest pain"
}

# Get bookings by type
GET /api/bookings/type/{type}
```

### AI Health Tutor
```bash
# Get health advice
POST /api/health/query
Content-Type: application/json
{
  "symptoms": "chest pain, shortness of breath",
  "age": "45",
  "gender": "male"
}

# Get supported conditions
GET /api/health/conditions
```

### SOS Emergency Service
```bash
# Dispatch emergency alert
POST /api/sos/alert
Content-Type: application/json
{
  "location": "Connaught Place, Delhi",
  "emergencyType": "HEART_ATTACK",
  "description": "Patient collapsed with severe chest pain",
  "phone": "+91-9876543210"
}
```

### Customer Testimonials
```bash
# Create testimonial
POST /api/testimonials
Content-Type: application/json
{
  "author": "Sarah Johnson",
  "quote": "The rapid ambulance service saved my father's life",
  "source": "Patient Family"
}

# Get all testimonials
GET /api/testimonials
```

## 🧪 Testing

### Run Unit Tests
```bash
mvn test
```

### Run Integration Tests
```bash
mvn verify
```

### API Testing Examples
The project includes comprehensive API testing examples in the test files:
- `test_ambulance.json` - Ambulance creation data
- `test_booking.json` - Emergency booking data
- `test_update_ambulance.json` - Location update data

## 🔧 Configuration

### Environment Variables
```bash
# Database Configuration
DB_HOST=localhost
DB_PORT=3306
DB_NAME=rapid_ambulance_db
DB_USERNAME=your_db_user
DB_PASSWORD=your_db_password

# JWT Configuration
JWT_SECRET=your_jwt_secret_key
JWT_EXPIRATION=86400000

# Server Configuration
PORT=8080
CORS_ORIGINS=https://your-frontend-domain.com
```

### Application Profiles
- `default`: Development with H2 database
- `prod`: Production with MySQL database

## 🚀 Deployment

### Docker Deployment
```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar","--spring.profiles.active=prod"]
```

### Cloud Deployment
The application is ready for deployment on:
- AWS (EC2, Elastic Beanstalk, ECS)
- Google Cloud Platform (App Engine, Cloud Run)
- Microsoft Azure (App Service)
- Heroku
- DigitalOcean App Platform

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 📞 Support

For support and questions:
- Create an issue in this repository
- Contact: support@rapidambulance.com

## 🔄 Version History

- **v1.0.0** - Initial release with core ambulance management features
- GPS tracking system
- Emergency booking system
- AI health tutor integration
- SOS emergency dispatch
- Customer testimonials system

---

**Built with ❤️ for emergency medical response systems**
