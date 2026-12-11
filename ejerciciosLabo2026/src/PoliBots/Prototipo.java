package PoliBots;

public class Prototipo extends Robot {
    private int version;
    private int cantServos;

    public Prototipo(int peso, int potenciaMotor, int capacidadBateria, int voltaje, int cargaDisponible, int consumoEnergetico, int version, int cantServos) {
        super(peso, potenciaMotor, capacidadBateria, voltaje, cargaDisponible, consumoEnergetico);
        this.version = version;
        this.cantServos = cantServos;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getCantServos() {
        return cantServos;
    }

    public void setCantServos(int cantServos) {
        this.cantServos = cantServos;
    }


    @Override
    public void protocoloArranque() {
        System.out.println("Verificando puerto serie e iniciando autodiagnóstico de software");
    }
}
