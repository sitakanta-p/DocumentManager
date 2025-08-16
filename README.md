# Document Manager

A comprehensive document management system built with Spring Boot that allows users to upload, organize, and manage their documents with ease.

## Features

- **Document Upload**: Upload various file types (PDF, Word, Excel, PowerPoint, Images, Text files)
- **Document Management**: View, edit, and delete documents
- **Search Functionality**: Search documents by name, description, or filename
- **File Organization**: Organize documents with names and descriptions
- **Download Documents**: Download uploaded files
- **Beautiful UI**: Modern, responsive web interface using Bootstrap
- **Drag & Drop Upload**: Intuitive file upload with drag and drop support
- **File Statistics**: View total document count and storage usage

## Supported File Types

- PDF (.pdf)
- Microsoft Word (.doc, .docx)
- Microsoft Excel (.xls, .xlsx)
- Microsoft PowerPoint (.ppt, .pptx)
- Images (.jpg, .jpeg, .png, .gif)
- Text files (.txt)

## Technology Stack

- **Backend**: Spring Boot 3.1.2
- **Database**: H2 (In-memory for development)
- **ORM**: Spring Data JPA
- **Template Engine**: Thymeleaf
- **Frontend**: Bootstrap 5, Font Awesome, HTML5, CSS3, JavaScript
- **Build Tool**: Maven
- **Java Version**: 17

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Installation

1. **Clone or download the project**
   ```bash
   cd DocumentManager
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   Open your web browser and navigate to: `http://localhost:8080`

### Default Configuration

- **Server Port**: 8080
- **Database**: H2 in-memory database
- **Upload Directory**: `${user.home}/documents`
- **Max File Size**: 10MB
- **H2 Console**: Available at `http://localhost:8080/h2-console`
  - URL: `jdbc:h2:mem:documentdb`
  - Username: `sa`
  - Password: `password`

## Usage

### Adding Documents

1. Click on "Add Document" button or navigate to `/add`
2. Fill in the document name (required)
3. Add an optional description
4. Choose a file to upload (drag & drop supported)
5. Click "Upload Document"

### Managing Documents

- **View**: All documents are displayed on the home page with key information
- **Search**: Use the search bar to find documents by name, description, or filename
- **Edit**: Click the "Edit" button to modify document name and description
- **Download**: Click the "Download" button to download the original file
- **Delete**: Click the "Delete" button to remove a document permanently

### Search Features

The search functionality allows you to find documents by:
- Document name
- Description content
- Original filename

## Configuration

### File Upload Settings

You can modify file upload settings in `application.properties`:

```properties
# Maximum file size
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB

# Custom upload directory
app.upload.dir=${user.home}/documents
```

### Database Configuration

For production use, you can configure a persistent database:

```properties
# PostgreSQL example
spring.datasource.url=jdbc:postgresql://localhost:5432/documentdb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
```

## Project Structure

```
DocumentManager/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/documentmanager/
│   │   │       ├── DocumentManagerApplication.java
│   │   │       ├── config/
│   │   │       │   ├── DataInitializer.java
│   │   │       │   └── FileUploadConfig.java
│   │   │       ├── controller/
│   │   │       │   └── DocumentController.java
│   │   │       ├── model/
│   │   │       │   └── Document.java
│   │   │       ├── repository/
│   │   │       │   └── DocumentRepository.java
│   │   │       └── service/
│   │   │           └── DocumentService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           ├── index.html
│   │           ├── add-document.html
│   │           └── edit-document.html
│   └── test/
└── pom.xml
```

## API Endpoints

- `GET /` - Home page with document list
- `GET /add` - Add document form
- `POST /add` - Upload new document
- `GET /edit/{id}` - Edit document form
- `POST /edit/{id}` - Update document
- `POST /delete/{id}` - Delete document
- `GET /download/{id}` - Download document
- `GET /search` - Search documents

## Sample Data

The application comes with sample documents to help you get started:

1. **Welcome Guide** - A PDF guide for using the application
2. **Project Proposal** - A Word document with project details
3. **Meeting Notes** - A text file with meeting notes

## Future Enhancements

- User authentication and authorization
- Document versioning
- Document sharing and collaboration
- Advanced search with filters
- Document categories and tags
- Bulk operations
- Document preview functionality
- RESTful API for integration
- Docker containerization

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is open source and available under the MIT License.

## Support

For questions or issues, please create an issue in the project repository or contact the development team.

---

**Happy Document Managing! 📁**
