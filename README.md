# Sistema de Empresas y Transferencias

API REST desarrollada con Java 11, Spring Boot y Arquitectura Hexagonal para gestion de empresas y sus transferencias bancarias para IT Patagonia.

##  Descripcion del Challenge

Este proyecto implementa 3 endpoints principales:
- **Empresas con transferencias del ultimo mes**
- **Empresas adheridas del ultimo mes**
- **Adhesion de nuevas empresas**

## Tecnologias Utilizadas

- **Java 11**
- **Spring Boot 2.7.18**
- **Spring Data JPA**
- **Hibernate**
- **Lombok**
- **MapStruct**
- **H2 Database** (desarrollo)
- **MySQL** (producción)
- **Swagger/OpenAPI** (documentacion)
- **JUnit 5 + Mockito** (testing)

##  Arquitectura

```
📁 src/main/java/com/challenge/
├── 🔷 domain/              # Capa de Dominio
│   ├── model/              # Entidades de negocio
│   ├── port/in/            # Puertos de entrada (Use Cases)
│   ├── port/out/           # Puertos de salida (Repositories)
│   └── exception/          # Excepciones del dominio
├── 🔶 application/         # Capa de Aplicación
│   └── service/            # Casos de uso implementados
└── 🔸 infrastructure/      # Capa de Infraestructura
    ├── persistence/        # JPA, Entities, Repositories
    ├── web/                # Controllers, DTOs
    └── config/             # Configuraciones
```

## Inicio Rápido

### Prerrequisitos
- Java 11 o superior
- Maven 3.6+

### Instalación

1. **Clonar el repositorio**
```bash
git clone <tu-repositorio>
cd empresa-transferencias
```

2. **Compilar el proyecto**
```bash
mvn clean compile
```

3. **Ejecutar tests**
```bash
mvn test
```

4. **Ejecutar la aplicacion**
```bash
mvn spring-boot:run
```

### 🌐 URLs Importantes

| Servicio | URL | Descripción |
|----------|-----|-------------|
| **API Base** | `http://localhost:8080/api/v1` | Endpoint base |
| **Swagger UI** | `http://localhost:8080/api/v1/swagger-ui.html` | Documentación interactiva |
| **H2 Console** | `http://localhost:8080/api/v1/h2-console` | Base de datos |
| **API Docs** | `http://localhost:8080/api/v1/api-docs` | OpenAPI JSON |

#### Credenciales H2:
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Usuario**: `sa`
- **Contraseña**: `password`

##  Endpoints del Challenge

### 1. Empresas con Transferencias (Ultimo Mes)
```http
GET /api/v1/empresas/transferencias-ultimo-mes
```
Retorna empresas que realizaron transferencias en los ultimos 30 dias.

### 2. Empresas Adheridas (Último Mes)
```http
GET /api/v1/empresas/adheridas-ultimo-mes
```
Retorna empresas que se adhirieron en los ultimos 30 dias.

### 3. Adherir Nueva Empresa
```http
POST /api/v1/empresas/adherir
Content-Type: application/json

{
  "cuit": "20123456789",
  "razonSocial": "Mi Empresa S.A."
}
```

## Ejemplos de Uso puede ser POSTMAN

### Adherir una empresa
```bash
curl -X POST http://localhost:8080/api/v1/empresas/adherir \
  -H "Content-Type: application/json" \
  -d '{
    "cuit": "20123456789",
    "razonSocial": "Mi Empresa S.A."
  }'
```

### Empresas adheridad el ulimo mes
```bash
curl -X GET http://localhost:8080/api/v1/empresas/adheridas-ultimo-mes
```

### Registrar una transferencia
```bash
curl -X POST http://localhost:8080/api/v1/transferencias \
  -H "Content-Type: application/json" \
  -d '{
    "importe": 1500.50,
    "empresaId": 1,
    "cuentaDebito": "1234567890123456",
    "cuentaCredito": "9876543210987654"
  }'
```

### Consultar empresas con transferencias del ultimo mes
```bash
curl -X GET http://localhost:8080/api/v1/empresas/transferencias-ultimo-mes
```


## Validaciones

### Empresa
- ✅ CUIT: 11 digitos numericos
- ✅ CUIT único en el sistema
- ✅ Razon social: requerida, maximo 255 caracteres

### Transferencia
- ✅ Importe: mayor a 0
- ✅ Cuentas: minimo 10 caracteres
- ✅ Cuenta debito ≠ cuenta credito
- ✅ Empresa debe existir

## 🧪 Testing

### Ejecutar todos los tests
```bash
mvn test
```

### Tests específicos
```bash
# Solo tests unitarios
mvn test -Dtest="*Test"

# Solo tests de integracion
mvn test -Dtest="*IT"
```

### Coverage
```bash
mvn test jacoco:report
```

## 🔧 Configuracion

### Perfiles disponibles

#### Desarrollo (default)
```bash
mvn spring-boot:run
```
- Base de datos H2 en memoria
- Logging detallado
- Datos de prueba incluidos

#### Producción (MySQL)
```bash
mvn spring-boot:run -Dspring.profiles.active=mysql
```
- Base de datos MySQL
- Logging optimizado

### Variables personalizables
```yaml
challenge:
  business:
    last-month-days: 30  # Días para "ultimo mes"
```

## 🐛 Solucion de Problemas

### Error: "Table not found"
**Solución**: El archivo `application.yml` tiene configurado `defer-datasource-initialization: true` para evitar este problema.

### Error: "CUIT ya existe"
**Solución**: Verificar que el CUIT no esté duplicado en la base de datos.

### Error: "Empresa not found"
**Solución**: Asegurarse de que la empresa exista antes de crear transferencias.

## 📦 Build y Deployment

### Generar JAR ejecutable
```bash
mvn clean package -DskipTests
```

### Ejecutar JAR
```bash
java -jar target/empresa-transferencias-1.0.0.jar
```

### Docker (opcional)
```dockerfile
FROM openjdk:11-jre-slim
COPY target/empresa-transferencias-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 📚 Documentación

- **Swagger UI**: Interfaz interactiva para probar la API
- **OpenAPI**: Especificación completa de la API
- **JavaDoc**: Documentación del código fuente
- **Tests**: Ejemplos de uso en los tests de integración


---
## ✅ Checklist del Challenge

- [x] ✅ **Endpoint**: Empresas con transferencias ultimo mes
- [x] ✅ **Endpoint**: Empresas adheridas ultimo mes
- [x] ✅ **Endpoint**: Adhesion de empresas
- [x] ✅ **Java 11**
- [x] ✅ **Spring Boot**
- [x] ✅ **JPA**
- [x] ✅ **Lombok**
- [x] ✅ **Documentacion API**
- [x] ✅ **Arquitectura Hexagonal**
- [x] ✅ **Base de datos relacional**
- [x] ✅ **Tests unitarios**
- [x] ✅ **Validaciones**
