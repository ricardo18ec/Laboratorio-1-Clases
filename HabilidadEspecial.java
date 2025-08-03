public class HabilidadEspecial {
    private String nombre;
    private EfectoEnum efecto;
    private int cantidad;
    private double probabilidad;

    public HabilidadEspecial(String nombre, EfectoEnum efecto, int cantidad, double probabilidad) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.cantidad = cantidad;
        this.probabilidad = probabilidad;
    }

    public boolean seActiva() {
        return Math.random() * 100 < probabilidad;
    }

    public EfectoEnum getEfecto() { return efecto; }
    public int getCantidad() { return cantidad; }
    public String getNombre() { return nombre; }
}
