# Hospital - Spring Boot

Proyecto Spring Boot con relación OneToMany entre **Médico** y **Paciente**.

## Requisitos
- Java 17
- Maven
- MySQL 8 (o Docker)

## Configuración

### Opción A: MySQL local
Edita `src/main/resources/application.properties` y cambia:
```
spring.datasource.password=TU_PASSWORD_AQUI
```

### Opción B: Docker
```bash
docker-compose up -d
```
La contraseña configurada en docker-compose es `root1234`. Actualiza el `application.properties`:
```
spring.datasource.password=root1234
```

## Ejecutar el proyecto
```bash
mvn spring-boot:run
```
La app arranca en `http://localhost:8080`

## Endpoints API REST

### Médicos
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | /api/medicos | Listar todos (acepta ?especialidad= y ?nombre=) |
| GET | /api/medicos/{id} | Obtener uno |
| POST | /api/medicos | Crear |
| PUT | /api/medicos/{id} | Actualizar |
| DELETE | /api/medicos/{id} | Borrar |

### Pacientes
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | /api/pacientes | Listar todos (acepta ?nombre=, ?diagnostico=, ?medicoId=, ?desde=&hasta=) |
| GET | /api/pacientes/{id} | Obtener uno |
| POST | /api/pacientes | Crear |
| PUT | /api/pacientes/{id} | Actualizar |
| DELETE | /api/pacientes/{id} | Borrar |
| PATCH | /api/pacientes/{id}/reasignar?nuevoMedicoId= | Reasignar médico |

## Interfaz Web
- `http://localhost:8080/web/medicos`
## Datos de prueba
docker exec -i hospital_mysql mysql -uuser -puser hospital_db < init_data.sql 
- `http://localhost:8080/web/pacientes`
