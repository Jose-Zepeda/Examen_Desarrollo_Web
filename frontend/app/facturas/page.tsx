'use client';

import { useState, useEffect } from 'react';
import { Plus, Eye, X, Calendar, DollarSign } from 'lucide-react';
import Card from '@/components/Card';
import Button from '@/components/Button';
import Input from '@/components/Input';
import { Factura, Proveedor, ApiError } from '@/lib/types';
import { facturaService, proveedorService } from '@/lib/servicesFacturas';

export default function FacturasPage() {
  const [facturas, setFacturas] = useState<Factura[]>([]);
  const [proveedores, setProveedores] = useState<Proveedor[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [showModal, setShowModal] = useState(false);
  const [formData, setFormData] = useState({
    proveedorId: '',
    numeroFactura: '',
    fechaEmision: '',
    fechaVencimiento: '',
    subtotal: 0,
    impuestos: 0,
    descuentos: 0,
    descripcion: ''
  });

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      setLoading(true);
      const [facturasData, proveedoresData] = await Promise.all([
        facturaService.getAll(),
        proveedorService.getAll()
      ]);
      setFacturas(facturasData);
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
      await facturaService.create({
        proveedorId: parseInt(formData.proveedorId),
        numeroFactura: formData.numeroFactura,
        fechaEmision: formData.fechaEmision,
        fechaVencimiento: formData.fechaVencimiento,
        subtotal: formData.subtotal,
        impuestos: formData.impuestos,
        descuentos: formData.descuentos,
        descripcion: formData.descripcion
      });
      await loadData();
      closeModal();
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError.message || 'Error al crear factura');
    }
  };

  const handleUpdateEstado = async (id: number, estado: string) => {
    try {
      await facturaService.updateEstado(id, estado);
      await loadData();
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError.message || 'Error al actualizar estado');
    }
  };

  const openModal = () => {
    const today = new Date().toISOString().split('T')[0];
    const nextMonth = new Date();
    nextMonth.setMonth(nextMonth.getMonth() + 1);
    const vencimiento = nextMonth.toISOString().split('T')[0];

    setFormData({
      proveedorId: '',
      numeroFactura: '',
      fechaEmision: today,
      fechaVencimiento: vencimiento,
      subtotal: 0,
      impuestos: 0,
      descuentos: 0,
      descripcion: ''
    });
    setShowModal(true);
  };

  const closeModal = () => {
    setShowModal(false);
  };

  const calcularTotal = () => {
    return formData.subtotal + formData.impuestos - formData.descuentos;
  };

  const getEstadoBadgeClass = (estado: string) => {
    switch (estado) {
      case 'PENDIENTE': return 'bg-yellow-100 text-yellow-800';
      case 'PAGADA': return 'bg-green-100 text-green-800';
      case 'VENCIDA': return 'bg-red-100 text-red-800';
      case 'CANCELADA': return 'bg-gray-100 text-gray-800';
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
        <h1 className="text-3xl font-bold text-gray-900">Facturas</h1>
        <Button onClick={openModal} variant="primary">
          <Plus size={20} className="mr-2" />
          Nueva Factura
        </Button>
      </div>

      {error && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
          {error}
        </div>
      )}

      <div className="grid grid-cols-1 gap-4">
        {facturas.map((factura) => (
          <Card key={factura.id}>
            <div className="flex justify-between items-start">
              <div className="flex-1">
                <div className="flex items-center gap-3 mb-2">
                  <h3 className="text-xl font-semibold text-gray-900">
                    Factura #{factura.numeroFactura}
                  </h3>
                  <span className={`px-3 py-1 rounded text-sm ${getEstadoBadgeClass(factura.estado)}`}>
                    {factura.estado}
                  </span>
                </div>
                
                <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4 mb-4">
                  <div>
                    <p className="text-sm text-gray-600">
                      <span className="font-medium">Proveedor:</span> {factura.proveedor?.nombreEmpresa || 'N/A'}
                    </p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-600 flex items-center">
                      <Calendar size={16} className="mr-1" />
                      Emisión: {new Date(factura.fechaEmision).toLocaleDateString()}
                    </p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-600 flex items-center">
                      <Calendar size={16} className="mr-1" />
                      Vence: {new Date(factura.fechaVencimiento).toLocaleDateString()}
                    </p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-900 font-semibold flex items-center">
                      <DollarSign size={16} className="mr-1" />
                      Q{factura.total.toFixed(2)}
                    </p>
                  </div>
                </div>

                {factura.descripcion && (
                  <p className="text-sm text-gray-600 mb-4">
                    <span className="font-medium">Descripción:</span> {factura.descripcion}
                  </p>
                )}

                <details className="mb-4">
                  <summary className="cursor-pointer text-primary-600 font-medium mb-2">
                    Ver desglose
                  </summary>
                  <div className="pl-4 space-y-1 bg-gray-50 p-3 rounded">
                    <p className="text-sm text-gray-900">
                      <span className="font-medium">Subtotal:</span> Q{factura.subtotal.toFixed(2)}
                    </p>
                    <p className="text-sm text-gray-900">
                      <span className="font-medium">Impuestos:</span> Q{factura.impuestos.toFixed(2)}
                    </p>
                    <p className="text-sm text-gray-900">
                      <span className="font-medium">Descuentos:</span> -Q{factura.descuentos.toFixed(2)}
                    </p>
                    <p className="text-sm font-bold border-t pt-2 mt-2 text-gray-900">
                      <span className="font-medium">Total:</span> Q{factura.total.toFixed(2)}
                    </p>
                  </div>
                </details>

                <div className="flex gap-2 flex-wrap">
                  {factura.estado === 'PENDIENTE' && (
                    <>
                      <Button onClick={() => handleUpdateEstado(factura.id, 'PAGADA')} variant="success">
                        Marcar como Pagada
                      </Button>
                      <Button onClick={() => handleUpdateEstado(factura.id, 'CANCELADA')} variant="danger">
                        Cancelar
                      </Button>
                    </>
                  )}
                </div>
              </div>
            </div>
          </Card>
        ))}
      </div>

      {facturas.length === 0 && (
        <Card>
          <p className="text-center text-gray-600 py-8">
            No hay facturas registradas. ¡Crea una nueva!
          </p>
        </Card>
      )}

      {showModal && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50 overflow-y-auto">
          <div className="bg-white rounded-lg p-6 w-full max-w-2xl m-4">
            <div className="flex justify-between items-center mb-4">
              <h2 className="text-2xl font-bold">Nueva Factura</h2>
              <button onClick={closeModal} className="text-gray-500 hover:text-gray-700">
                <X size={24} />
              </button>
            </div>

            <form onSubmit={handleSubmit} className="space-y-4">
              <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">
                    Proveedor
                  </label>
                  <select
                    value={formData.proveedorId}
                    onChange={(e) => setFormData({ ...formData, proveedorId: e.target.value })}
                    className="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-primary-500 text-gray-900"
                    required
                  >
                    <option value="">Seleccionar proveedor</option>
                    {proveedores.filter(p => p.activo).map((proveedor) => (
                      <option key={proveedor.id} value={proveedor.id}>
                        {proveedor.nombreEmpresa}
                      </option>
                    ))}
                  </select>
                </div>

                <Input
                  label="Número de Factura"
                  value={formData.numeroFactura}
                  onChange={(e) => setFormData({ ...formData, numeroFactura: e.target.value })}
                  required
                />
              </div>

              <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                <Input
                  label="Fecha de Emisión"
                  type="date"
                  value={formData.fechaEmision}
                  onChange={(e) => setFormData({ ...formData, fechaEmision: e.target.value })}
                  required
                />
                <Input
                  label="Fecha de Vencimiento"
                  type="date"
                  value={formData.fechaVencimiento}
                  onChange={(e) => setFormData({ ...formData, fechaVencimiento: e.target.value })}
                  required
                />
              </div>

              <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
                <Input
                  label="Subtotal (Q)"
                  type="number"
                  step="0.01"
                  value={formData.subtotal}
                  onChange={(e) => setFormData({ ...formData, subtotal: parseFloat(e.target.value) })}
                  min="0"
                  required
                />
                <Input
                  label="Impuestos (Q)"
                  type="number"
                  step="0.01"
                  value={formData.impuestos}
                  onChange={(e) => setFormData({ ...formData, impuestos: parseFloat(e.target.value) })}
                  min="0"
                  required
                />
                <Input
                  label="Descuentos (Q)"
                  type="number"
                  step="0.01"
                  value={formData.descuentos}
                  onChange={(e) => setFormData({ ...formData, descuentos: parseFloat(e.target.value) })}
                  min="0"
                  required
                />
              </div>

              <div className="bg-primary-50 p-3 rounded">
                <p className="text-lg font-bold text-primary-900">
                  Total: Q{calcularTotal().toFixed(2)}
                </p>
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Descripción
                </label>
                <textarea
                  value={formData.descripcion}
                  onChange={(e) => setFormData({ ...formData, descripcion: e.target.value })}
                  className="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-primary-500 text-gray-900"
                  rows={3}
                />
              </div>

              <div className="flex gap-3 pt-4">
                <Button type="submit" variant="primary" className="flex-1">
                  Crear Factura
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
