# SIDA MVP - Quick Start Guide

## 🚀 Overview

This is the Minimum Viable Product (MVP) implementation of SIDA (Synthetic Identity Defense AI) as a Java Spring Boot microservice.

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker (optional, for containerized deployment)

## 🏃 Running the Application

### Option 1: Using Maven

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

### Option 2: Using Docker

```bash
# Build and run with Docker Compose
docker-compose up --build
```

### Option 3: Run JAR directly

```bash
# Build the JAR
mvn clean package

# Run the JAR
java -jar target/sida-service-1.0.0-SNAPSHOT.jar
```

## 📡 API Endpoints

Once running, the service will be available at `http://localhost:8080`

### Swagger UI
Access the interactive API documentation:
- **URL**: http://localhost:8080/swagger-ui.html

### Health Check
```bash
curl http://localhost:8080/api/v1/verify/health
```

### Identity Verification API

**Endpoint**: `POST /api/v1/verify/identity`

**Example Request**:
```bash
curl -X POST http://localhost:8080/api/v1/verify/identity \
  -H "Content-Type: application/json" \
  -d '{
    "sessionId": "test-session-123",
    "identityData": {
      "name": "John Doe",
      "ssn": "123-45-6789",
      "dateOfBirth": "1990-01-01",
      "email": "john.doe@example.com",
      "phoneNumber": "5551234567",
      "address": {
        "street": "123 Main St",
        "city": "New York",
        "state": "NY",
        "zipCode": "10001",
        "country": "USA"
      }
    },
    "behavioralData": {
      "sessionDuration": 25000,
      "clickCount": 45,
      "mouseMovements": [
        {"timestamp": 100, "x": 150, "y": 200, "action": "move"},
        {"timestamp": 200, "x": 160, "y": 210, "action": "move"}
      ],
      "typingPatterns": [
        {"key": "j", "timestamp": 1000, "duration": 85},
        {"key": "o", "timestamp": 1150, "duration": 92}
      ]
    },
    "documentType": "drivers_license",
    "documentImageBase64": "base64_encoded_image_data_here"
  }'
```

**Example Response**:
```json
{
  "verificationId": "uuid-here",
  "syntheticProbability": 0.15,
  "riskScore": 25,
  "decision": "APPROVE",
  "factors": [
    {
      "category": "behavioral",
      "score": 20,
      "signals": [],
      "description": "Analysis of user interaction patterns"
    },
    {
      "category": "identity_consistency",
      "score": 15,
      "signals": [],
      "description": "Identity data consistency checks"
    },
    {
      "category": "document",
      "score": 30,
      "signals": [],
      "description": "Document authenticity verification"
    }
  ],
  "recommendedActions": ["proceed_with_account_opening"],
  "explainability": {
    "overall_risk_score": 25,
    "risk_level": "LOW",
    "component_scores": {
      "behavioral": 20,
      "identity_consistency": 15,
      "document": 30
    },
    "model_version": "1.0.0-mvp",
    "detection_method": "rule_based"
  },
  "processingTimeMs": 45
}
```

## 🧪 Running Tests

```bash
mvn test
```

## 📊 Key Features Implemented

### ✅ Core Detection Capabilities
- **Behavioral Biometrics Analysis**: Mouse movement and typing pattern analysis
- **Identity Consistency Checks**: Detection of suspicious identity patterns
- **Document Verification**: Basic document authenticity checks
- **Risk Scoring**: Multi-dimensional risk assessment
- **Decision Engine**: Automated approve/review/decline decisions

### ✅ Detection Patterns
- Bot-like mouse movements (too linear)
- Suspicious typing patterns (too consistent)
- Invalid SSN ranges
- Numbers in names
- Email aliases and patterns
- Repetitive phone numbers
- Session duration anomalies

### ✅ API Features
- RESTful API with JSON
- Input validation
- Swagger/OpenAPI documentation
- Health check endpoints
- Actuator metrics

## 🎯 Decision Logic

The MVP uses a weighted risk scoring system:

- **Behavioral Score (40% weight)**: Analyzes user interaction patterns
- **Identity Consistency (35% weight)**: Checks for suspicious identity data
- **Document Score (25% weight)**: Basic document verification

**Decision Thresholds**:
- Risk Score < 30: **APPROVE**
- Risk Score 30-69: **REVIEW** (manual review required)
- Risk Score ≥ 70: **DECLINE**

## 🔍 What's Different from Production?

This MVP uses **rule-based detection** instead of ML models:
- ✅ Fast to implement and test
- ✅ Explainable and transparent
- ✅ No training data required
- ⚠️ Less accurate than ML models
- ⚠️ Can't learn from new patterns

**Future Production Features**:
- Graph Neural Networks for relationship mapping
- Deep learning models for deepfake detection
- Federated learning across institutions
- Real-time database integration
- Consortium intelligence sharing

## 📈 Performance

The MVP is optimized for:
- **Response Time**: < 100ms for most requests
- **Throughput**: 1000+ requests/second
- **Memory**: ~512MB heap recommended

## 🔐 Security Notes

For MVP demonstration purposes. In production, add:
- OAuth2/JWT authentication
- Rate limiting
- Input sanitization
- Encryption at rest
- HTTPS/TLS
- API key management

## 🐛 Troubleshooting

### Port 8080 already in use
```bash
# Change port in application.yml or use:
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

### Maven dependency issues
```bash
# Clear local repo and rebuild
mvn clean install -U
```

## 📞 Support

- **Documentation**: See README.md and TECHNICAL_SPECS.md
- **API Docs**: http://localhost:8080/swagger-ui.html
- **GitHub**: https://github.com/hoodini/nice-actimize-sida

## 🎓 Next Steps

1. **Test the API**: Use Swagger UI or curl to test verification
2. **Review the Code**: Check the detection logic in `SyntheticIdentityDetectionService`
3. **Customize Rules**: Adjust thresholds and detection patterns
4. **Add Features**: Implement additional detection capabilities
5. **Scale Up**: Add database, caching, and ML models

---

**SIDA MVP** - Built with ❤️ for financial crime prevention
