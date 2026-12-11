package PoliRoyale;

public class Epica extends Carta{
    private int tiempoEspera;

    public Epica(String nombre, int danio, int vida, Arena arenaDesbloqueo, int tiempoEspera) {
        super(nombre, danio, vida, arenaDesbloqueo);
        this.tiempoEspera = tiempoEspera;
    }

    public int getTiempoEspera() {
        return tiempoEspera;
    }

    public void setTiempoEspera(int tiempoEspera) {
        this.tiempoEspera = tiempoEspera;
    }

    @Override
    public void fraseIconica() {
        System.out.println("Soy una carta epica, me jugaron y me desbloqueo en: " + getTiempoEspera());
    }



}
