package PoliRoyale;

public abstract class Carta {
    private String nombre;
    private int danio;
    private int vida;
    private Arena arenaDesbloqueo;

    public Carta(String nombre, int danio, int vida, Arena arenaDesbloqueo) {
        this.nombre = nombre;
        this.danio = danio;
        this.vida = vida;
        this.arenaDesbloqueo = arenaDesbloqueo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDanio() {
        return danio;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public Arena getArenaDesbloqueo() {
        return arenaDesbloqueo;
    }

    public void setArenaDesbloqueo(Arena arenaDesbloqueo) {
        this.arenaDesbloqueo = arenaDesbloqueo;
    }

    public void fraseIconica() { // TODO: Tiene que ser abstracto y retornar la frase.

    }

}
