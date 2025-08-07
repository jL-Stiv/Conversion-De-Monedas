import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        // Crear una instancia de ConsultaMoneda
        ConsultaMoneda consultaMoneda = new ConsultaMoneda();

        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner lectura = new Scanner(System.in);

        // Variable para almacenar la opción seleccionada
        int opcion;

        // Mostrar el menú
        do {
        System.out.println("""
             
             *******************************************
             Sea bienvenido/a al conversor de Moneda =]
             
             1) Dolar  =>>  Peso argentino
             2) Peso argentino =>>  Dolar
             3) Dolar  =>>  Real brasileño
             4) Real brasileño =>>  Dolar
             5) Dolar  =>>  Peso colombiano
             6) Peso colombiano =>>  Dolar
             7) Salir

             Elija una opcion Valida:
             *******************************************
             """);

            // Leer la opción seleccionada
            try {
                System.out.print("Elija una opción del Menu: ");
                opcion = Integer.parseInt(lectura.nextLine());

                // Procesar la opción seleccionada
                switch (opcion) {
                    case 1: // Dólar => Peso argentino
                        realizarConversion("USD", "ARS", consultaMoneda, lectura);
                        break;
                    case 2: // Peso argentino => Dólar
                        realizarConversion("ARS", "USD", consultaMoneda, lectura);
                        break;
                    case 3: // Dólar => Real brasileño
                        realizarConversion("USD", "BRL", consultaMoneda, lectura);
                        break;
                    case 4: // Real brasileño => Dólar
                        realizarConversion("BRL", "USD", consultaMoneda, lectura);
                        break;
                    case 5: // Dólar => Peso colombiano
                        realizarConversion("USD", "COP", consultaMoneda, lectura);
                        break;
                    case 6: // Peso colombiano => Dólar
                        realizarConversion("COP", "USD", consultaMoneda, lectura);
                        break;
                    case 7: // Salir
                        System.out.println("Gracias por usar el Conversor de Monedas. ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción inválida. Por favor, elija una opción válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                opcion = 0; // Forzar a repetir el menú
            }

        } while (opcion != 7);  // Repetir hasta que el usuario elija salir
        lectura.close();    // Cerrar el scanner

    }

        private static void realizarConversion(String monedaOrigen, String monedaDestino, ConsultaMoneda consultaMoneda, Scanner lectura) {
            try {
                // Obtener las tasas de conversión
                Monedas monedas = consultaMoneda.buscaMoneda(monedaOrigen);

                // Obtener la tasa de conversión específica
                double tasaConversion = obtenerTasaConversion(monedas, monedaDestino);

                // Solicitar al usuario la cantidad a convertir
                System.out.print("Ingrese la cantidad de Valor en [" + monedaOrigen + "] que desea Convertir: ");
                double cantidad = Double.parseDouble(lectura.nextLine());

                // Calcular el resultado
                double resultado = cantidad * tasaConversion;

                // Mostrar el resultado
                System.out.printf("Resultado: El valor %.2f [%s] corresponde al Valor final de =>>> %.2f [%s]%n", cantidad, monedaOrigen, resultado, monedaDestino);

            } catch (Exception e) {
                System.out.println("Error al realizar la conversión: " + e.getMessage());
            }
        }

        private static double obtenerTasaConversion(Monedas monedas, String monedaDestino){
            return switch (monedaDestino) {
                case "USD" -> monedas.conversion_rates().USD();
                case "COP" -> monedas.conversion_rates().COP();
                case "CLP" -> monedas.conversion_rates().CLP();
                case "BRL" -> monedas.conversion_rates().BRL();
                case "BOB" -> monedas.conversion_rates().BOB();
                case "ARS" -> monedas.conversion_rates().ARS();
                default -> throw new IllegalArgumentException("Moneda destino no soportada: " + monedaDestino);
            };
        }

}

        /*try {
            var monedaElegida = lectura.nextLine();
            Monedas monedas = consultaMoneda.buscaMoneda(monedaElegida);
            System.out.println(monedas);
        } catch (NumberFormatException e) {
            System.out.println("Moneda no Encontrada "+ e.getMessage());
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando la Aplicacion!!");
        }*/

