public interface OrderRepository {
    /** Guarda el pedido por identificador y reemplaza uno anterior con el mismo ID. */
    void save(Order order);

    /** Devuelve el pedido guardado o null si el identificador no existe. */
    Order find(String id);
}
