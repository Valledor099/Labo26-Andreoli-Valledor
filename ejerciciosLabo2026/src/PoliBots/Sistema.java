package PoliBots;

import java.util.HashMap;
import java.util.Map;

public class Sistema {
    private HashMap<Integer, Robot> robots;
    private HashMap<Competitivo, Integer> puntajeRobots;

    public Sistema(HashMap<Integer, Robot> robots, HashMap<Competitivo, Integer> puntajeRobots) {
        this.robots = robots; /*this.robots = new Hashmap<>()*/
        this.puntajeRobots = puntajeRobots;
    }

    public HashMap<Integer, Robot> getRobots() {
        return robots;
    }

    public void setRobots(HashMap<Integer, Robot> robots) {
        this.robots = robots;
    }

    public HashMap<Competitivo, Integer> getPuntajeRobots() {
        return puntajeRobots;
    }

    public void setPuntajeRobots(HashMap<Competitivo, Integer> puntajeRobots) {
        this.puntajeRobots = puntajeRobots;
    }

    public void registrarRobot(Robot robot, int numeroSerie) {
        if (robots.containsKey(numeroSerie)) {
            throw new RobotRegistradoException("Ya existe un robot registrado con ese número de serie");
        }
        else  {
            robots.put(numeroSerie, robot);
            if(robot instanceof Competitivo){
                Competitivo competitivo = (Competitivo) robot;
                puntajeRobots.put(competitivo, 0);
            }
        }
    }

    public String registarResultado(int numeroSerie, int anchoPista, int cantidadObjetivosCumplidos, int tiempo){
        String resultado ="";

        if (robots.containsKey(numeroSerie)){
            if(robots.get(numeroSerie) instanceof Competitivo){
                Competitivo competitivo = (Competitivo) robots.get(numeroSerie);
                if(competitivo.compatibilidad(anchoPista) == true){
                    competitivo.calcularPuntaje(cantidadObjetivosCumplidos, tiempo);

                }
            }
        }
        return resultado;
    }

    public HashMap<Integer, Robot> clasificadosFinal(int puntajeMinimo){
        HashMap<Integer, Robot> clasificadosFinal = new HashMap<>();
        for (Map.Entry<Competitivo, Integer> entrada : puntajeRobots.entrySet()) {
            Competitivo robot = entrada.getKey();
            Integer puntaje = entrada.getValue();
            if(puntaje >= puntajeMinimo){
                Robot r= (Robot) robot;
                clasificadosFinal.put(puntaje,r);
            }}
        return clasificadosFinal;
        }

        public void darBajaRobot (int numeroSerie){
        if(robots.containsKey(numeroSerie)){
            robots.remove(numeroSerie);
        }
        else {
            throw new NoExisteException("No existe robot con ese numero de serie");
        }
        }
    static void main() {
    Sumo s1 = new Sumo(4,110,100,25,100,5,50,Chasis.PESADO);
    Sumo s2 = new Sumo(100,100,200,50,99,15,75,Chasis.REFORZADO);
    Velocista v1 = new Velocista(20,10,100,10,100,20,8,300);
    Velocista v2 = new Velocista(10,5,120,7,110,10,3,200);
    Prototipo p1 = new Prototipo(55,200,250,100,250,75,1,10);
    s1.protocoloArranque();
    v1.protocoloArranque();
    p1.protocoloArranque();
    s1.compatibilidad(101);
    s1.compatibilidad(80);
    s2.compatibilidad(101);
    s2.compatibilidad(60);
    s1.calcularPuntaje(5,50);
    s2.calcularPuntaje(2,30);
    s1.categoria();
    s2.categoria();
    v1.compatibilidad(70);
    v1.compatibilidad(100);
    v2.compatibilidad(40);
    v2.compatibilidad(20);
    try {
        v1.calcularPuntaje(-1,50);
    } catch (DatosInvalidos e) {
        System.out.println(e.getMessage());
    }
        try {
            v1.calcularPuntaje(10,0);
        } catch (DatosInvalidos e) {
            System.out.println(e.getMessage());
        }
        v1.calcularPuntaje(1,80);
        v1.calcularPuntaje(10,30);
        v1.categoria();
        v2.categoria();
    }

    }










