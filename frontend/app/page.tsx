import Link from 'next/link';
import { Users, ShoppingCart, FileText, Package } from 'lucide-react';

export default function Home() {
  return (
    <div className="container mx-auto px-4 py-8">
      <div className="text-center mb-12">
        <h1 className="text-4xl font-bold text-gray-900 mb-4">
          Sistema de Gestión Empresarial
        </h1>
        <p className="text-xl text-gray-600">
          Gestiona pedidos, facturas, clientes y proveedores de forma eficiente
        </p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <Link href="/clientes" className="group">
          <div className="bg-white rounded-lg shadow-md p-6 hover:shadow-xl transition-shadow">
            <div className="flex items-center justify-center w-16 h-16 bg-blue-100 rounded-full mb-4 mx-auto group-hover:bg-blue-200 transition">
              <Users size={32} className="text-blue-600" />
            </div>
            <h2 className="text-xl font-semibold text-center mb-2">Clientes</h2>
            <p className="text-gray-600 text-center">
              Gestiona tus clientes y consulta su información
            </p>
          </div>
        </Link>

        <Link href="/pedidos" className="group">
          <div className="bg-white rounded-lg shadow-md p-6 hover:shadow-xl transition-shadow">
            <div className="flex items-center justify-center w-16 h-16 bg-green-100 rounded-full mb-4 mx-auto group-hover:bg-green-200 transition">
              <ShoppingCart size={32} className="text-green-600" />
            </div>
            <h2 className="text-xl font-semibold text-center mb-2">Pedidos</h2>
            <p className="text-gray-600 text-center">
              Registra y gestiona pedidos de clientes
            </p>
          </div>
        </Link>

        <Link href="/proveedores" className="group">
          <div className="bg-white rounded-lg shadow-md p-6 hover:shadow-xl transition-shadow">
            <div className="flex items-center justify-center w-16 h-16 bg-purple-100 rounded-full mb-4 mx-auto group-hover:bg-purple-200 transition">
              <Package size={32} className="text-purple-600" />
            </div>
            <h2 className="text-xl font-semibold text-center mb-2">Proveedores</h2>
            <p className="text-gray-600 text-center">
              Administra tus proveedores
            </p>
          </div>
        </Link>

        <Link href="/facturas" className="group">
          <div className="bg-white rounded-lg shadow-md p-6 hover:shadow-xl transition-shadow">
            <div className="flex items-center justify-center w-16 h-16 bg-orange-100 rounded-full mb-4 mx-auto group-hover:bg-orange-200 transition">
              <FileText size={32} className="text-orange-600" />
            </div>
            <h2 className="text-xl font-semibold text-center mb-2">Facturas</h2>
            <p className="text-gray-600 text-center">
              Registra facturas de proveedores
            </p>
          </div>
        </Link>
      </div>
    </div>
  );
}
