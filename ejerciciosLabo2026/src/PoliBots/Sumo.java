package PoliBots;

public class Sumo extends Robot implements Competitivo{
    private int fuerzaEmpuje;
    private Chasis chasis;

    public Sumo(int peso, int potenciaMotor, int capacidadBateria, int voltaje, int cargaDisponible, int consumoEnergetico, int fuerzaEmpuje, Chasis chasis) {
        super(peso, potenciaMotor, capacidadBateria, voltaje, cargaDisponible, consumoEnergetico);
        this.fuerzaEmpuje = fuerzaEmpuje;
        this.chasis = chasis;
    }

    public int getFuerzaEmpuje() {
        return fuerzaEmpuje;
    }

    public void setFuerzaEmpuje(int fuerzaEmpuje) {
        this.fuerzaEmpuje = fuerzaEmpuje;
    }

    public Chasis getChasis() {
        return chasis;
    }

    public void setChasis(Chasis chasis) {
        this.chasis = chasis;
    }

    @Override
    public void protocoloArranque() {
        System.out.println("Encendiendo motores de alto torque y asegurando la pala frontal");
    }

    @Override
    public boolean compatibilidad(int ancho) {
        if (getChasis().equals("pesado") && ancho >= 100) {
            return true;
        }
        else if (getChasis().equals("pesado") && ancho < 100) {
            return false;
        }
        else if (!getChasis().equals("pesado") && ancho >= 70) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public int calcularPuntaje(int objetivosCumplidos, int tiempo) {
        return (objetivosCumplidos * 100) + (getFuerzaEmpuje()*2);
    }

    @Override
    public String categoria() {
        if (getPeso() >= 5) {
            return "Pesado";
        }
        else {
            return "Livianos";
        }
    }



}
