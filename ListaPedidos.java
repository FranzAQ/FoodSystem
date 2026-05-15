public class ListaPedidos {

    NodoPedido inicio;
    NodoPedido fin;

    public ListaPedidos() {

        inicio = null;
        fin = null;
    }

    // AGREGAR PEDIDO
    public void agregarPedido(String cliente,
                              String pedido,
                              int mesa,
                              double total,
                              String estado) {

        NodoPedido nuevo = new NodoPedido(
                cliente,
                pedido,
                mesa,
                total,
                estado
        );

        if (inicio == null) {

            inicio = fin = nuevo;

        } else {

            fin.siguiente = nuevo;
            nuevo.anterior = fin;
            fin = nuevo;
        }
    }

    // MOSTRAR PEDIDOS
    public String mostrarPedidos() {

        if (inicio == null) {

            return "No existen pedidos";
        }

        String lista = "";

        NodoPedido aux = inicio;

        while (aux != null) {

            lista += "Cliente: " + aux.cliente
                    + "\nPedido: " + aux.pedido
                    + "\nMesa: " + aux.mesa
                    + "\nTotal: " + aux.total
                    + "\nEstado: " + aux.estado
                    + "\n-----------------\n";

            aux = aux.siguiente;
        }

        return lista;
    }

    // BUSCAR PEDIDO
    public String buscarPedido(String nombreCliente) {

        NodoPedido aux = inicio;

        while (aux != null) {

            if (aux.cliente.equalsIgnoreCase(nombreCliente)) {

                return "Pedido encontrado";
            }

            aux = aux.siguiente;
        }

        return "Pedido no encontrado";
    }

    // CAMBIAR ESTADO
    public boolean cambiarEstado(String nombreCliente,
                                 String nuevoEstado) {

        NodoPedido aux = inicio;

        while (aux != null) {

            if (aux.cliente.equalsIgnoreCase(nombreCliente)) {

                aux.estado = nuevoEstado;

                return true;
            }

            aux = aux.siguiente;
        }

        return false;
    }

    // ELIMINAR PEDIDO
    public boolean eliminarPedido(String nombreCliente) {

        NodoPedido aux = inicio;

        while (aux != null) {

            if (aux.cliente.equalsIgnoreCase(nombreCliente)) {

                // SOLO UN NODO
                if (inicio == fin) {

                    inicio = null;
                    fin = null;
                }

                // ELIMINAR INICIO
                else if (aux == inicio) {

                    inicio = inicio.siguiente;
                    inicio.anterior = null;
                }

                // ELIMINAR FINAL
                else if (aux == fin) {

                    fin = fin.anterior;
                    fin.siguiente = null;
                }

                // ELIMINAR EN MEDIO
                else {

                    aux.anterior.siguiente = aux.siguiente;
                    aux.siguiente.anterior = aux.anterior;
                }

                return true;
            }

            aux = aux.siguiente;
        }

        return false;
    }

    // CALCULAR VENTAS
    public double calcularVentas() {

        NodoPedido aux = inicio;

        double totalVentas = 0;

        while (aux != null) {

            totalVentas += aux.total;

            aux = aux.siguiente;
        }

        return totalVentas;
    }
}