import Link from 'next/link';
import { Users, ShoppingCart, FileText, Package } from 'lucide-react';

export default function Navbar() {
  return (
    <nav className="bg-primary-600 text-white shadow-lg">
      <div className="container mx-auto px-4">
        <div className="flex items-center justify-between h-16">
          <Link href="/" className="text-xl font-bold">
            Sistema de Gestión Empresarial
          </Link>
          
          <div className="flex space-x-6">
            <Link
              href="/clientes"
              className="flex items-center space-x-2 hover:bg-primary-700 px-3 py-2 rounded-md transition"
            >
              <Users size={20} />
              <span>Clientes</span>
            </Link>
            
            <Link
              href="/pedidos"
              className="flex items-center space-x-2 hover:bg-primary-700 px-3 py-2 rounded-md transition"
            >
              <ShoppingCart size={20} />
              <span>Pedidos</span>
            </Link>
            
            <Link
              href="/proveedores"
              className="flex items-center space-x-2 hover:bg-primary-700 px-3 py-2 rounded-md transition"
            >
              <Package size={20} />
              <span>Proveedores</span>
            </Link>
            
            <Link
              href="/facturas"
              className="flex items-center space-x-2 hover:bg-primary-700 px-3 py-2 rounded-md transition"
            >
              <FileText size={20} />
              <span>Facturas</span>
            </Link>
          </div>
        </div>
      </div>
    </nav>
  );
}
