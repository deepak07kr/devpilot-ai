# DevPilot AI – Document-Based AI Assistant (RAG)

DevPilot AI is a Java-based AI-powered document assistant that allows users to upload documents, extract their content, perform semantic searches, and get context-aware answers using Retrieval-Augmented Generation (RAG).

The application combines Spring Boot, Spring AI, Ollama, and PostgreSQL with pgvector to provide document-based question answering using locally running AI models.

## 🚀 Features

- **Document Upload:** Upload PDF and TXT documents.
- **Text Extraction:** Extract text from PDFs using Apache PDFBox.
- **OCR Support:** Extract text from scanned PDFs using Tesseract OCR.
- **Text Chunking:** Divide extracted documents into smaller chunks.
- **Vector Embeddings:** Generate embeddings using the `nomic-embed-text` model.
- **Vector Storage:** Store document embeddings in PostgreSQL using pgvector.
- **Semantic Search:** Retrieve relevant document chunks based on user queries.
- **RAG-Based Chat:** Generate context-aware answers using retrieved document content.
- **Local AI Integration:** Run LLMs locally using Ollama and Qwen2.5 3B.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Backend framework |
| Spring AI | AI model integration |
| Ollama | Local LLM execution |
| Qwen2.5 3B | Chat model |
| nomic-embed-text | Embedding model |
| PostgreSQL | Database |
| pgvector | Vector storage and similarity search |
| Apache PDFBox | PDF text extraction |
| Tesseract OCR | Scanned document text extraction |
| Maven | Dependency management |
| Postman | API testing |

## 🏗️ Application Architecture

```text
                 User
                   |
                   v
             Spring Boot API
                   |
                   v
             Document Upload
                   |
                   v
           Text Extraction / OCR
                   |
                   v
              Text Chunking
                   |
                   v
            Embedding Model
            (nomic-embed-text)
                   |
                   v
          PostgreSQL + pgvector
                   |
                   v
              Semantic Search
                   |
                   v
             Relevant Chunks
                   |
                   v
              Qwen2.5 3B
                 (Ollama)
                   |
                   v
          Context-Aware Answer
```

## 📂 Project Structure

```text
devpilot-ai/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/devpilot/ai/
│       │       ├── controller/
│       │       ├── service/
│       │       ├── dto/
│       │       └── DevpilotAiApplication.java
│       │
│       └── resources/
│           └── application.yml
│
├── .gitignore
├── pom.xml
└── README.md
```

*The structure above is illustrative; actual packages may differ.*

## ⚙️ Prerequisites

Install the following before running the project:

- Java 21
- Maven
- PostgreSQL with pgvector extension
- Ollama
- Tesseract OCR (for scanned PDF support)

## 📥 AI Model Setup

Install Ollama and download the required models:

```bash
ollama pull qwen2.5:3b
ollama pull nomic-embed-text
```

Start Ollama:

```bash
ollama serve
```

## 🗄️ Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE devpilot_db;
```

Connect to the database and enable pgvector:

```sql
CREATE EXTENSION IF NOT EXISTS vector;
```

Configure your database connection using environment variables:

```text
DB_URL=jdbc:postgresql://localhost:5433/devpilot_db
DB_USERNAME=devpilot
DB_PASSWORD=your_password
OLLAMA_BASE_URL=http://localhost:11434
```

**Note:** Never commit actual database passwords, API keys, or other secrets to GitHub.

## ▶️ Run the Application

Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/devpilot-ai.git
```

Navigate into the project:

```bash
cd devpilot-ai
```

Run using Maven:

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## 🔗 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/chat` | General AI chat |
| POST | `/api/documents/upload` | Upload PDF/TXT documents |
| POST | `/api/chunks` | Generate document chunks |
| POST | `/api/embeddings` | Generate vector embeddings |
| POST | `/api/search` | Perform semantic search |
| POST | `/api/rag/chat` | Ask questions using uploaded documents |

### Example: Upload a Document

```http
POST /api/documents/upload
Content-Type: multipart/form-data
```

Form-data:

```text
file: your-document.pdf
```

### Example: RAG Chat

```http
POST /api/rag/chat
Content-Type: application/json
```

Request:

```json
{
  "question": "What is the total annual income mentioned in the document?",
  "topK": 5
}
```

The API retrieves relevant document chunks and generates an answer based on the retrieved context.

## 🧠 How RAG Works

1. The user uploads a PDF or TXT document.
2. The application extracts its text, using OCR when necessary.
3. Extracted text is divided into smaller chunks.
4. Each chunk is converted into a vector embedding.
5. Embeddings and metadata are stored in PostgreSQL using pgvector.
6. When a user asks a question, semantic search retrieves relevant chunks.
7. Retrieved content is passed to the Qwen2.5 model through Ollama.
8. The model generates a context-aware response.

## 🔮 Future Improvements

- User authentication and authorization.
- Support for multiple document formats.
- Conversation history.
- Document management and deletion.
- Improved source citations.
- Frontend dashboard.
- Cloud deployment and Docker-based setup.

## 👨‍💻 Author

**Deepak Kumar**

- GitHub: [deepak07kr](https://github.com/deepak07kr)
- LinkedIn: [deepak-kumar-417751259](https://www.linkedin.com/in/deepak-kumar-417751259/)

---

⭐ If you find this project interesting, consider giving it a star!

**Built with Java, Spring Boot, Spring AI and RAG.**
