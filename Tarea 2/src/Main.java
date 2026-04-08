public class Main {
    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Juan", "Sistemas", 20, 40);
        Curso c1 = new Curso("Programación", "PRG1", 5, 30);
        Profesor p1 = new Profesor("Carlos", "Programación", 40, 1000);

        e1.mostrar();
        c1.mostrar();
        p1.mostrar();

        System.out.println("Créditos restantes: " + e1.creditosRestantes());
    }
}