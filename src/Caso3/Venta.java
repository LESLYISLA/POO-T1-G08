package Caso3;

class Venta {
    private Producto producto;
    private int cantidad;
    private double total;

    public Venta(Producto producto, int cantidad) throws Exception {
        this.producto = producto;
        this.cantidad = cantidad;
        producto.disminuirStock(cantidad);
        this.total = cantidad * producto.getPrecio();
    }

    public double getTotal() { return total; }

    @Override
    public String toString() {
        return "Venta de " + cantidad + " x " + producto.getNombre() + " = S/ " + total;
    }
}