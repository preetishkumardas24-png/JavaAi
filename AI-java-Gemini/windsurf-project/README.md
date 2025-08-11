# 🤖 Spring AI Application with Google Gemini

A modern Spring Boot application powered by Google Gemini AI, providing intelligent chat, text summarization, and translation capabilities through a beautiful web interface.

## ✨ Features

- **💬 AI Chat**: Interactive conversations with Google Gemini
- **📝 Text Summarization**: Intelligent text summarization
- **🌍 Translation**: Multi-language text translation
- **🎨 Modern UI**: Beautiful, responsive web interface
- **🔧 RESTful API**: Well-structured REST endpoints
- **⚡ Real-time**: Instant AI responses

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Google AI Studio API Key (Get it from [Google AI Studio](https://makersuite.google.com/app/apikey))

### Installation

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd windsurf-project
   ```

2. **Configure your Gemini API Key**
   
   Option 1: Environment Variable (Recommended)
   ```bash
   export GEMINI_API_KEY=your-actual-gemini-api-key
   ```
   
   Option 2: Update application.properties
   ```properties
   spring.ai.vertex.ai.gemini.api-key=your-actual-gemini-api-key
   ```

3. **Build and run the application**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Access the application**
   - Web Interface: http://localhost:8080
   - API Status: http://localhost:8080/api/status

## 🔧 Configuration

### Application Properties

```properties
# Google Gemini Configuration
spring.ai.vertex.ai.gemini.api-key=${GEMINI_API_KEY:your-gemini-api-key-here}
spring.ai.vertex.ai.gemini.chat.options.model=gemini-pro
spring.ai.vertex.ai.gemini.chat.options.temperature=0.7

# Server Configuration
server.port=8080

# Logging
logging.level.org.springframework.ai=DEBUG
logging.level.org.springframework.ai.vertex=DEBUG
```

### Available Models

- `gemini-pro`: Text generation and chat
- `gemini-pro-vision`: Text and image understanding (future enhancement)

## 📡 API Endpoints

### Chat
```http
POST /api/ai/chat
Content-Type: application/json

{
  "message": "Hello, how are you?"
}
```

### Text Summarization
```http
POST /api/ai/summarize
Content-Type: application/json

{
  "text": "Your long text to summarize..."
}
```

### Translation
```http
POST /api/ai/translate
Content-Type: application/json

{
  "text": "Hello world",
  "targetLanguage": "Spanish"
}
```

### Available Models
```http
GET /api/ai/models
```

### Application Status
```http
GET /api/status
```

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/com/example/
│   │   ├── SpringbootAppApplication.java    # Main application class
│   │   ├── controller/
│   │   │   ├── AIController.java           # AI endpoints
│   │   │   └── HelloController.java        # Basic endpoints
│   │   └── service/
│   │       └── AIService.java              # AI business logic
│   └── resources/
│       ├── application.properties          # Configuration
│       └── static/
│           └── index.html                  # Web interface
```

## 🛠️ Dependencies

- **Spring Boot 3.2.0**: Core framework
- **Spring AI 0.8.1**: AI integration framework
- **Spring AI Vertex AI Gemini**: Google Gemini integration
- **Spring Web**: REST API support

## 🎨 Web Interface Features

- **Responsive Design**: Works on desktop and mobile
- **Real-time Feedback**: Loading indicators and status updates
- **Error Handling**: User-friendly error messages
- **Modern UI**: Beautiful gradients and animations
- **Multi-feature Layout**: Organized feature cards

## 🔒 Security Notes

- Never commit your API key to version control
- Use environment variables for production deployments
- Consider implementing rate limiting for production use
- Add authentication for sensitive deployments

## 🚀 Deployment

### Local Development
```bash
mvn spring-boot:run
```

### Production Build
```bash
mvn clean package
java -jar target/springboot-app-0.0.1-SNAPSHOT.jar
```

### Docker (Optional)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/springboot-app-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📝 License

This project is licensed under the MIT License.

## 🆘 Troubleshooting

### Common Issues

1. **API Key Issues**
   - Ensure your Gemini API key is valid
   - Check environment variable is set correctly
   - Verify API key has proper permissions

2. **Maven Build Issues**
   - Ensure Java 17+ is installed
   - Check Maven version (3.6+)
   - Clear Maven cache: `mvn clean`

3. **Connection Issues**
   - Check internet connectivity
   - Verify Google AI Studio service status
   - Check firewall settings

### Getting Help

- Check the application logs for detailed error messages
- Visit [Spring AI Documentation](https://docs.spring.io/spring-ai/reference/)
- Check [Google AI Studio Documentation](https://ai.google.dev/)

## 🎯 Future Enhancements

- [ ] Image analysis with Gemini Pro Vision
- [ ] Chat history and conversation management
- [ ] User authentication and authorization
- [ ] Rate limiting and usage analytics
- [ ] Additional AI models support
- [ ] Batch processing capabilities
- [ ] WebSocket support for real-time chat

---

**Enjoy building with Spring AI and Google Gemini! 🚀**
