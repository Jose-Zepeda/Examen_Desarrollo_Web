import apiFacturas from './apiFacturas';
import { Proveedor, Factura } from './types';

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

  create: async (proveedor: Omit<Proveedor, 'id' | 'codigoUnico' | 'activo' | 'fechaRegistro'>): Promise<Proveedor> => {
    const response = await apiFacturas.post('/api/proveedores', proveedor);
    return response.data;
  },

  update: async (id: number, proveedor: Omit<Proveedor, 'id' | 'codigoUnico' | 'activo' | 'fechaRegistro'>): Promise<Proveedor> => {
    const response = await apiFacturas.put(`/api/proveedores/${id}`, proveedor);
    return response.data;
  },

  delete: async (id: number): Promise<void> => {
    await apiFacturas.delete(`/api/proveedores/${id}`);
  },
};

// Servicios de Facturas
export const facturaService = {
  getAll: async (): Promise<Factura[]> => {
    const response = await apiFacturas.get('/api/facturas');
    return response.data;
  },

  getById: async (id: number): Promise<Factura> => {
    const response = await apiFacturas.get(`/api/facturas/${id}`);
    return response.data;
  },

  getByProveedor: async (proveedorId: number): Promise<Factura[]> => {
    const response = await apiFacturas.get(`/api/facturas/proveedor/${proveedorId}`);
    return response.data;
  },

  create: async (factura: Omit<Factura, 'id' | 'codigoUnico' | 'total' | 'estado' | 'fechaRegistro' | 'proveedor'>): Promise<Factura> => {
    const response = await apiFacturas.post('/api/facturas', factura);
    return response.data;
  },

  updateEstado: async (id: number, estado: string): Promise<Factura> => {
    const response = await apiFacturas.patch(`/api/facturas/${id}/estado?estado=${estado}`);
    return response.data;
  },
};
