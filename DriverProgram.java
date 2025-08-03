import java.util.*;

public class DriverProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Entrenador jugador1 = new Entrenador("Red");
        Entrenador jugador2 = new Entrenador("Giovanni");

        //Pokémon disponibles
        List<Pokemon> disponibles = List.of(
    new Pokemon("Charmander", TipoEnum.FUEGO, 50, 30, new HabilidadEspecial("Llamarada", EfectoEnum.ATAQUE_MAS, 15, 30)),
    new Pokemon("Mudkip", TipoEnum.AGUA, 55, 35, new HabilidadEspecial("Agua Lodosa", EfectoEnum.ATAQUE_MAS, 20, 35)),  // stats modificados
    new Pokemon("Bulbasaur", TipoEnum.PLANTA, 40, 35, new HabilidadEspecial("Escudo Natural", EfectoEnum.DEFENSA_MAS, 20, 40)),
    new Pokemon("Pikachu", TipoEnum.ELECTRICO, 55, 25, new HabilidadEspecial("Trueno", EfectoEnum.ATAQUE_MENOS_RIVAL, 10, 25)),
    new Pokemon("Squirtle", TipoEnum.AGUA, 42, 38, new HabilidadEspecial("Burbuja", EfectoEnum.DEFENSA_MAS, 10, 50)),
    new Pokemon("Treecko", TipoEnum.PLANTA, 38, 30, new HabilidadEspecial("LLuevehojas", EfectoEnum.ATAQUE_MENOS_RIVAL, 15, 35)),
    new Pokemon("Scorbunny", TipoEnum.FUEGO, 48, 28, new HabilidadEspecial("Balón ígneo", EfectoEnum.ATAQUE_MAS, 18, 45)),
    new Pokemon("Electrike", TipoEnum.ELECTRICO, 50, 32, new HabilidadEspecial("Chispa", EfectoEnum.DEFENSA_MAS, 15, 40))  // nuevo Pokémon eléctrico
);


        // Selección de Pokémon
        System.out.println("=== SELECCIÓN DE POKEMON ===");
        for (int i = 0; i < 4; i++) {
            System.out.println("\nJugador 1 - Red, escoge tu Pokémon #" + (i + 1));
            mostrarDisponibles(disponibles, jugador1);
            int eleccion1 = scanner.nextInt();
            jugador1.agregarPokemon(disponibles.get(eleccion1));

            System.out.println("\nJugador 2 - Giovanni, escoge tu Pokémon #" + (i + 1));
            mostrarDisponibles(disponibles, jugador2);
            int eleccion2 = scanner.nextInt();
            jugador2.agregarPokemon(disponibles.get(eleccion2));
        }

        //combate
        Combate combate = new Combate(jugador1, jugador2);

        System.out.println("\n=== INICIO DEL COMBATE ===");
        for (int ronda = 0; ronda < 4; ronda++) {
            System.out.println("\n--- RONDA " + (ronda + 1) + " ---");

            Pokemon p1 = elegirPokemon(scanner, jugador1);
            AccionEnum accion1 = elegirAccion(scanner, jugador1);

            Pokemon p2 = elegirPokemon(scanner, jugador2);
            AccionEnum accion2 = elegirAccion(scanner, jugador2);

            Ronda r = new Ronda(p1, accion1, p2, accion2);
            Entrenador ganadorRonda = r.ejecutar(jugador1, jugador2);
            combate.agregarRonda(r);

            System.out.println("Ataque " + jugador1.getNombre() + ": " + r.getResultadoA());
            System.out.println("Ataque " + jugador2.getNombre() + ": " + r.getResultadoB());

            if (ganadorRonda == null) {
                System.out.println("Empate en esta ronda.");
            } else {
                System.out.println("Ganador de la ronda: " + ganadorRonda.getNombre());
            }
        }

        // Muestra resultado final
        System.out.println("\n=== RESULTADO FINAL ===");
        System.out.println(jugador1.getNombre() + ": " + jugador1.getVictorias() + " rondas ganadas");
        System.out.println(jugador2.getNombre() + ": " + jugador2.getVictorias() + " rondas ganadas");

        Entrenador ganadorFinal = combate.getGanadorCombate();
        if (ganadorFinal != null)
            System.out.println("Ganador del combate: " + ganadorFinal.getNombre());
        else
            System.out.println("El combate terminó en empate.");

        scanner.close();
    }

    private static void mostrarDisponibles(List<Pokemon> disponibles, Entrenador jugador) {
        for (int i = 0; i < disponibles.size(); i++) {
            Pokemon p = disponibles.get(i);
            if (!jugador.getPokemons().contains(p)) {
                System.out.println(i + ". " + p.getNombre() + " (" + p.getTipo() + ") - Ataque: " + p.calcularAtaqueTotal(p) + ", Habilidad: " + p.getHabilidad().getNombre());
            }
        }
    }

    private static Pokemon elegirPokemon(Scanner scanner, Entrenador jugador) {
        System.out.println(jugador.getNombre() + ", elige tu Pokémon para esta ronda:");
        List<Pokemon> lista = jugador.getPokemons();
        for (int i = 0; i < lista.size(); i++) {
            if (!jugador.yaUsado(i)) {
                System.out.println(i + ". " + lista.get(i).getNombre());
            }
        }

        int eleccion;
        while (true) {
            eleccion = scanner.nextInt();
            if (eleccion >= 0 && eleccion < lista.size() && !jugador.yaUsado(eleccion)) break;
            System.out.println("Elección inválida. Intenta de nuevo.");
        }

        return jugador.elegirPokemon(eleccion);
    }

    private static AccionEnum elegirAccion(Scanner scanner, Entrenador jugador) {
        System.out.println(jugador.getNombre() + ", elige acción: 0 = ATAQUE, 1 = HABILIDAD");
        int opcion;
        while (true) {
            opcion = scanner.nextInt();
            if (opcion == 0 || opcion == 1) break;
            System.out.println("Opción inválida.");
        }
        return opcion == 0 ? AccionEnum.ATAQUE : AccionEnum.HABILIDAD;
    }
}
