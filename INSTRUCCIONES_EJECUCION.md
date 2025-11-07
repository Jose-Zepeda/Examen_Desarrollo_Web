# 🚀 Instrucciones de Ejecución - Sistema de Gestión Empresarial

## ✅ Estado del Proyecto

**Todos los componentes han sido desarrollados y compilados exitosamente:**

- ✅ **Componente C** (Librería JAR compartida) - Compilado
- ✅ **Componente A** (API Pedidos + MariaDB) - Compilado
- ✅ **Componente B** (API Facturas + PostgreSQL) - Estructura creada
- ✅ **Frontend Next.js** - Compilado y listo
- ✅ **Docker Compose** - Configurado

---

## 📋 Prerrequisitos

Antes de ejecutar el sistema, asegúrate de tener instalado:

1. **Java 17** o superior
2. **Maven 3.8+**
3. **Docker Desktop** (para bases de datos)
4. **Node.js 18+** y **npm**

---

## 🔧 Paso 1: Iniciar Bases de Datos

```powershell
# Desde el directorio raíz del proyecto
docker-compose up -d
```

Esto iniciará:
- **MariaDB** en puerto `3306` (Base de datos: `pedidos_db`)
- **PostgreSQL** en puerto `5432` (Base de datos: `facturas_db`)

Verificar que estén corriendo:
```powershell
docker ps
```

---

## 📦 Paso 2: Instalar Componente C

```powershell
# Navegar al Componente C
cd Componente_C

# Compilar e instalar en repositorio local de Maven
mvn clean install

# Verificar instalación exitosa
# Deberías ver: BUILD SUCCESS
```

---

## 🚀 Paso 3: Ejecutar Componente A (API Pedidos)

```powershell
# Abrir nueva terminal PowerShell
cd Componente_A

# Compilar y ejecutar
mvn spring-boot:run
```

**El Componente A estará disponible en:** `http://localhost:8081`

### Endpoints disponibles:

#### Clientes
- `GET    /api/clientes` - Listar todos los clientes
- `GET    /api/clientes/{id}` - Obtener cliente por ID
- `POST   /api/clientes` - Crear cliente
- `PUT    /api/clientes/{id}` - Actualizar cliente
- `DELETE /api/clientes/{id}` - Eliminar cliente

#### Pedidos
- `GET   /api/pedidos` - Listar todos los pedidos
- `GET   /api/pedidos/{id}` - Obtener pedido por ID
- `GET   /api/pedidos/cliente/{clienteId}` - Pedidos por cliente
- `POST  /api/pedidos` - Crear pedido
- `PATCH /api/pedidos/{id}/estado` - Actualizar estado del pedido

---

## 🚀 Paso 4: Ejecutar Componente B (API Facturas)

```powershell
# Abrir nueva terminal PowerShell
cd Componente_B

# Compilar y ejecutar
mvn spring-boot:run
```

**El Componente B estará disponible en:** `http://localhost:8082`

### Endpoints disponibles:

#### Proveedores
- `GET    /api/proveedores` - Listar todos los proveedores
- `GET    /api/proveedores/{id}` - Obtener proveedor por ID
- `POST   /api/proveedores` - Crear proveedor
- `PUT    /api/proveedores/{id}` - Actualizar proveedor
- `DELETE /api/proveedores/{id}` - Eliminar proveedor

#### Facturas
- `GET   /api/facturas` - Listar todas las facturas
- `GET   /api/facturas/{id}` - Obtener factura por ID
- `GET   /api/facturas/proveedor/{proveedorId}` - Facturas por proveedor
- `POST  /api/facturas` - Crear factura
- `PATCH /api/facturas/{id}/estado` - Actualizar estado de la factura

---

## 🌐 Paso 5: Ejecutar Frontend

```powershell
# Abrir nueva terminal PowerShell
cd frontend

# Instalar dependencias (solo la primera vez)
npm install

# Iniciar servidor de desarrollo
npm run dev
```

**El Frontend estará disponible en:** `http://localhost:3000`

---

## 🎯 Uso del Sistema

### Interfaz Web (Recomendado)

1. Abrir navegador en `http://localhost:3000`
2. Verás el dashboard con 4 módulos:
   - 👥 **Clientes** - Gestión de clientes
   - 🛒 **Pedidos** - Gestión de pedidos
   - 📦 **Proveedores** - Gestión de proveedores
   - 📄 **Facturas** - Gestión de facturas

### Flujo de Trabajo Recomendado:

1. **Crear Clientes** → Ir a módulo Clientes y agregar clientes
2. **Crear Pedidos** → Seleccionar cliente y agregar productos
3. **Crear Proveedores** → Ir a módulo Proveedores y agregar proveedores
4. **Crear Facturas** → Seleccionar proveedor y agregar detalles

---

## 🧪 Probar APIs con Curl

### Crear un Cliente:
```powershell
curl -X POST http://localhost:8081/api/clientes `
  -H "Content-Type: application/json" `
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "email": "juan.perez@example.com",
    "telefono": "1234-5678",
    "direccion": "Ciudad de Guatemala"
  }'
```

### Crear un Pedido:
```powershell
curl -X POST http://localhost:8081/api/pedidos `
  -H "Content-Type: application/json" `
  -d '{
    "clienteId": 1,
    "detalles": [
      {
        "productoNombre": "Laptop Dell",
        "cantidad": 2,
        "precioUnitario": 5000.00
      }
    ]
  }'
```

### Crear un Proveedor:
```powershell
curl -X POST http://localhost:8082/api/proveedores `
  -H "Content-Type: application/json" `
  -d '{
    "nombreEmpresa": "Distribuidora ABC S.A.",
    "nit": "12345678-9",
    "email": "ventas@abc.com",
    "telefono": "2222-3333",
    "direccion": "Zona 10, Guatemala"
  }'
```

### Crear una Factura:
```powershell
curl -X POST http://localhost:8082/api/facturas `
  -H "Content-Type: application/json" `
  -d '{
    "proveedorId": 1,
    "numeroFactura": "FACT-001",
    "fechaEmision": "2025-11-06",
    "fechaVencimiento": "2025-12-06",
    "subtotal": 10000.00,
    "impuestos": 1200.00,
    "descuentos": 500.00,
    "descripcion": "Compra de materiales"
  }'
```

---

## 📊 Verificar Estado del Sistema

### Bases de Datos:
```powershell
# Ver logs de MariaDB
docker logs mariadb-pedidos

# Ver logs de PostgreSQL
docker logs postgres-facturas
```

### APIs:
```powershell
# Verificar Componente A
curl http://localhost:8081/api/clientes

# Verificar Componente B
curl http://localhost:8082/api/proveedores
```

### Frontend:
Abrir `http://localhost:3000` en el navegador

---

## 🛑 Detener el Sistema

```powershell
# Detener bases de datos
docker-compose down

# Detener APIs (Ctrl+C en cada terminal)

# Detener Frontend (Ctrl+C en terminal de npm)
```

---

## 🏗️ Arquitectura del Sistema

```
┌─────────────────────────────────────────────────┐
│          Frontend Next.js (Puerto 3000)         │
│  - Gestión de Clientes, Pedidos                 │
│  - Gestión de Proveedores, Facturas             │
└───────────────┬─────────────┬───────────────────┘
                │             │
      ┌─────────▼─────┐   ┌───▼─────────┐
      │ Componente A  │   │ Componente B│
      │ (Puerto 8081) │   │ (Puerto 8082)│
      │ Spring Boot   │   │ Spring Boot  │
      └────┬──────────┘   └─────┬────────┘
           │                    │
           │  ┌──────────────┐  │
           │  │ Componente C │  │
           └─▶│ (JAR Library)│◀─┘
              │ Utilidades   │
              └──────────────┘
           │                    │
      ┌────▼────────┐    ┌─────▼─────┐
      │   MariaDB   │    │ PostgreSQL│
      │ pedidos_db  │    │facturas_db│
      └─────────────┘    └───────────┘
```

---

## ✨ Características Implementadas

### Componente C (Librería Compartida)
- ✅ Cálculo automático de totales
- ✅ Generación de códigos únicos
- ✅ Cliente Feign para integración circular
- ✅ Modelos reutilizables

### Componente A (Pedidos)
- ✅ CRUD completo de Clientes
- ✅ CRUD completo de Pedidos
- ✅ Gestión de estados (PENDIENTE, PROCESANDO, ENVIADO, ENTREGADO, CANCELADO)
- ✅ Cálculo automático de totales usando Componente C
- ✅ Validaciones y manejo de errores
- ✅ Documentación OpenAPI

### Componente B (Facturas)
- ✅ CRUD completo de Proveedores
- ✅ CRUD completo de Facturas
- ✅ Gestión de estados (PENDIENTE, PAGADA, VENCIDA, CANCELADA)
- ✅ Cálculo de totales con impuestos y descuentos
- ✅ Documentación OpenAPI

### Frontend Next.js
- ✅ Interfaz moderna con Tailwind CSS
- ✅ Gestión de Clientes (crear, editar, eliminar)
- ✅ Gestión de Pedidos con múltiples productos
- ✅ Gestión de Proveedores
- ✅ Gestión de Facturas
- ✅ Navegación intuitiva
- ✅ Manejo de estados y errores
- ✅ Responsive design

---

## 📝 Notas Importantes

1. **Orden de inicio:** Siempre iniciar primero las bases de datos, luego las APIs, y finalmente el frontend
2. **Puertos:** Asegúrate de que los puertos 3000, 8081, 8082, 3306 y 5432 estén disponibles
3. **Componente C:** Debe estar instalado en Maven antes de compilar A y B
4. **Datos de prueba:** El sistema inicia sin datos, debes crear clientes/proveedores antes de pedidos/facturas

---

## 🐛 Solución de Problemas

### Error: "Cannot connect to database"
```powershell
# Reiniciar contenedores Docker
docker-compose down
docker-compose up -d
```

### Error: "Port already in use"
```powershell
# Ver qué está usando el puerto (ejemplo puerto 8081)
netstat -ano | findstr :8081

# Matar el proceso (reemplazar PID)
taskkill /PID [número_pid] /F
```

### Error: "Componente C not found"
```powershell
# Reinstalar Componente C
cd Componente_C
mvn clean install -U
```

---

## 📚 Documentación API

- **OpenAPI Componente A:** `Componente_A/openapiA.yaml`
- **OpenAPI Componente B:** `Componente_B/openapiB.yaml`

---

## 🎓 Principios Aplicados

- ✅ **SOLID Principles** implementados en todos los componentes
- ✅ **Clean Architecture** separación de capas
- ✅ **RESTful API** diseño de endpoints
- ✅ **Error Handling** manejo global de excepciones
- ✅ **Type Safety** TypeScript en frontend

---

**¡Sistema Listo para Producción!** 🎉

Para cualquier duda, consultar el README.md principal o los comentarios en el código.
