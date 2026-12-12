import java.util.Locale;

public class FormateadorFactura {
    public String formatearResumen(Factura f, PoliticaDescuento p, double total) {
        return f.getNumero()
                + " | " + f.getCliente()
                + " | Politica: " + p.getNombre()
                + " | Total: $" + String.format(Locale.US, "%.2f", total);
    }
}
