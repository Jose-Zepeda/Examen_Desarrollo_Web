-- Script de inicialización para Componente B
-- Crea un proveedor por defecto para facturación automática

-- Proveedor por defecto (ID 1)
INSERT INTO proveedores (id, codigo_unico, nombre_empresa, nit, email, telefono, direccion, contacto, activo, fecha_registro)
VALUES (1, 'PROV-DEFAULT-001', 'Empresa Interna - Ventas', '999999-9', 'ventas@empresa.com', '2222-3333', 'Oficina Central', 'Sistema Automático', true, NOW())
ON CONFLICT (id) DO NOTHING;

-- Reiniciar secuencia para que los siguientes proveedores usen ID 2 en adelante
SELECT setval('proveedores_id_seq', (SELECT GREATEST(MAX(id), 1) FROM proveedores));
