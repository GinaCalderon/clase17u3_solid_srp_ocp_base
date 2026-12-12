public class CalculadoraFactura {
    public double calcularSubtotalConDescuento(Factura f, PoliticaDescuento p) {
        return f.getMontoBase() - p.calcularDescuento(f.getMontoBase());
    }

    public double calcularIva(double subtotal) {
        return subtotal * 0.15;
    }

    public double calcularTotal(Factura f, PoliticaDescuento p) {
        double sub = calcularSubtotalConDescuento(f, p);
        return sub + calcularIva(sub);
    }
}
