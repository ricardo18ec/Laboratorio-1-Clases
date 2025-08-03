import java.util.*;

public class Entrenador {
    private String nombre;
    private List<Pokemon> pokemons = new ArrayList<>();
    private int rondasGanadas = 0;
    private Set<Integer> usados = new HashSet<>();

    public Entrenador(String nombre) {
        this.nombre = nombre;
    }

    public void agregarPokemon(Pokemon p) {
        if (pokemons.size() < 4) pokemons.add(p);
    }

    public Pokemon elegirPokemon(int indice) {
        usados.add(indice);
        return pokemons.get(indice);
    }

    public boolean yaUsado(int indice) {
        return usados.contains(indice);
    }

    public void ganarRonda() {
        rondasGanadas++;
    }

    public int getVictorias() {
        return rondasGanadas;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Pokemon> getPokemons() {
        return pokemons;
    }
}
