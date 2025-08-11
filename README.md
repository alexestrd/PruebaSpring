# 🚀 Prueba Mifel – API REST con Seguridad JWT y Cifrado AES/RSA

## 📌 Descripción
Este proyecto es una API REST desarrollada en **Spring Boot** que implementa:

- **Registro e inicio de sesión** con **Spring Security** y **JWT**.
- **Cifrado seguro de contraseñas** con **BCrypt**.
- **Gestión de roles y permisos** desde base de datos.
- **CRUD de items**.
- **Consumo de API externa** (PokeAPI).
- **Cifrado híbrido AES/CBC/PKCS5Padding + RSA** para envío seguro de datos.

---

## 🛠️ Tecnologías utilizadas
- Java 11 (según configuración)
- Spring Boot 2.7.15
- Spring Security
- JWT (JSON Web Token)
- Hibernate / JPA
- H2 Database (modo prueba)
- Lombok
- Maven
- Postman (para pruebas)


📌 Endpoints principales
Método	Endpoint	Descripción	Autenticación
POST	/auth/register	Registro de usuario	✅
POST	/auth/login	Inicio de sesión y obtención de JWT	✅
GET	/api/items	Listar items	✅
POST	/api/items	Crear item	✅
GET	/api/pokemon/ditto	Obtener datos desde PokeAPI	✅
POST	/api/crypto-hybrid/encrypt	Cifrar texto con AES + RSA	✅

🔐 Seguridad
Contraseñas en base de datos encriptadas con BCrypt.

Autenticación basada en JWT.

Roles y permisos configurados dinámicamente desde la base de datos.

Protección de endpoints con @PreAuthorize y configuración de SecurityFilterChain.

🌐 Consumo de API externa

El endpoint /api/pokemon/ditto consume la API pública y retorna la respuesta en formato JSON.

🔏 Cifrado híbrido AES + RSA
AES/CBC/PKCS5Padding para cifrado simétrico del mensaje.

RSA para cifrar la clave AES usando una llave pública.

🚀 Ejecución
Clonar repositorio:
git clone https://github.com/tuusuario/prueba-mifel.git
Entrar al proyecto:
cd prueba-mifel
Compila y ejecutar:
mvn spring-boot:run

📦 Colección Postman
Incluye una colección con todos los endpoints listos para probar, con ejemplos de petición y respuesta.
Se encuentra dentro de resources

