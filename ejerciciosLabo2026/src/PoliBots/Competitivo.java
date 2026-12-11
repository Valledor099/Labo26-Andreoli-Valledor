package PoliBots;

public interface Competitivo {

    public boolean compatibilidad(int ancho);

    public int calcularPuntaje(int objetivosCumplidos, int tiempo);

    public String categoria();

}
