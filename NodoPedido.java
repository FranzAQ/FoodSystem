public class NodoPedido {

    String cliente;
    String pedido;
    int mesa;
    double total;
    String estado;

    NodoPedido siguiente;
    NodoPedido anterior;

    public NodoPedido(String cliente, String pedido,
                       int mesa, double total,
                       String estado) {

        this.cliente = cliente;
        this.pedido = pedido;
        this.mesa = mesa;
        this.total = total;
        this.estado = estado;

        siguiente = null;
        anterior = null;
    }
}
