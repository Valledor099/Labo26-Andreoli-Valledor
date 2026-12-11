package PoliRoyale;

public class Comun extends Carta implements Jugable {
    public static int costoElixir; // TODO: Hay que inicializarlo

    public Comun(String nombre, int danio, int vida, Arena arenaDesbloqueo, int costoElixir) {
        super(nombre, danio, vida, arenaDesbloqueo);
    }

    public static int getCostoElixir() {
        return costoElixir;
    }

    public static void setCostoElixir(int costoElixir) {
        Comun.costoElixir = costoElixir;
    }

    @Override
    public void invocarCarta(int elixir) throws ElixirInsuficiente {
        if (getCostoElixir() > elixir) {// TODO: La condición está invertida
            System.out.println("Elixir suficiente para que esta carta sea usada");
        } else {
            throw new ElixirInsuficiente("No hay elixir suficiente");
        }
    }

    @Override
    public void descripcionCarta() {
        System.out.println("Soy una carta comun pero no por eso soy debil!");
    }

    @Override
    public void recibirDanio(int danio) {
        if (getVida() < danio) {
            setVida(getVida() - danio);
            System.out.println("Sigo en combate hasta el final!");
        } else { // TODO: Falta actualizar la vida acá tambien
            System.out.println("Mori en batalla protegiendo a mi rey!");
        }
    }

    @Override
    public void evolucionarCarta(int vidaExtra) {
        setVida(getVida() + vidaExtra);
    }

    @Override
    public void fraseIconica() {
        System.out.println("Soy una carta comun y mi costo de elixir es: " + getCostoElixir());
    }
}
