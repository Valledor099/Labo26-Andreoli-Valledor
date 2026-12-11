package PoliBots;

import PoliRoyale.ElixirInsuficiente;

public class Velocista extends Robot implements Competitivo {
    private int sensonres;
    private int velocidadMA;

    public Velocista(int peso, int potenciaMotor, int capacidadBateria, int voltaje, int cargaDisponible, int consumoEnergetico, int sensonres, int velocidadMA) {
        super(peso, potenciaMotor, capacidadBateria, voltaje, cargaDisponible, consumoEnergetico);
        this.sensonres = sensonres;
        this.velocidadMA = velocidadMA;
    }

    public int getSensonres() {
        return sensonres;
    }

    public void setSensonres(int sensonres) {
        this.sensonres = sensonres;
    }

    public int getVelocidadMA() {
        return velocidadMA;
    }

    public void setVelocidadMA(int velocidadMA) {
        this.velocidadMA = velocidadMA;
    }


    @Override
    public void protocoloArranque() {
        System.out.println("Calibrando matriz de sensores opticos y testeando turbina de succion");
    }

    @Override
    public boolean compatibilidad(int ancho) {
        if (ancho <= getSensonres() * 10) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public int calcularPuntaje(int objetivosCumplidos, int tiempo) {
        int puntaje =  (objetivosCumplidos * 150) - (tiempo * 2);
        if (puntaje < 0) {
            puntaje = 0;
        }
        if (objetivosCumplidos < 0 || tiempo <= 0) {
            throw new DatosInvalidos("Los datos de la prueba son inválidos");
        }
        return puntaje;
    }

    @Override
    public String categoria() {
       if (getSensonres() > 6) {
           return "Avanzados";
       }
       else {
           return "Iniciales";
       }
    }

}
