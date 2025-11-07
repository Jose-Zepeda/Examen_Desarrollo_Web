# 🏢 Sistema de Gestión Empresarial - Examen Final Desarrollo Web

Sistema completo de gestión de pedidos y facturas utilizando arquitectura de microservicios con Java 17, Spring Boot, Next.js y bases de datos relacionales.

## 🎉 NOVEDADES: Facturación Automática Implementada

**Cuando creas un pedido, el sistema automáticamente genera una factura asociada en el Componente B.**

Ver detalles completos en: [`MEJORAS_IMPLEMENTADAS.md`](MEJORAS_IMPLEMENTADAS.md)

## 📋 Tabla de Contenidos

- [Descripción](#descripción)
- [Arquitectura](#arquitectura)
- [Tecnologías](#tecnologías)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Instalación](#instalación)
- [Uso](#uso)
- [API Documentation](#api-documentation)
- [Principios SOLID](#principios-solid)

## 📖 Descripción

Sistema empresarial completo que implementa tres componentes principales:

- **Componente A**: Gestión de Pedidos y Clientes con MariaDB
- **Componente B**: Gestión de Facturas y Proveedores con PostgreSQL
- **Componente C**: Librería compartida con utilidades logísticas

Todos los componentes se comunican mediante APIs REST utilizando Feign Client e implementan principios SOLID.

## 🏗️ Arquitectura

```
┌─────────────────────────────────────────────────────┐
│                  Next.js Frontend                   │
│            (Puerto 3000 - Interfaz Web)             │
└─────────────┬───────────────────────┬───────────────┘
              │                       │
              ▼                       ▼
┌─────────────────────────┐ ┌─────────────────────────┐
│   Componente A (8081)   │ │   Componente B (8082)   │
│  Spring Boot + MariaDB  │ │ Spring Boot + PostgreSQL│
│  - Pedidos              │ │  - Facturas             │
│  - Clientes             │ │  - Proveedores          │
└──────────┬──────────────┘ └──────────┬──────────────┘
           │                           │
           └───────────┬───────────────┘
                       │
                       ▼
           ┌───────────────────────┐
           │   Componente C (JAR)   │
           │  Librería Compartida   │
           │  - CalculosLogistica   │
           │  - Feign Clients       │
           └───────────────────────┘
```

## 🛠️ Tecnologías

### Backend
- **Java 17** - Lenguaje de programación
- **Spring Boot 3.1.5** - Framework principal
- **Spring Data JPA** - Persistencia de datos
- **MariaDB 11.1** - Base de datos Componente A
- **PostgreSQL 16** - Base de datos Componente B
- **Feign Client** - Consumo de APIs REST
- **Maven** - Gestión de dependencias
- **Lombok** - Reducción de código boilerplate

### Frontend
- **Next.js 14** - Framework React
- **TypeScript** - Tipado estático
- **Tailwind CSS** - Estilos

### DevOps
- **Docker Compose** - Orquestación de contenedores
- **Git** - Control de versiones

## 📁 Estructura del Proyecto

```
Examen/
├── Componente_A/                    # Servicio de Pedidos
│   ├── src/main/java/
│   │   └── umg/edu/gt/pedidos/
│   │       ├── entity/              # Entidades JPA
│   │       ├── repository/          # Repositorios
│   │       ├── service/             # Lógica de negocio
│   │       ├── controller/          # Controladores REST
│   │       ├── dto/                 # Data Transfer Objects
│   │       └── exception/           # Manejo de excepciones
│   ├── src/main/resources/
│   │   └── application.properties   # Configuración
│   ├── openapiA.yaml                # Documentación OpenAPI
│   └── pom.xml                      # Dependencias Maven
│
├── Componente_B/                    # Servicio de Facturas
│   ├── src/main/java/
│   │   └── umg/edu/gt/facturas/
│   │       ├── entity/
│   │       ├── repository/
│   │       ├── service/
│   │       ├── controller/
│   │       ├── dto/
│   │       └── exception/
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── openapiB.yaml
│   └── pom.xml
│
├── Componente_C/                    # Librería Compartida
│   ├── src/main/java/
│   │   └── umg/edu/gt/logistica/
│   │       ├── models/              # Modelos compartidos
│   │       ├── utils/               # Utilidades
│   │       ├── client/              # Clientes Feign
│   │       ├── dto/                 # DTOs compartidos
│   │       └── service/             # Servicios de integración
│   └── pom.xml
│
├── frontend/                        # Aplicación Next.js
│   ├── app/                         # App Router
│   ├── components/                  # Componentes React
│   ├── lib/                         # Utilidades
│   ├── public/                      # Recursos estáticos
│   ├── package.json
│   └── next.config.js
│
├── docker-compose.yml               # Configuración Docker
└── README.md                        # Este archivo
```

## 🚀 Instalación

### Prerrequisitos

- Java 17 o superior
- Maven 3.8+
- Node.js 18+ y npm
- Docker y Docker Compose
- Git

### Paso 1: Clonar el repositorio

```bash
git clone https://github.com/Jose-Zepeda/Examen_Final_Desarrollo_Web.git
cd Examen_Final_Desarrollo_Web
```

### Paso 2: Iniciar las bases de datos

```bash
docker-compose up -d
```

Esto iniciará:
- MariaDB en el puerto **3307** (puerto modificado para evitar conflictos)
- PostgreSQL en el puerto **5433** (puerto modificado para evitar conflictos)

### Paso 3: Compilar el Componente C

```bash
cd Componente_C
mvn clean install
cd ..
```

### Paso 4: Iniciar el Componente B (PRIMERO)

⚠️ **IMPORTANTE**: Iniciar Componente B antes que A para crear el proveedor por defecto.

```bash
cd Componente_B
mvn spring-boot:run
```

El servicio estará disponible en `http://localhost:8082`

Espera a ver el mensaje: `Started ComponenteBApplication`

### Paso 5: Iniciar el Componente A (SEGUNDO - en otra terminal)

```bash
cd Componente_A
mvn spring-boot:run
```

El servicio estará disponible en `http://localhost:8081`

Espera a ver el mensaje: `Started ComponenteAApplication`

### Paso 6: Iniciar el Frontend (en otra terminal)

```bash
cd frontend
npm install
npm run dev
```

La aplicación web estará disponible en `http://localhost:3000`

## 💻 Uso

### 🎯 Flujo Recomendado con Facturación Automática

1. **Crear un cliente** en el frontend (http://localhost:3000/clientes)
2. **Crear un pedido** para ese cliente (http://localhost:3000/pedidos)
3. **✨ El sistema genera automáticamente una factura** con:
   - Proveedor: Empresa Interna - Ventas (ID: 1)
   - Subtotal: Total del pedido
   - Impuestos: 12% IVA
   - Descripción: Incluye código del pedido, cliente y productos
   - Vencimiento: 30 días desde emisión
4. **Ver la factura generada** en http://localhost:3000/facturas

### Componente A - Gestión de Pedidos

#### Crear un cliente

```bash
curl -X POST http://localhost:8081/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "email": "juan.perez@example.com",
    "telefono": "+502 1234-5678",
    "direccion": "Zona 10, Guatemala",
    "nit": "12345678-9"
  }'
```

#### Crear un pedido

```bash
curl -X POST http://localhost:8081/api/pedidos \
  -H "Content-Type: application/json" \
  -d '{
    "clienteId": 1,
    "detalles": [
      {
        "codigoProducto": "PROD-001",
        "nombreProducto": "Laptop HP",
        "cantidad": 2,
        "precioUnitario": 5000.00,
        "descripcion": "Intel Core i5, 8GB RAM"
      }
    ],
    "observaciones": "Entregar antes de las 5pm"
  }'
```

#### Listar todos los pedidos

```bash
curl http://localhost:8081/api/pedidos
```

### Componente B - Gestión de Facturas

#### Crear un proveedor

```bash
curl -X POST http://localhost:8082/api/proveedores \
  -H "Content-Type: application/json" \
  -d '{
    "razonSocial": "Distribuidora ABC S.A.",
    "nit": "98765432-1",
    "email": "contacto@abc.com",
    "telefono": "+502 2222-3333",
    "direccion": "Zona 9, Guatemala",
    "contacto": "María García"
  }'
```

#### Crear una factura

```bash
curl -X POST http://localhost:8082/api/facturas \
  -H "Content-Type: application/json" \
  -d '{
    "proveedorId": 1,
    "detalles": [
      {
        "codigoProducto": "PROD-100",
        "descripcion": "Material de oficina",
        "cantidad": 50,
        "precioUnitario": 25.00
      }
    ],
    "observaciones": "Factura mensual"
  }'
```

## 📚 API Documentation

La documentación completa de las APIs está disponible en formato OpenAPI 3.0:

- **Componente A**: `Componente_A/openapiA.yaml`
- **Componente B**: `Componente_B/openapiB.yaml`

Puedes visualizar la documentación usando:
- [Swagger Editor](https://editor.swagger.io/)
- [Postman](https://www.postman.com/)
- Importando los archivos YAML

### Endpoints Principales

#### Componente A (Puerto 8081)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/clientes` | Listar todos los clientes |
| POST | `/api/clientes` | Crear un cliente |
| GET | `/api/clientes/{id}` | Obtener un cliente |
| PUT | `/api/clientes/{id}` | Actualizar un cliente |
| DELETE | `/api/clientes/{id}` | Eliminar un cliente |
| GET | `/api/pedidos` | Listar todos los pedidos |
| POST | `/api/pedidos` | Crear un pedido |
| GET | `/api/pedidos/{id}` | Obtener un pedido |
| GET | `/api/pedidos/cliente/{clienteId}` | Pedidos por cliente |
| PATCH | `/api/pedidos/{id}/estado` | Actualizar estado |

#### Componente B (Puerto 8082)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/proveedores` | Listar todos los proveedores |
| POST | `/api/proveedores` | Crear un proveedor |
| GET | `/api/proveedores/{id}` | Obtener un proveedor |
| PUT | `/api/proveedores/{id}` | Actualizar un proveedor |
| DELETE | `/api/proveedores/{id}` | Eliminar un proveedor |
| GET | `/api/facturas` | Listar todas las facturas |
| POST | `/api/facturas` | Crear una factura |
| GET | `/api/facturas/{id}` | Obtener una factura |
| GET | `/api/facturas/proveedor/{proveedorId}` | Facturas por proveedor |

### Códigos de Respuesta HTTP

El sistema utiliza los siguientes códigos de respuesta HTTP estándar:

- **200 OK**: Solicitud exitosa
- **201 Created**: Recurso creado exitosamente
- **204 No Content**: Operación exitosa sin contenido
- **400 Bad Request**: Datos de entrada inválidos
- **404 Not Found**: Recurso no encontrado
- **500 Internal Server Error**: Error del servidor

## 🎯 Principios SOLID

El proyecto implementa los cinco principios SOLID:

### S - Single Responsibility Principle
Cada clase tiene una única responsabilidad:
- `ClienteService`: Solo gestiona lógica de clientes
- `PedidoService`: Solo gestiona lógica de pedidos
- `CalculosLogistica`: Solo realiza cálculos

### O - Open/Closed Principle
Las clases están abiertas a extensión pero cerradas a modificación:
- Uso de interfaces para repositorios
- DTOs extensibles

### L - Liskov Substitution Principle
Las clases derivadas pueden sustituir a sus clases base:
- Todos los repositorios extienden `JpaRepository`

### I - Interface Segregation Principle
Interfaces específicas en lugar de una grande:
- `ClienteRepository` con métodos específicos de clientes
- `PedidoRepository` con métodos específicos de pedidos

### D - Dependency Inversion Principle
Dependencia de abstracciones, no de implementaciones:
- Uso de `@Autowired` con interfaces
- Feign Clients como abstracciones de servicios externos

## 🔄 Flujo Circular de Integración

### Facturación Automática (Componente A → Componente B)

Cuando se crea un pedido en el **Componente A**, automáticamente se genera una factura en el **Componente B**:

```java
// En PedidoService.java (Componente A)
@Transactional
public PedidoResponseDTO registrarPedido(PedidoRequestDTO request) {
    // 1. Guardar el pedido
    Pedido pedido = guardarPedido(request);
    
    // 2. Generar factura automáticamente
    generarFacturaAutomatica(pedido);
    
    return convertirADTO(pedido);
}

private void generarFacturaAutomatica(Pedido pedido) {
    try {
        // Llamar al Componente B vía Feign Client
        FacturaRequestDTO facturaRequest = construirFacturaRequest(pedido);
        FacturaResponseDTO factura = componenteBClient.crearFactura(facturaRequest);
        
        logger.info("Factura generada automáticamente: {}", factura.getCodigoUnico());
    } catch (Exception e) {
        // El pedido se guarda aunque falle la factura
        logger.error("Error al generar factura automática", e);
    }
}
```

### Comunicación C → A (Validación)

El **Componente C** también puede invocar al **Componente A** para validaciones:

```java
// En IntegracionService.java
public BigDecimal procesarPedidoConValidacion(List<Producto> productos, Long pedidoId) {
    // 1. Calcular total usando Componente C
    BigDecimal totalCalculado = CalculosLogistica.calcularTotal(productos);
    
    // 2. Invocar Componente A para validar (flujo circular)
    PedidoResponseDTO pedido = componenteAClient.obtenerPedido(pedidoId);
    
    // 3. Comparar y validar
    if (pedido.getTotal().compareTo(totalCalculado) != 0) {
        logger.warn("Discrepancia en totales");
    }
    
    return totalCalculado;
}
```

## 📝 Commits Semánticos

El proyecto utiliza commits semánticos para mantener trazabilidad:

```
feat(componente-c): implementar librería JAR con utilidades logísticas
feat(componente-a): implementar API de pedidos con JPA y MariaDB
feat(componente-b): implementar API de facturas con JPA y PostgreSQL
feat(frontend): crear interfaz web con Next.js
docs: agregar documentación OpenAPI
chore: configurar Docker Compose
```

## 🧪 Testing

Para ejecutar las pruebas:

```bash
# Componente C
cd Componente_C
mvn test

# Componente A
cd ../Componente_A
mvn test

# Componente B
cd ../Componente_B
mvn test
```

## 🤝 Contribución

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios con mensaje semántico (`git commit -m 'feat: add some amazing feature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto es parte del examen final de Desarrollo Web - UMG 2025.

## 👥 Autor

**Jose Zepeda**
- GitHub: [@Jose-Zepeda](https://github.com/Jose-Zepeda)

## 🙏 Agradecimientos

- Universidad Mariano Gálvez de Guatemala
- Cátedra de Desarrollo Web
- Comunidad Spring Boot y Next.js
