package PoliRoyale;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import static PoliRoyale.Arena.*;

public class Sistema {
    private HashSet<Carta> cartas;
    private HashMap<Jugador, Carta> historialJugador;
    private HashSet<Jugable> cartasJugables;

    // TODO: mal este constructor
    // Debería inicializar los atributos con los parámetros recibidos, no con nuevos
    // HashSet y HashMap vacíos.
    public Sistema(HashSet<Carta> cartas, HashMap<Jugador, Carta> historialJugador, HashSet<Jugable> cartasJugables) {
        this.cartas = cartas;
        this.historialJugador = historialJugador;
        this.cartasJugables = cartasJugables;
    }

    public HashSet<Carta> getCartas() {
        return cartas;
    }

    public void setCartas(HashSet<Carta> cartas) {
        this.cartas = cartas;
    }

    public HashMap<Jugador, Carta> getHistorialJugador() {
        return historialJugador;
    }

    public void setHistorialJugador(HashMap<Jugador, Carta> historialJugador) {
        this.historialJugador = historialJugador;
    }

    public HashSet<Jugable> getCartasJugables() {
        return cartasJugables;
    }

    public void setCartasJugables(HashSet<Jugable> cartasJugables) {
        this.cartasJugables = cartasJugables;
    }

    public void registrarCartaFav(Jugador jugador, Carta carta) {
        for (Map.Entry<Jugador, Carta> cartaFav : historialJugador.entrySet()) {
            Jugador key = cartaFav.getKey();
            Carta value = cartaFav.getValue();
            if (jugador.equals(getHistorialJugador().containsKey(key))) {
                if (carta == historialJugador.get(value)) {
                    throw new CartaAsignada("Ya tenia esta carta asignada como favorita");
                } else {
                    System.out.println("Carta favorita registrada con exito");
                    cartaFav.setValue(carta);
                }
            }

        } // TODO: jugador.equals(containsKey(key)) compara un Jugador con un boolean, así
          // que nunca es verdadero.
          // Además historialJugador.get(value) busca con una Carta como clave.
          // Si el historial está vacío no registra nada. No funciona nunca,
          // y tampoco agrega al jugador que no tenía favorita.
    }

    public void nuevaCarta(Carta carta) {
        // TODO: Podes ir revisando los atirbutos y te fijas si los valores numericos
        // son 0 o positivos. De ser así está todo bien y sino lanzas una excepción.
        // Otra forma de hacerlo es recibiendo los parámetros por separado y chequeas
        // antes de crear la carta que sean 0 o más.
        // Esto da pie a que hay que crear una nueva excepción.

        /* no se como hacerlo me podes hacer una correcion de como se hace */
    }

    public void subirNivel(Jugable carta) {
        carta.evolucionarCarta(10);
        // TODO: Se hace un método en la interfaz que sea para evolucionar
        // la carta y se llama desde acá.
        // carta.evolucionarCarta(10);
        // Por ejemplo, se le da 10 de vida extra al subir de nivel

        /* no se como hacerlo me podes hacer una correcion de como se hace */
    }

    public int CartasJugables() { // TODO: Falta la leyenda pedida
        return cartasJugables.size();
    }

    public static void main(String[] args) {
        // TODO: Falta probar todo lo de Sistema y al no haber try/catch
        // ya se frena el main a la segunda instrucción
        Jugador j1 = new Jugador("Elposho", 1, "abc", BUFFET, 10);
        Jugador j2 = new Jugador("Agusvalle09", 2, "abc", LABO, 3);
        Jugador j3 = new Jugador("RickyCias", 3, "abc", SUM, 5);
        Comun c1 = new Comun("Barbaros", 15, 60, LABO, 4);
        Especial e1 = new Especial("Mosquetera", 20, 20, SUM, 1, 5);
        Epica ep1 = new Epica("PEKKA", 60, 100, BUFFET, 30);
        System.out.println("Comun");
        c1.descripcionCarta();
        c1.evolucionarCarta(10);
       try {
           c1.invocarCarta(7);
       } catch (ElixirInsuficiente e) {
           System.out.println(e.getMessage());
       }
        c1.recibirDanio(5);
        c1.fraseIconica();
        System.out.println("Especial");
        e1.descripcionCarta();
        e1.evolucionarCarta(10);
       try {
           e1.invocarCarta(7);
       } catch (ElixirInsuficiente e) {
           System.out.println(e.getMessage());
       }
        e1.recibirDanio(5);
        e1.fraseIconica();
        System.out.println("Epica");
        ep1.fraseIconica();
    }
}
