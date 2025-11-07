import axios from 'axios';

const API_FACTURAS_BASE_URL = process.env.NEXT_PUBLIC_API_FACTURAS_URL || 'http://localhost:8082';

const apiFacturas = axios.create({
  baseURL: API_FACTURAS_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Interceptor para manejo de errores
apiFacturas.interceptors.response.use(
  (response) => response,
  (error) => {
    console.error('Error en API Facturas:', error.response?.data || error.message);
    return Promise.reject(error);
  }
);

export default apiFacturas;
