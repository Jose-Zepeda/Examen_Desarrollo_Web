'use client';

import { useState, useEffect } from 'react';
import { Plus, Eye, X, Calendar } from 'lucide-react';
import Card from '@/components/Card';
import Button from '@/components/Button';
import Input from '@/components/Input';
import { Pedido, Cliente, DetallePedido, Proveedor, ApiError } from '@/lib/types';
import { pedidoService, clienteService, proveedorService } from '@/lib/services';

export default function PedidosPage() {
  const [pedidos, setPedidos] = useState<Pedido[]>([]);
  const [clientes, setClientes] = useState<Cliente[]>([]);
  const [proveedores, setProveedores] = useState<Proveedor[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [showModal, setShowModal] = useState(false);
  const [viewingPedido, setViewingPedido] = useState<Pedido | null>(null);
  const [formData, setFormData] = useState({
    clienteId: '',
    proveedorId: '',
    detalles: [{ nombreProducto: '', cantidad: 1, precioUnitario: 0 }]
  });

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      setLoading(true);
      const [pedidosData, clientesData, proveedoresData] = await Promise.all([
        pedidoService.getAll(),
        clienteService.getAll(),
        proveedorService.getAll()
      ]);
      setPedidos(pedidosData);
      setClientes(clientesData);
      setProveedores(proveedoresData);
      setError(null);
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError.message || 'Error al cargar datos');
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      const payload: any = {
        clienteId: parseInt(formData.clienteId),
        detalles: formData.detalles
      };
      
      // Solo incluir proveedorId si se seleccionó uno
      if (formData.proveedorId) {
        payload.proveedorId = parseInt(formData.proveedorId);
      }
      
      await pedidoService.create(payload);
      await loadData();
      closeModal();
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError.message || 'Error al crear pedido');
    }
  };

  const handleUpdateEstado = async (id: number, estado: string) => {
    try {
      await pedidoService.updateEstado(id, estado);
      await loadData();
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError.message || 'Error al actualizar estado');
    }
  };

  const addDetalle = () => {
    setFormData({
      ...formData,
      detalles: [...formData.detalles, { nombreProducto: '', cantidad: 1, precioUnitario: 0 }]
    });
  };

  const updateDetalle = (index: number, field: string, value: any) => {
    const newDetalles = [...formData.detalles];
    newDetalles[index] = { ...newDetalles[index], [field]: value };
    setFormData({ ...formData, detalles: newDetalles });
  };

  const removeDetalle = (index: number) => {
    setFormData({
      ...formData,
      detalles: formData.detalles.filter((_, i) => i !== index)
    });
  };

  const openModal = () => {
    setFormData({
      clienteId: '',
      proveedorId: '',
      detalles: [{ nombreProducto: '', cantidad: 1, precioUnitario: 0 }]
    });
    setShowModal(true);
  };

  const closeModal = () => {
    setShowModal(false);
  };

  const getEstadoBadgeClass = (estado: string) => {
    switch (estado) {
      case 'PENDIENTE': return 'bg-yellow-100 text-yellow-800';
      case 'PROCESANDO': return 'bg-blue-100 text-blue-800';
      case 'ENVIADO': return 'bg-purple-100 text-purple-800';
      case 'ENTREGADO': return 'bg-green-100 text-green-800';
      case 'CANCELADO': return 'bg-red-100 text-red-800';
      default: return 'bg-gray-100 text-gray-800';
    }
  };

  if (loading) {
    return (
      <div className="container mx-auto px-4 py-8">
        <p className="text-center text-gray-600">Cargando...</p>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-3xl font-bold text-gray-900">Pedidos</h1>
        <Button onClick={openModal} variant="primary">
          <Plus size={20} className="mr-2" />
          Nuevo Pedido
        </Button>
      </div>

      {error && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
          {error}
        </div>
      )}

      <div className="grid grid-cols-1 gap-4">
        {pedidos.map((pedido) => (
          <Card key={pedido.id}>
            <div className="flex justify-between items-start">
              <div className="flex-1">
                <div className="flex items-center gap-3 mb-2">
                  <h3 className="text-xl font-semibold text-gray-900">
                    Pedido #{pedido.codigoUnico}
                  </h3>
                  <span className={`px-3 py-1 rounded text-sm ${getEstadoBadgeClass(pedido.estado)}`}>
                    {pedido.estado}
                  </span>
                </div>
                
                <div className="grid grid-cols-1 md:grid-cols-3 gap-4 mb-4">
                  <div>
                    <p className="text-sm text-gray-600">
                      <span className="font-medium">Cliente:</span> {pedido.clienteNombre || (pedido.cliente ? `${pedido.cliente.nombre} ${pedido.cliente.apellido}` : 'N/A')}
                    </p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-600 flex items-center">
                      <Calendar size={16} className="mr-1" />
                      {new Date(pedido.fechaPedido).toLocaleDateString()}
                    </p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-900 font-semibold">
                      Total: Q{pedido.total.toFixed(2)}
                    </p>
                  </div>
                </div>

                <details className="mb-4">
                  <summary className="cursor-pointer text-primary-600 font-medium mb-2">
                    Ver {pedido.detalles.length} producto(s)
                  </summary>
                  <div className="pl-4 space-y-2">
                    {pedido.detalles.map((detalle, idx) => (
                      <div key={idx} className="bg-gray-50 p-3 rounded">
                        <p className="font-medium text-gray-900">{detalle.nombreProducto}</p>
                        <p className="text-sm text-gray-600">
                          Cantidad: {detalle.cantidad} × Q{detalle.precioUnitario.toFixed(2)} = Q{detalle.subtotal.toFixed(2)}
                        </p>
                      </div>
                    ))}
                  </div>
                </details>

                <div className="flex gap-2 flex-wrap">
                  {pedido.estado === 'PENDIENTE' && (
                    <Button onClick={() => handleUpdateEstado(pedido.id, 'PROCESANDO')} variant="secondary">
                      Procesar
                    </Button>
                  )}
                  {pedido.estado === 'PROCESANDO' && (
                    <Button onClick={() => handleUpdateEstado(pedido.id, 'ENVIADO')} variant="secondary">
                      Enviar
                    </Button>
                  )}
                  {pedido.estado === 'ENVIADO' && (
                    <Button onClick={() => handleUpdateEstado(pedido.id, 'ENTREGADO')} variant="success">
                      Entregar
                    </Button>
                  )}
                  {(pedido.estado === 'PENDIENTE' || pedido.estado === 'PROCESANDO') && (
                    <Button onClick={() => handleUpdateEstado(pedido.id, 'CANCELADO')} variant="danger">
                      Cancelar
                    </Button>
                  )}
                </div>
              </div>
            </div>
          </Card>
        ))}
      </div>

      {pedidos.length === 0 && (
        <Card>
          <p className="text-center text-gray-600 py-8">
            No hay pedidos registrados. ¡Crea uno nuevo!
          </p>
        </Card>
      )}

      {showModal && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50 overflow-y-auto">
          <div className="bg-white rounded-lg p-6 w-full max-w-2xl m-4">
            <div className="flex justify-between items-center mb-4">
              <h2 className="text-2xl font-bold">Nuevo Pedido</h2>
              <button onClick={closeModal} className="text-gray-500 hover:text-gray-700">
                <X size={24} />
              </button>
            </div>

            <form onSubmit={handleSubmit} className="space-y-4">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Cliente
                </label>
                <select
                  value={formData.clienteId}
                  onChange={(e) => setFormData({ ...formData, clienteId: e.target.value })}
                  className="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-primary-500 text-gray-900"
                  required
                >
                  <option value="">Seleccionar cliente</option>
                  {clientes.filter(c => c.activo).map((cliente) => (
                    <option key={cliente.id} value={cliente.id}>
                      {cliente.nombre} {cliente.apellido}
                    </option>
                  ))}
                </select>
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Proveedor (para factura automática)
                </label>
                <select
                  value={formData.proveedorId}
                  onChange={(e) => setFormData({ ...formData, proveedorId: e.target.value })}
                  className="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-primary-500 text-gray-900"
                >
                  <option value="">Proveedor por defecto</option>
                  {proveedores.filter(p => p.activo).map((proveedor) => (
                    <option key={proveedor.id} value={proveedor.id}>
                      {proveedor.nombreEmpresa}
                    </option>
                  ))}
                </select>
                <p className="text-xs text-gray-500 mt-1">
                  Si no seleccionas un proveedor, se usará el proveedor por defecto del sistema
                </p>
              </div>

              <div>
                <div className="flex justify-between items-center mb-2">
                  <label className="block text-sm font-medium text-gray-700">
                    Productos
                  </label>
                  <Button type="button" onClick={addDetalle} variant="secondary">
                    <Plus size={16} className="mr-1" />
                    Agregar
                  </Button>
                </div>

                <div className="space-y-3">
                  {formData.detalles.map((detalle, index) => (
                    <div key={index} className="border p-3 rounded-md relative">
                      {formData.detalles.length > 1 && (
                        <button
                          type="button"
                          onClick={() => removeDetalle(index)}
                          className="absolute top-2 right-2 text-red-500 hover:text-red-700"
                        >
                          <X size={20} />
                        </button>
                      )}
                      <div className="grid grid-cols-1 md:grid-cols-3 gap-2">
                        <Input
                          label="Producto"
                          value={detalle.nombreProducto}
                          onChange={(e) => updateDetalle(index, 'nombreProducto', e.target.value)}
                          required
                        />
                        <Input
                          label="Cantidad"
                          type="number"
                          value={detalle.cantidad}
                          onChange={(e) => updateDetalle(index, 'cantidad', parseInt(e.target.value))}
                          min="1"
                          required
                        />
                        <Input
                          label="Precio Unitario"
                          type="number"
                          step="0.01"
                          value={detalle.precioUnitario}
                          onChange={(e) => updateDetalle(index, 'precioUnitario', parseFloat(e.target.value))}
                          min="0.01"
                          required
                        />
                      </div>
                      <p className="text-sm text-gray-900 mt-2">
                        Subtotal: Q{(detalle.cantidad * detalle.precioUnitario).toFixed(2)}
                      </p>
                    </div>
                  ))}
                </div>

                <div className="mt-3 text-right">
                  <p className="text-lg font-semibold text-gray-900">
                    Total: Q{formData.detalles.reduce((sum, d) => sum + (d.cantidad * d.precioUnitario), 0).toFixed(2)}
                  </p>
                </div>
              </div>

              <div className="flex gap-3 pt-4">
                <Button type="submit" variant="primary" className="flex-1">
                  Crear Pedido
                </Button>
                <Button type="button" onClick={closeModal} variant="secondary" className="flex-1">
                  Cancelar
                </Button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
