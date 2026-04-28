public class Token {
    public final TipoToken tipo;
    public final String lexema; // La palabra exacta que escribió el usuario
    public final int linea;     // La línea donde se encontró (¡vital para detectar errores!)

    public Token(TipoToken tipo, String lexema, int linea) {
        this.tipo = tipo;
        this.lexema = lexema;
        this.linea = linea;
    }

    @Override
    public String toString() {
        return "<" + tipo + ", '" + lexema + "'>";
    }
}
