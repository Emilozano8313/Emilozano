public class CalificacionesSort {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Ingresa la cantidad de alumnos: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); 
        CalificacionesSort calificacionesSort = new CalificacionesSort(cantidad);
        calificacionesSort.capturarDatos();
        calificacionesSort.ordenarCalificaciones();
        calificacionesSort.mostrarResultados();
    }
    private String[] nombres;
    private double[] calificaciones;
    private int cantidad;
    public CalificacionesSort(int cantidad) {
        this.cantidad = cantidad;
        nombres = new String[cantidad];
        calificaciones = new double[cantidad];
    }
    public void capturarDatos() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingresa el nombre del alumno " + (i + 1) + ": ");
            nombres[i] = scanner.nextLine();
            System.out.print("Ingresa la calificación de " + nombres[i] + ": ");
            calificaciones[i] = scanner.nextDouble();
            scanner.nextLine(); 
        }
    }
    public void ordenarCalificaciones() {
        for (int i = 0; i < cantidad - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < cantidad; j++) {
                if (calificaciones[j] < calificaciones[indiceMinimo]) {
                    indiceMinimo = j;
                }
            }
          
            double tempCalificacion = calificaciones[i];
            calificaciones[i] = calificaciones[indiceMinimo];
            calificaciones[indiceMinimo] = tempCalificacion;
            
            String tempNombre = nombres[i];
            nombres[i] = nombres[indiceMinimo];
            nombres[indiceMinimo] = tempNombre;
        }
    }
    public void mostrarResultados() {
        System.out.println("Calificaciones ordenadas de menor a mayor:");
        for (int i = 0; i < cantidad; i++) {
            System.out.println(calificaciones[i] + " - " + nombres[i]);
        }
    }
}
