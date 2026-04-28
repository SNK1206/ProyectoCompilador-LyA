import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lexer {
    private final String codigoFuente;
    private int posicionActual = 0;
    private int lineaActual = 1;

    // Nuestro "Diccionario" de palabras reservadas
    private static final Map<String, TipoToken> palabrasReservadas;
    static {
        palabrasReservadas = new HashMap<>();
        palabrasReservadas.put("inicio", TipoToken.PR_INICIO);
        palabrasReservadas.put("fin", TipoToken.PR_FIN);
        palabrasReservadas.put("ESTACIONAMIENTO", TipoToken.PR_ESTACIONAMIENTO);
        palabrasReservadas.put("ESPACIO", TipoToken.PR_ESPACIO);
        palabrasReservadas.put("RESERVAR", TipoToken.PR_RESERVAR);
        palabrasReservadas.put("PARA", TipoToken.PR_PARA);
        palabrasReservadas.put("CLIENTE", TipoToken.PR_CLIENTE);
        palabrasReservadas.put("MONTO", TipoToken.PR_MONTO);
        // Se podran agregar mas palabras -- Nota: Antonio
    }

    public Lexer(String codigoFuente) {
        this.codigoFuente = codigoFuente;
    }

    // El motor principal que genera la lista de tokens
    public List<Token> analizar() {
        List<Token> tokens = new ArrayList<>();

        while (posicionActual < codigoFuente.length()) {
            char c = codigoFuente.charAt(posicionActual);

            // 1. Ignorar espacios en blanco y saltos de línea
            if (Character.isWhitespace(c)) {
                if (c == '\n') {
                    lineaActual++;
                }
                posicionActual++;
                continue;
            }

            // 2. Identificadores y Palabras Reservadas (Empiezan con letra)
            if (Character.isLetter(c)) {
                String palabra = leerPalabra();
                // Buscamos si es palabra reservada, si no, es un identificador común
                TipoToken tipo = palabrasReservadas.getOrDefault(palabra, TipoToken.IDENTIFICADOR);
                tokens.add(new Token(tipo, palabra, lineaActual));
                continue;
            }

            // 3. Números (Monto, tarifas, etc.)
            if (Character.isDigit(c)) {
                String numero = leerNumero();
                tokens.add(new Token(TipoToken.NUMERO, numero, lineaActual));
                continue;
            }

            // 4. Cadenas de texto (Nombres, placas entre comillas)
            if (c == '"') {
                String cadena = leerCadena();
                tokens.add(new Token(TipoToken.CADENA, cadena, lineaActual));
                continue;
            }

            // 5. Símbolos de puntuación
            if (c == ';') {
                tokens.add(new Token(TipoToken.PUNTO_COMA, ";", lineaActual));
                posicionActual++;
                continue;
            }

            // 6. Manejo de Errores Léxicos (Caracteres no reconocidos)
            System.err.println("[!] Error Léxico en línea " + lineaActual + ": Carácter no reconocido '" + c + "'");
            posicionActual++; // Avanzamos para no trabarnos en un ciclo infinito
        }

        // Al terminar, agregamos el token de Fin De Archivo
        tokens.add(new Token(TipoToken.EOF, "", lineaActual));
        return tokens;
    }

    // --- Métodos Auxiliares para extraer texto ---

    private String leerPalabra() {
        StringBuilder sb = new StringBuilder();
        while (posicionActual < codigoFuente.length() &&
                (Character.isLetterOrDigit(codigoFuente.charAt(posicionActual)) || codigoFuente.charAt(posicionActual) == '_')) {
            sb.append(codigoFuente.charAt(posicionActual));
            posicionActual++;
        }
        return sb.toString();
    }

    private String leerNumero() {
        StringBuilder sb = new StringBuilder();
        while (posicionActual < codigoFuente.length() && Character.isDigit(codigoFuente.charAt(posicionActual))) {
            sb.append(codigoFuente.charAt(posicionActual));
            posicionActual++;
        }
        return sb.toString();
    }

    private String leerCadena() {
        StringBuilder sb = new StringBuilder();
        posicionActual++; // Saltamos la primera comilla '"'

        while (posicionActual < codigoFuente.length() && codigoFuente.charAt(posicionActual) != '"') {
            sb.append(codigoFuente.charAt(posicionActual));
            posicionActual++;
        }

        if (posicionActual < codigoFuente.length()) {
            posicionActual++; // Saltamos la comilla de cierre '"'
        } else {
            System.err.println("[!] Error Léxico en línea " + lineaActual + ": Cadena sin cerrar.");
        }

        return sb.toString();
    }
}
