# 🏥 PROA Pediátrico Backend

Backend desarrollado para el sistema **PROA Pediátrico (Programa de Optimización de Antimicrobianos)**.

La aplicación expone una API REST que permite gestionar pacientes, rondas clínicas, prescripciones antimicrobianas, intervenciones PROA, indicadores institucionales, autenticación de usuarios y soporte para la toma de decisiones clínicas.

---

# 📋 Tabla de Contenido

* Descripción General
* Arquitectura
* Tecnologías Utilizadas
* Modelo de Datos
* Estructura del Proyecto
* Autenticación
* Módulos del Sistema
* Endpoints Principales
* Dashboard e Indicadores
* Base de Datos
* Instalación
* Variables de Entorno
* Ejecución
* Pruebas
* Seguridad
* Equipo de Desarrollo

---

# 🎯 Objetivos del Proyecto

El backend tiene como objetivo centralizar y gestionar toda la información clínica utilizada por el sistema PROA Pediátrico.

## Objetivos específicos

* Gestionar pacientes hospitalizados.
* Registrar tratamientos antimicrobianos.
* Registrar intervenciones PROA.
* Controlar antibióticos restringidos.
* Generar indicadores clínicos.
* Proveer autenticación segura.
* Integrarse con el frontend React.
* Facilitar la escalabilidad del sistema.

---

# 🏗 Arquitectura

La solución implementa una arquitectura multicapa.

```text
Frontend React
      │
      ▼
REST API
(Spring Boot)
      │
      ▼
Service Layer
      │
      ▼
Repository Layer
(Spring Data JPA)
      │
      ▼
SQL Server
```

---

# 🚀 Tecnologías Utilizadas

## Backend

* Java 21
* Spring Boot 3
* Spring MVC
* Spring Data JPA
* Spring Security
* Lombok

## Base de Datos

* Microsoft SQL Server

## Dependencias

* Maven
* Jackson
* Jakarta Validation

## Testing

* JUnit 5
* Mockito
* Spring Boot Test

---

# 📁 Estructura del Proyecto

```text
src/
│
├── controller/
│
│   ├── AuthController
│   ├── DashboardController
│   ├── PacienteController
│   ├── RondaController
│   ├── PrescripcionController
│   ├── IndicadorController
│
├── service/
│
│   ├── AuthService
│   ├── DashboardService
│   ├── PacienteService
│   ├── RondaService
│   ├── PrescripcionService
│
├── repository/
│
│   ├── UsuarioRepository
│   ├── PacienteRepository
│   ├── PrescripcionRepository
│   ├── IntervencionRepository
│   ├── ServicioRepository
│
├── entity/
│
│   ├── Usuario
│   ├── Paciente
│   ├── Servicio
│   ├── RondaProa
│   ├── Prescripcion
│   ├── IntervencionProa
│
├── dto/
│
├── config/
│
├── exception/
│
└── ProaApplication.java
```

---

# 🔐 Autenticación

El sistema implementa autenticación basada en credenciales institucionales.

## Funcionalidades

* Registro de usuarios.
* Inicio de sesión.
* Gestión de roles.
* Persistencia de sesión.
* Protección de recursos.

## Roles

### 👨‍⚕️ Infectólogo

* Intervenciones PROA.
* Validación clínica.
* Seguimiento antimicrobiano.

### 💊 Farmacéutico

* Optimización farmacoterapéutica.
* Control de dosis.
* Auditoría de tratamientos.

### 👨‍💼 Administrador

* Gestión de usuarios.
* Configuración general.
* Acceso completo.

---

# 🧾 Modelo de Datos

## Usuario

```text
id_usuario
nombre
correo
documento
rol
password
servicio
```

---

## Paciente

```text
id_paciente
documento
nombre
fecha_nacimiento
edad
peso_kg
cama
id_servicio
```

---

## Servicio

```text
id_servicio
nombre_servicio
```

---

## Ronda PROA

```text
id_ronda
fecha_ronda
id_paciente
id_profesional
observaciones
```

---

## Prescripción

```text
id_prescripcion
id_ronda
medicamento
dosis
frecuencia
tratamiento_empirico
tratamiento_dirigido
```

---

## Intervención PROA

```text
id_intervencion
id_prescripcion
suspender
escalar
desescalar
ram
```

---

# 🏥 Módulo de Pacientes

Permite:

* Registrar pacientes.
* Consultar pacientes hospitalizados.
* Filtrar por servicio.
* Consultar datos clínicos.

---

# 💊 Módulo de Prescripciones

Permite:

* Registrar tratamientos.
* Actualizar tratamientos.
* Consultar antimicrobianos activos.
* Clasificar terapias empíricas y dirigidas.

---

# 📋 Módulo de Rondas PROA

Permite:

* Registrar rondas clínicas.
* Asociar pacientes.
* Registrar observaciones.
* Dar seguimiento terapéutico.

---

# 🔄 Módulo de Intervenciones PROA

Tipos soportados:

## Suspender

Interrupción de tratamiento innecesario.

---

## Escalar

Ampliación de cobertura antimicrobiana.

---

## Desescalar

Reducción de espectro antimicrobiano.

---

## RAM

Registro de reacciones adversas a medicamentos.

---

# 📊 Dashboard Clínico

El backend genera los indicadores consumidos por Dashboard.jsx.

## Indicadores principales

### Pacientes Activos

Cantidad total de pacientes en seguimiento.

---

### Uso Adecuado

Porcentaje de tratamientos dirigidos.

```sql
tratamiento_dirigido = 1
```

---

### Uso Inadecuado

Porcentaje de tratamientos empíricos.

```sql
tratamiento_empirico = 1
```

---

### Intervenciones

Total de:

* Suspender
* Escalar
* Desescalar
* RAM

---

### Distribución por Servicio

Indicadores agrupados por:

```text
UCI
UCE
AISLAMIENTO
PISOS
HOSPITALIZACIÓN
```

---

# 📈 Indicadores Implementados

## Adecuación Terapéutica

```sql
tratamiento_dirigido
```

vs

```sql
tratamiento_empirico
```

---

## Intervenciones PROA

```sql
suspender
escalar
desescalar
ram
```

---

## Tendencias Mensuales

Agrupadas por:

```sql
FORMAT(fecha_ronda,'yyyy-MM')
```

---

## Distribución por Servicios

Basada en:

```sql
servicios.nombre_servicio
```

---

# 🌐 Endpoints Principales

## Autenticación

### Login

```http
POST /api/auth/login
```

---

### Registro

```http
POST /api/auth/register
```

---

## Dashboard

```http
GET /api/indicators/dashboard
```

---

## Pacientes

```http
GET /api/pacientes
```

```http
GET /api/pacientes/{id}
```

---

## Rondas

```http
GET /api/rondas
```

```http
POST /api/rondas
```

---

## Prescripciones

```http
GET /api/prescripciones
```

```http
POST /api/prescripciones
```

---

## Indicadores

```http
GET /api/indicators
```

---

# 🗄 Base de Datos

Motor utilizado:

```text
Microsoft SQL Server
```

Tablas principales:

```text
usuarios
pacientes
servicios
rondas_proa
prescripciones
intervenciones_proa
```

Relaciones:

```text
Paciente
   │
   └── Ronda PROA
            │
            └── Prescripción
                     │
                     └── Intervención PROA
```

---

# ⚙ Configuración

## application.properties

```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=proa
spring.datasource.username=sa
spring.datasource.password=*****
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# ▶ Ejecución

Instalar dependencias:

```bash
mvn clean install
```

Ejecutar:

```bash
mvn spring-boot:run
```

Compilar:

```bash
mvn clean package
```

---

# 🧪 Testing

Ejecutar pruebas:

```bash
mvn test
```

Cobertura recomendada:

* Services
* Controllers
* Repositories
* Seguridad
* Indicadores

---

# 🔒 Seguridad

Implementaciones actuales:

* Validación de datos.
* Manejo de excepciones.
* Control de roles.
* Protección de endpoints.

Mejoras futuras:

* JWT.
* Refresh Tokens.
* Auditoría.
* Logs clínicos.

---

# 📊 Estado Actual del Proyecto

## Funcionalidades Operativas

✅ Registro de usuarios

✅ Login

✅ Gestión de pacientes

✅ Gestión de servicios

✅ Rondas PROA

✅ Prescripciones

✅ Intervenciones PROA

✅ Dashboard

✅ Indicadores clínicos

✅ Integración con Frontend React

✅ SQL Server

---

# 👨‍💻 Equipo de Desarrollo

## Judy Cuartas

Desarrollo Frontend

* React
* Dashboard
* Indicadores
* Testing

---

## Stibel Baena

Desarrollo Frontend

* Componentes
* Autenticación
* Rutas protegidas

---

## Backend PROA

* Spring Boot
* SQL Server
* API REST
* Indicadores clínicos

---

# 📄 Licencia

Proyecto académico desarrollado para el Programa de Optimización de Antimicrobianos (PROA) Pediátrico.

Uso exclusivamente educativo y demostrativo.

No apto para uso clínico productivo sin validación institucional, médica y regulatoria.
