// Tipos para Clientes (basados en API de Componente A)
export interface Cliente {
  id: number;
  codigoUnico: string;
  nombre: string;
  apellido: string;
  email: string;
  telefono?: string;
  direccion?: string;
  activo: boolean;
  fechaRegistro: string;
}

// Tipos para Pedidos (basados en API de Componente A)
export interface DetallePedido {
  id?: number;
  codigoProducto?: string;
  nombreProducto: string;
  cantidad: number;
  precioUnitario: number;
  subtotal: number;
  descripcion?: string;
}

export interface Pedido {
  id: number;
  codigoUnico: string;
  clienteId?: number;
  clienteNombre?: string;
  cliente?: Cliente;
  detalles: DetallePedido[];
  total: number;
  estado: 'PENDIENTE' | 'PROCESANDO' | 'ENVIADO' | 'ENTREGADO' | 'CANCELADO';
  fechaPedido: string;
}

// Tipos para Proveedores (basados en API de Componente B)
export interface Proveedor {
  id: number;
  codigoUnico: string;
  nombreEmpresa: string;
  nit?: string;
  email?: string;
  telefono?: string;
  direccion?: string;
  contacto?: string;
  activo: boolean;
  fechaRegistro: string;
}

// Tipos para Facturas (basados en API de Componente B)
export interface Factura {
  id: number;
  codigoUnico: string;
  proveedorId: number;
  proveedor?: Proveedor;
  numeroFactura: string;
  fechaEmision: string;
  fechaVencimiento: string;
  subtotal: number;
  impuestos: number;
  descuentos: number;
  total: number;
  estado: 'PENDIENTE' | 'PAGADA' | 'VENCIDA' | 'CANCELADA';
  descripcion?: string;
  fechaRegistro?: string;
}

// Tipo para errores de API
export interface ApiError {
  status: number;
  error: string;
  message: string;
  timestamp: string;
  path: string;
  validationErrors?: Record<string, string>;
}
