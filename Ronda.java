public class Ronda {
    private Pokemon pokeA, pokeB;
    private AccionEnum accionA, accionB;
    private int resultadoA, resultadoB;

    public Ronda(Pokemon pokeA, AccionEnum accionA, Pokemon pokeB, AccionEnum accionB) {
        this.pokeA = pokeA;
        this.pokeB = pokeB;
        this.accionA = accionA;
        this.accionB = accionB;
    }

    public Entrenador ejecutar(Entrenador entrenadorA, Entrenador entrenadorB) {
        if (accionA == AccionEnum.HABILIDAD) pokeA.aplicarHabilidad(pokeB);
        if (accionB == AccionEnum.HABILIDAD) pokeB.aplicarHabilidad(pokeA);

        resultadoA = pokeA.calcularAtaqueTotal(pokeB);
        resultadoB = pokeB.calcularAtaqueTotal(pokeA);

        pokeA.reducirTurno();
        pokeB.reducirTurno();

        if (resultadoA > resultadoB) {
            entrenadorA.ganarRonda();
            return entrenadorA;
        } else if (resultadoB > resultadoA) {
            entrenadorB.ganarRonda();
            return entrenadorB;
        }
        return null;
    }

    public int getResultadoA() { return resultadoA; }
    public int getResultadoB() { return resultadoB; }
}
