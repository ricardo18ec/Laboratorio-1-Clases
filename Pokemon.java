public class Pokemon {
    private String nombre;
    private TipoEnum tipo;
    private int ataqueBase;
    private int defensaBase;
    private HabilidadEspecial habilidad;

    private int efectoAtaqueTemporal = 0;
    private int efectoDefensaTemporal = 0;
    private int efectoNegativoRival = 0;
    private int turnosRestantes = 0;

    public Pokemon(String nombre, TipoEnum tipo, int ataqueBase, int defensaBase, HabilidadEspecial habilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataqueBase = ataqueBase;
        this.defensaBase = defensaBase;
        this.habilidad = habilidad;
    }

    public void aplicarHabilidad(Pokemon rival) {
        if (habilidad.seActiva()) {
            turnosRestantes = 2;
            switch (habilidad.getEfecto()) {
                case ATAQUE_MAS -> efectoAtaqueTemporal = habilidad.getCantidad();
                case DEFENSA_MAS -> efectoDefensaTemporal = habilidad.getCantidad();
                case ATAQUE_MENOS_RIVAL -> rival.efectoNegativoRival = habilidad.getCantidad();
            }
        }
    }

    public void reducirTurno() {
        if (turnosRestantes > 0) {
            turnosRestantes--;
            if (turnosRestantes == 0) {
                efectoAtaqueTemporal = 0;
                efectoDefensaTemporal = 0;
            }
        }
        efectoNegativoRival = 0;
    }

    public int calcularAtaqueTotal(Pokemon rival) {
        int total = ataqueBase + efectoAtaqueTemporal - rival.efectoNegativoRival;
        total += calcularEfectividad(this.tipo, rival.tipo);
        return Math.max(total, 0);
    }

    private int calcularEfectividad(TipoEnum tipoAtacante, TipoEnum tipoDefensor) {
        return switch (tipoAtacante) {
            case FUEGO -> tipoDefensor == TipoEnum.PLANTA ? 20 : tipoDefensor == TipoEnum.AGUA ? -10 : 0;
            case AGUA -> tipoDefensor == TipoEnum.FUEGO ? 20 : tipoDefensor == TipoEnum.PLANTA || tipoDefensor == TipoEnum.ELECTRICO ? -10 : 0;
            case PLANTA -> tipoDefensor == TipoEnum.AGUA ? 20 : tipoDefensor == TipoEnum.FUEGO ? -10 : 0;
            case ELECTRICO -> tipoDefensor == TipoEnum.AGUA ? 20 : 0;
        };
    }

    public String getNombre() { return nombre; }
    public TipoEnum getTipo() { return tipo; }
    public HabilidadEspecial getHabilidad() { return habilidad; }
}


