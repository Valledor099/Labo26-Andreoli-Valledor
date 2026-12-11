package PoliBots;

public abstract class  Robot {
    private int peso;
    private int potenciaMotor;
    private int capacidadBateria;
    private int voltaje;
    private int cargaDisponible;
    private int consumoEnergetico;

    public Robot(int peso, int potenciaMotor, int capacidadBateria, int voltaje, int cargaDisponible, int consumoEnergetico) {
        this.peso = peso;
        this.potenciaMotor = potenciaMotor;
        this.capacidadBateria = capacidadBateria;
        this.voltaje = voltaje;
        this.cargaDisponible = cargaDisponible;
        this.consumoEnergetico = consumoEnergetico;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public int getPotenciaMotor() {
        return potenciaMotor;
    }

    public void setPotenciaMotor(int potenciaMotor) {
        this.potenciaMotor = potenciaMotor;
    }

    public int getCapacidadBateria() {
        return capacidadBateria;
    }

    public void setCapacidadBateria(int capacidadBateria) {
        this.capacidadBateria = capacidadBateria;
    }

    public int getVoltaje() {
        return voltaje;
    }

    public void setVoltaje(int voltaje) {
        this.voltaje = voltaje;
    }

    public int getCargaDisponible() {
        return cargaDisponible;
    }

    public void setCargaDisponible(int cargaDisponible) {
        this.cargaDisponible = cargaDisponible;
    }

    public int getConsumoEnergetico() {
        return consumoEnergetico;
    }

    public void setConsumoEnergetico(int consumoEnergetico) {
        this.consumoEnergetico = consumoEnergetico;
    }

    public abstract void protocoloArranque();


}
