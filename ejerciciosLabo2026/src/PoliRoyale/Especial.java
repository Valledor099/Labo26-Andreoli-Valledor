package PoliRoyale;

public class Especial extends Carta implements Jugable {
    private int bonus;
    private int costoElixir;

    public Especial(String nombre, int danio, int vida, Arena arenaDesbloqueo, int bonus, int costoElixir) {
        super(nombre, danio, vida, arenaDesbloqueo);
        this.bonus = bonus;
        this.costoElixir = costoElixir;
    }

    public int getCostoElixir() {
        return costoElixir;
    }

    public void setCostoElixir(int costoElixir) {
        this.costoElixir = costoElixir;
    }

    public int getBonus() {
        return bonus;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }

    @Override
    public void invocarCarta(int elixir) { // TODO: Condición invertida
        if (getCostoElixir() < elixir) {
            System.out.println("Elixir suficiente para que esta carta sea usada");
        } else {
            throw new ElixirInsuficiente("No hay elixir suficiente");
        }
    }

    @Override
    public void descripcionCarta() {
        System.out.println("Soy una carta especial y puedo contra todo!");
    }

    @Override
    public void recibirDanio(int danio) {
        if (getVida() > danio) {
            setVida(getVida() - danio);
            System.out.println("Sigo en combate hasta el final!");
        } else { // TODO: Falta actualizar
            System.out.println("Mori en batalla protegiendo a mi rey!");
        }
    }

    @Override
    public void evolucionarCarta(int vidaExtra) {
        setVida(getVida() + vidaExtra);
        this.setBonus(getBonus() + 2);
    }

    @Override
    public void fraseIconica() {
        System.out.println("Soy una carta especial de nivel " + getArenaDesbloqueo()
                + " y mi costo de elixir actual es: " + getCostoElixir());
    }
}
