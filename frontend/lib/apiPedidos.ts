import axios from 'axios';

const API_PEDIDOS_BASE_URL = process.env.NEXT_PUBLIC_API_PEDIDOS_URL || 'http://localhost:8081';

const apiPedidos = axios.create({
  baseURL: API_PEDIDOS_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Interceptor para manejo de errores
apiPedidos.interceptors.response.use(
  (response) => response,
  (error) => {
    console.error('Error en API Pedidos:', error.response?.data || error.message);
    return Promise.reject(error);
  }
);

export default apiPedidos;
