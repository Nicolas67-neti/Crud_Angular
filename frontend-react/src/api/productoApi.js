import axios from "axios";

const API_URL = "http://localhost:9391/api/productos";

export const listarProductos = () => axios.get(API_URL);
export const buscarProducto = (id) => axios.get(`${API_URL}/${id}`);
export const crearProducto = (producto) => axios.post(API_URL, producto);
export const actualizarProducto = (id, producto) => axios.put(`${API_URL}/${id}`, producto);
export const eliminarProducto = (id) => axios.delete(`${API_URL}/${id}`);