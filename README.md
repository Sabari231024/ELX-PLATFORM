# ELX Platform

A modern, full-stack e-commerce platform built with Spring Boot backend and React frontend, designed to provide a seamless shopping experience with comprehensive product management capabilities.

## 🚀 Project Overview

ELX Platform is a comprehensive e-commerce solution that combines the power of Spring Boot for robust backend services with a modern React frontend for an intuitive user experience. The platform supports full CRUD operations for products, image handling, shopping cart functionality, and responsive design.

## 🏗️ Architecture

The project follows a modern microservices architecture with clear separation of concerns:

- **Backend**: Spring Boot 3.5.5 with Java 21
- **Frontend**: React 18 with Vite build tool
- **Database**: H2 in-memory database (configurable for production)
- **API**: RESTful API with cross-origin support

## 📁 Project Structure

```
ELX-Platform/
├── ELX-backend/                 # Spring Boot Backend
│   ├── src/main/java/com/sabs/ELX_backend/
│   │   ├── Controllers/         # REST API Controllers
│   │   ├── Models/              # JPA Entities
│   │   ├── Services/            # Business Logic Layer
│   │   ├── Repository/          # Data Access Layer
│   │   └── ElxBackendApplication.java
│   ├── src/main/resources/
│   │   ├── application.properties
│   │   └── data.sql1
│   └── pom.xml
├── frontend/                    # React Frontend
│   ├── src/
│   │   ├── components/          # React Components
│   │   ├── Context/             # React Context for State Management
│   │   ├── assets/              # Static Assets
│   │   ├── App.jsx              # Main Application Component
│   │   └── main.jsx             # Application Entry Point
│   ├── package.json
│   └── vite.config.js
└── README.md
```

## 🛠️ Technology Stack

### Backend
- **Spring Boot 3.5.5** - Main framework
- **Java 21** - Programming language
- **Spring Data JPA** - Data persistence
- **H2 Database** - In-memory database
- **Lombok** - Code generation
- **Apache Tika** - File processing
- **Maven** - Build tool

### Frontend
- **React 18** - UI framework
- **Vite** - Build tool and dev server
- **Bootstrap 5** - CSS framework
- **React Router** - Client-side routing
- **Axios** - HTTP client
- **Sass** - CSS preprocessor

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- Node.js 18 or higher
- Maven 3.6 or higher

### Backend Setup

1. **Navigate to backend directory:**
   ```bash
   cd ELX-backend
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

The backend will start on `http://localhost:8080`

### Frontend Setup

1. **Navigate to frontend directory:**
   ```bash
   cd frontend
   ```

2. **Install dependencies:**
   ```bash
   npm install
   ```

3. **Start development server:**
   ```bash
   npm run dev
   ```

The frontend will start on `http://localhost:5173`

## 📊 API Endpoints

### Product Management
- `GET /api/products` - Get all products
- `GET /api/product/{id}` - Get product by ID
- `POST /api/product` - Add new product (with image)
- `PUT /api/product/{id}` - Update product
- `DELETE /api/product/{id}` - Delete product
- `GET /api/product/search?keyword={keyword}` - Search products
- `GET /api/product/{productId}/image` - Get product image

### Features
- **Cross-Origin Support**: API supports CORS for frontend integration
- **Image Handling**: Supports multipart file uploads with byte array storage
- **Search Functionality**: Keyword-based product search
- **CRUD Operations**: Complete product lifecycle management

## 🎯 Key Features

### Backend Features
- **Product Management**: Full CRUD operations for products
- **Image Storage**: Binary image storage with metadata
- **Search Capability**: Keyword-based product search
- **Database Integration**: JPA with H2 database
- **RESTful API**: Clean, REST-compliant endpoints

### Frontend Features
- **Responsive Design**: Bootstrap-based responsive UI
- **Product Catalog**: Display products with filtering
- **Shopping Cart**: Add/remove products with quantity management
- **Product Management**: Add, update, and delete products
- **Image Upload**: Product image management
- **Category Filtering**: Filter products by category

## 🗄️ Database Schema

### Product Entity
- `id` - Primary key (auto-generated)
- `name` - Product name
- `description` - Product description
- `brand` - Product brand
- `price` - Product price (BigDecimal)
- `category` - Product category
- `realeasDate` - Product release date
- `productAvailable` - Availability status
- `stockQuantity` - Available stock
- `imageName` - Image filename
- `imageType` - Image MIME type
- `imageData` - Binary image data (LOB)

## 🔧 Configuration

### Backend Configuration (`application.properties`)
```properties
spring.application.name=ELX-backend
spring.datasource.url=jdbc:h2:mem:sabu
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update
spring.jpa.defer-datasource-initialization=true
```

### Frontend Configuration
- **Build Tool**: Vite with React SWC plugin
- **Styling**: Bootstrap 5 with custom CSS
- **State Management**: React Context API
- **Routing**: React Router DOM

## 🚀 Development Workflow

1. **Backend Development**: Use Spring Boot DevTools for hot reloading
2. **Frontend Development**: Vite provides fast HMR (Hot Module Replacement)
3. **Database**: H2 in-memory database for development (can be configured for production)
4. **API Testing**: Use tools like Postman or curl to test endpoints

## 📱 UI Components

- **Navbar**: Navigation with category selection
- **Home**: Product catalog with filtering
- **Product**: Individual product display
- **Cart**: Shopping cart management
- **AddProduct**: Product creation form
- **UpdateProduct**: Product editing form
- **CheckoutPopup**: Checkout process

## 🔒 Security Considerations

- **CORS Configuration**: Backend configured for cross-origin requests
- **Input Validation**: Request parameter validation
- **Error Handling**: Comprehensive error responses
- **File Upload Security**: Multipart file handling

## 🚀 Deployment

### Backend Deployment
- Build JAR file: `mvn clean package`
- Run JAR: `java -jar target/ELX-backend-0.0.1-SNAPSHOT.jar`

### Frontend Deployment
- Build production: `npm run build`
- Deploy `dist/` folder to web server

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📝 License

This project is licensed under the MIT License.

## 👥 Team

- **Backend Developer**: Spring Boot expertise
- **Frontend Developer**: React and modern web technologies
- **Full-Stack Integration**: Seamless API integration

## 🔮 Future Enhancements

- User authentication and authorization
- Payment gateway integration
- Order management system
- Inventory tracking
- Analytics dashboard
- Mobile app development
- Multi-language support
- Advanced search and filtering

## 📞 Support

For questions and support, please open an issue in the repository or contact the development team.

---

**ELX Platform** - Empowering e-commerce with modern technology stack and robust architecture. 