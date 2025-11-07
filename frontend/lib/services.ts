import apiPedidos from './apiPedidos';
import apiFacturas from './apiFacturas';
import { Cliente, Pedido, DetallePedido, Proveedor } from './types';

// Servicios de Clientes
export const clienteService = {
  getAll: async (): Promise<Cliente[]> => {
    const response = await apiPedidos.get('/api/clientes');
    return response.data;
  },

  getById: async (id: number): Promise<Cliente> => {
    const response = await apiPedidos.get(`/api/clientes/${id}`);
    return response.data;
  },

  create: async (cliente: Omit<Cliente, 'id' | 'codigoUnico' | 'activo' | 'fechaRegistro'>): Promise<Cliente> => {
    const response = await apiPedidos.post('/api/clientes', cliente);
    return response.data;
  },

  update: async (id: number, cliente: Omit<Cliente, 'id' | 'codigoUnico' | 'activo' | 'fechaRegistro'>): Promise<Cliente> => {
    const response = await apiPedidos.put(`/api/clientes/${id}`, cliente);
    return response.data;
  },

  delete: async (id: number): Promise<void> => {
    await apiPedidos.delete(`/api/clientes/${id}`);
  },
};

// Servicios de Pedidos
export const pedidoService = {
  getAll: async (): Promise<Pedido[]> => {
    const response = await apiPedidos.get('/api/pedidos');
    return response.data;
  },

  getById: async (id: number): Promise<Pedido> => {
    const response = await apiPedidos.get(`/api/pedidos/${id}`);
    return response.data;
  },

  getByCliente: async (clienteId: number): Promise<Pedido[]> => {
    const response = await apiPedidos.get(`/api/pedidos/cliente/${clienteId}`);
    return response.data;
  },

  create: async (pedido: { clienteId: number; proveedorId?: number; detalles: Omit<DetallePedido, 'id' | 'subtotal'>[] }): Promise<Pedido> => {
    const response = await apiPedidos.post('/api/pedidos', pedido);
    return response.data;
  },

  updateEstado: async (id: number, estado: string): Promise<Pedido> => {
    const response = await apiPedidos.patch(`/api/pedidos/${id}/estado?estado=${estado}`);
    return response.data;
  },
};

// Servicios de Proveedores
export const proveedorService = {
  getAll: async (): Promise<Proveedor[]> => {
    const response = await apiFacturas.get('/api/proveedores');
    return response.data;
  },

  getById: async (id: number): Promise<Proveedor> => {
    const response = await apiFacturas.get(`/api/proveedores/${id}`);
    return response.data;
  },
};
