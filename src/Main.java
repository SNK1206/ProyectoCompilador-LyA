import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Escribimos un pequeño código de prueba en "SmartParking Lang"
        String codigoPrueba =
                "inicio\n" +
                        "    ESTACIONAMIENTO \"Plaza Central\";\n" +
                        "    ESPACIO A12;\n" +
                        "    CLIENTE \"Luis\";\n" +
                        "    PAGO_ANUAL \"Luis\" MONTO 12000;\n" +
                        "fin";

        System.out.println("Iniciando Compilador SmartParking Lang...\n");
        System.out.println("--- CÓDIGO FUENTE ---");
        System.out.println(codigoPrueba);
        System.out.println("\n--- RESULTADO DEL ANÁLISIS LÉXICO (TOKENS) ---");

        // 2. Creamos la instancia de nuestro Lexer
        Lexer lexer = new Lexer(codigoPrueba);

        // 3. Ejecutamos el escaneo
        List<Token> tokens = lexer.analizar();

        // 4. Imprimimos el resultado pieza por pieza
        for (Token t : tokens) {
            System.out.println(t.toString() + " -> Línea: " + t.linea);
        }
    }
};