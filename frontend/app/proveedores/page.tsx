'use client';

import { useState, useEffect } from 'react';
import { Plus, Edit, Trash2, X } from 'lucide-react';
import Card from '@/components/Card';
import Button from '@/components/Button';
import Input from '@/components/Input';
import { Proveedor, ApiError } from '@/lib/types';
import { proveedorService } from '@/lib/servicesFacturas';

export default function ProveedoresPage() {
  const [proveedores, setProveedores] = useState<Proveedor[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [showModal, setShowModal] = useState(false);
  const [editingProveedor, setEditingProveedor] = useState<Proveedor | null>(null);
  const [formData, setFormData] = useState({
    nombreEmpresa: '',
    contacto: '',
    telefono: '',
    email: '',
    direccion: ''
  });

  useEffect(() => {
    loadProveedores();
  }, []);

  const loadProveedores = async () => {
    try {
      setLoading(true);
      const data = await proveedorService.getAll();
      setProveedores(data);
      setError(null);
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError.message || 'Error al cargar proveedores');
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      if (editingProveedor) {
        await proveedorService.update(editingProveedor.id, formData);
      } else {
        await proveedorService.create(formData);
      }
      await loadProveedores();
      closeModal();
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError.message || 'Error al guardar proveedor');
    }
  };

  const handleDelete = async (id: number) => {
    if (!confirm('¿Estás seguro de eliminar este proveedor?')) return;
    
    try {
      await proveedorService.delete(id);
      await loadProveedores();
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError.message || 'Error al eliminar proveedor');
    }
  };

  const openModal = (proveedor?: Proveedor) => {
    if (proveedor) {
      setEditingProveedor(proveedor);
      setFormData({
        nombreEmpresa: proveedor.nombreEmpresa,
        contacto: proveedor.contacto || '',
        telefono: proveedor.telefono || '',
        email: proveedor.email || '',
        direccion: proveedor.direccion || ''
      });
    } else {
      setEditingProveedor(null);
      setFormData({
        nombreEmpresa: '',
        contacto: '',
        telefono: '',
        email: '',
        direccion: ''
      });
    }
    setShowModal(true);
  };

  const closeModal = () => {
    setShowModal(false);
    setEditingProveedor(null);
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
        <h1 className="text-3xl font-bold text-gray-900">Proveedores</h1>
        <Button onClick={() => openModal()} variant="primary">
          <Plus size={20} className="mr-2" />
          Nuevo Proveedor
        </Button>
      </div>

      {error && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
          {error}
        </div>
      )}

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
        {proveedores.map((proveedor) => (
          <Card key={proveedor.id}>
            <div className="flex justify-between items-start mb-3">
              <div>
                <h3 className="text-xl font-semibold text-gray-900">
                  {proveedor.nombreEmpresa}
                </h3>
                <p className="text-sm text-gray-500">ID: {proveedor.id}</p>
              </div>
              <span className={`px-2 py-1 rounded text-xs ${
                proveedor.activo ? 'bg-green-100 text-green-800' : 'bg-gray-100 text-gray-800'
              }`}>
                {proveedor.activo ? 'Activo' : 'Inactivo'}
              </span>
            </div>
            
            <div className="space-y-2 mb-4">
              {proveedor.contacto && (
                <p className="text-sm text-gray-600">
                  <span className="font-medium">Contacto:</span> {proveedor.contacto}
                </p>
              )}
              {proveedor.telefono && (
                <p className="text-sm text-gray-600">
                  <span className="font-medium">Teléfono:</span> {proveedor.telefono}
                </p>
              )}
              {proveedor.email && (
                <p className="text-sm text-gray-600">
                  <span className="font-medium">Email:</span> {proveedor.email}
                </p>
              )}
              {proveedor.direccion && (
                <p className="text-sm text-gray-600">
                  <span className="font-medium">Dirección:</span> {proveedor.direccion}
                </p>
              )}
            </div>

            <div className="flex gap-2">
              <Button onClick={() => openModal(proveedor)} variant="secondary" className="flex-1">
                <Edit size={16} className="mr-2" />
                Editar
              </Button>
              <Button onClick={() => handleDelete(proveedor.id)} variant="danger" className="flex-1">
                <Trash2 size={16} className="mr-2" />
                Eliminar
              </Button>
            </div>
          </Card>
        ))}
      </div>

      {proveedores.length === 0 && (
        <Card>
          <p className="text-center text-gray-600 py-8">
            No hay proveedores registrados. ¡Crea uno nuevo!
          </p>
        </Card>
      )}

      {showModal && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white rounded-lg p-6 w-full max-w-md">
            <div className="flex justify-between items-center mb-4">
              <h2 className="text-2xl font-bold">
                {editingProveedor ? 'Editar Proveedor' : 'Nuevo Proveedor'}
              </h2>
              <button onClick={closeModal} className="text-gray-500 hover:text-gray-700">
                <X size={24} />
              </button>
            </div>

            <form onSubmit={handleSubmit} className="space-y-4">
              <Input
                label="Nombre de la Empresa"
                value={formData.nombreEmpresa}
                onChange={(e) => setFormData({ ...formData, nombreEmpresa: e.target.value })}
                required
              />
              <Input
                label="Nombre de Contacto"
                value={formData.contacto}
                onChange={(e) => setFormData({ ...formData, contacto: e.target.value })}
              />
              <Input
                label="Teléfono"
                value={formData.telefono}
                onChange={(e) => setFormData({ ...formData, telefono: e.target.value })}
              />
              <Input
                label="Email"
                type="email"
                value={formData.email}
                onChange={(e) => setFormData({ ...formData, email: e.target.value })}
              />
              <Input
                label="Dirección"
                value={formData.direccion}
                onChange={(e) => setFormData({ ...formData, direccion: e.target.value })}
              />

              <div className="flex gap-3 pt-4">
                <Button type="submit" variant="primary" className="flex-1">
                  {editingProveedor ? 'Actualizar' : 'Crear'}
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
