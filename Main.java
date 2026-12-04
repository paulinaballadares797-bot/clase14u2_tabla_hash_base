public class Main {
    public static void main(String[] args) {
        TablaHashBasica directorio = new TablaHashBasica(7);

        directorio.insertar("EST-101", "Laura Gomez");
        directorio.insertar("EST-102", "Diego Paredes");
        directorio.insertar("EST-105", "Sofia Vera");

        directorio.mostrarTabla();

        System.out.println("Buscar EST-102: " + directorio.buscar("EST-102"));
        System.out.println("Buscar EST-999: " + directorio.buscar("EST-999"));
        System.out.println("Eliminar EST-101: " + directorio.eliminar("EST-101"));

        // TODO 5: Insertar 3 claves propias (por ejemplo matriculas o codigos de producto),
        directorio.insertar("EST-103", "Geovanny Rodriguez");
        directorio.insertar("EST-104", "Paulina Balladares");
        directorio.insertar("EST-106", "Silvia Sanchez");

        System.out.println("\n--- Tabla actualizada ---");
        directorio.mostrarTabla();

        System.out.println("Buscar EST-104 (existe): " + directorio.buscar("EST-104"));
        System.out.println("Buscar EST-200 (no existe): " + directorio.buscar("EST-200"));

        System.out.println("Eliminar EST-106: " + directorio.eliminar("EST-106"));
        System.out.println("Buscar EST-106 tras eliminar: " + directorio.buscar("EST-106"));
    }
}
