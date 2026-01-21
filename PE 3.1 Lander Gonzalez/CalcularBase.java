public class CalcularBase {
    private static double MONTO_BASE = 55.0;
    private static double MONTO_DEPENDIENTE = 15.0;
    private static double FACTOR_RURAL = 1.15;

    public double calculo(int dependientes, boolean esRural){
        double monto = MONTO_BASE;
        for (int i = 0; i < dependientes; i++) {
            monto += MONTO_DEPENDIENTE;
        }
        return esRural ? monto * FACTOR_RURAL : monto;
    }

    public static void main(String[] args){
        CalcularBase cb = new CalcularBase();

        System.out.println("Caso 1: Zona urbana $" + cb.calculo(0, false)); 
        System.out.println("Caso 2 Aldrrin: Zona urbana $" + cb.calculo(3, false)); 
        
    }
}
