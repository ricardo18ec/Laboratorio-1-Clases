import java.util.*;

public class Combate {
    private Entrenador entrenadorA;
    private Entrenador entrenadorB;
    private List<Ronda> rondas;

    public Combate(Entrenador a, Entrenador b) {
        this.entrenadorA = a;
        this.entrenadorB = b;
        this.rondas = new ArrayList<>();
    }

    public void agregarRonda(Ronda ronda) {
        rondas.add(ronda);
    }

    public List<Ronda> getRondas() {
        return rondas;
    }

    public Entrenador getGanadorCombate() {
        int victoriasA = entrenadorA.getVictorias();
        int victoriasB = entrenadorB.getVictorias();

        if (victoriasA > victoriasB) return entrenadorA;
        else if (victoriasB > victoriasA) return entrenadorB;
        else return null;
    }

    public Entrenador getEntrenadorA() { return entrenadorA; }
    public Entrenador getEntrenadorB() { return entrenadorB; }
}


