public class CalcularRecursivo {

        private static double MONTO_BASE = 55.0;
        private static double MONTO_DEPENDIENTE = 15.0;
        private static double FACTOR_RURAL = 1.15;

        // Solo cambié private por public para poder usarlo desde main
        public static double calcularRecursivo(int dependientes, boolean esRural){

            // caso base
            if (dependientes == 0) {
                return esRural ? MONTO_BASE * FACTOR_RURAL : MONTO_BASE;
            }

            double montoAnterior = calcularRecursivo(dependientes - 1, esRural);
            double adicional = esRural ? MONTO_DEPENDIENTE * FACTOR_RURAL : MONTO_DEPENDIENTE;

            return montoAnterior + adicional;
        }
        public static double calcularConError(int dependientes, boolean esRural){

            if (dependientes < -100){
                return MONTO_BASE;
            }
            return calcularConError(dependientes + 1, esRural);
        }


        public static void main(String[] args) {
            System.out.println("Caso 1: Zona Urbana$ " + calcularRecursivo(0, false));
            System.out.println("Caso 2: Zona Urbana$ " + calcularRecursivo(3, false));
            System.out.println("Caso 3: Zona rural $ " + calcularRecursivo(2, true));

            System.out.println(calcularConError(1, false));
        }
    }