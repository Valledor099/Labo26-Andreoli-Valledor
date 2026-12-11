package Repaso;

public enum ZonaOperacion {
    URBANA("z-01",50),SUBURBANA("z-02",60),INDUSTRIAL("z-03",70),PUERTO("z-04",80);

    private String codigoArea;
    private int velocidadM;

    private ZonaOperacion(String codigoArea, int velocidadM) {
        this.codigoArea = codigoArea;
        this.velocidadM = velocidadM;
    }

    public String getCodigoArea() {
        return codigoArea;
    }

    public int getVelocidadM() {
        return velocidadM;
    }
}
