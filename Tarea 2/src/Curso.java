public class Curso {
    public String nombre;
    public String codigo;
    private int creditos;
    private int cupo;

    public Curso(String nombre, String codigo, int creditos, int cupo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
        this.cupo = cupo;
    }

    public void mostrar() {
        System.out.println(nombre + " - " + codigo);
    }
}