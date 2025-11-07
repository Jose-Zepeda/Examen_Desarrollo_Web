/** @type {import('next').NextConfig} */
const nextConfig = {
  reactStrictMode: true,
  env: {
    NEXT_PUBLIC_API_PEDIDOS_URL: process.env.NEXT_PUBLIC_API_PEDIDOS_URL || 'http://localhost:8081',
    NEXT_PUBLIC_API_FACTURAS_URL: process.env.NEXT_PUBLIC_API_FACTURAS_URL || 'http://localhost:8082',
  },
}

module.exports = nextConfig
