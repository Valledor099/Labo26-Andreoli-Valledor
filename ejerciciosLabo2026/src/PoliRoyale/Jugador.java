package PoliRoyale;

public class Jugador {
    private String nombre;
    private int tag;
    private String clan;
    private Arena arena;
    private int nivelRey;

    public Jugador(String nombre, int tag, String clan, Arena arena, int nivelRey) {
        this.nombre = nombre;
        this.tag = tag;
        this.clan = clan;
        this.arena = arena;
        this.nivelRey = nivelRey;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTag() {
        return tag;
    }

    public void setTag(int tag) {
        this.tag = tag;
    }

    public String getClan() {
        return clan;
    }

    public void setClan(String clan) {
        this.clan = clan;
    }

    public Arena getArena() {
        return arena;
    }

    public void setArena(Arena arena) {
        this.arena = arena;
    }

    public int getNivelRey() {
        return nivelRey;
    }

    public void setNivelRey(int nivelRey) {
        this.nivelRey = nivelRey;
    }


}
