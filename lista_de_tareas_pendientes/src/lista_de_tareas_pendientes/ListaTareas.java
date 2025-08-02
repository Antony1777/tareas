package lista_de_tareas_pendientes;


import java.util.ArrayList;
import java.util.Scanner;


class Tarea {
    private String titulo;
    private String descripcion;

    public Tarea(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return "Título: " + titulo + "\nDescripción: " + descripcion;
    }
}

public class ListaTareas {
    private static ArrayList<Tarea> lista = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\nLista de Tareas Pendientes:");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Eliminar tarea");
            System.out.println("4. Buscar tarea");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> agregarTarea();
                case 2 -> listarTareas();
                case 3 -> eliminarTarea();
                case 4 -> buscarTarea();
                case 5 -> System.out.println("Saliendo del programa.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }

    private static void agregarTarea() {
        System.out.print("Ingresar título de la tarea: ");
        String titulo = sc.nextLine();
        System.out.print("Ingresar descripción de la tarea: ");
        String descripcion = sc.nextLine();
        lista.add(new Tarea(titulo, descripcion));
        System.out.println("Tarea agregada con éxito.");
    }

    private static void listarTareas() {
        if (lista.isEmpty()) {
            System.out.println("No hay tareas registradas.");
        } else {
            System.out.println("\nLista de Tareas:");
            for (int i = 0; i < lista.size(); i++) {
                System.out.println((i + 1) + ". " + lista.get(i).getTitulo());
                System.out.println("   " + lista.get(i).getDescripcion());
            }
        }
    }

    private static void eliminarTarea() {
        listarTareas();
        if (!lista.isEmpty()) {
            System.out.print("Ingresar el número de la tarea a eliminar: ");
            int indice = sc.nextInt() - 1;
            sc.nextLine();
            if (indice >= 0 && indice < lista.size()) {
                lista.remove(indice);
                System.out.println("Tarea eliminada correctamente.");
            } else {
                System.out.println("Índice inválido.");
            }
        }
    }

    private static void buscarTarea() {
        System.out.print("Ingresar palabra clave para buscar: ");
        String palabra = sc.nextLine().toLowerCase();
        boolean encontrada = false;

        for (Tarea t : lista) {
            if (t.getTitulo().toLowerCase().contains(palabra) ||
                t.getDescripcion().toLowerCase().contains(palabra)) {
                System.out.println("\n" + t);
                encontrada = true;
            }
        }
        if (!encontrada) {
            System.out.println("No se encontraron tareas con esa palabra clave.");
        }
    }
}
