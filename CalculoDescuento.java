public class CalculoDescuento {

    // Función para calcular el descuento
    public static double calcular_descuento(double montoTotal, double porcentaje) {
        return montoTotal * (porcentaje / 100);
    }

    // Sobrecarga con valor predeterminado de 10%
    public static double calcular_descuento(double montoTotal) {
        return calcular_descuento(montoTotal, 10);
    }

    public static void main(String[] args) {
        // Ejemplo 1: usando el descuento predeterminado (10%)
        double monto1 = 200;
        double descuento1 = calcular_descuento(monto1);
        double total1 = monto1 - descuento1;

        System.out.println("Compra: $" + monto1);
        System.out.println("Descuento aplicado: $" + descuento1);
        System.out.println("Total a pagar: $" + total1);
        System.out.println();

        // Ejemplo 2: usando un descuento personalizado (15%)
        double monto2 = 500;
        double descuento2 = calcular_descuento(monto2, 15);
        double total2 = monto2 - descuento2;

        System.out.println("Compra: $" + monto2);
        System.out.println("Descuento aplicado: $" + descuento2);
        System.out.println("Total a pagar: $" + total2);
    }
}
