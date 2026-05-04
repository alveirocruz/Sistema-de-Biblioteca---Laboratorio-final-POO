
public class Main {
    public static void main(String[] args) {

        Biblioteca sistema = new Biblioteca();

        // ----------- CREAR MATERIALES -----------

        Libro libro1 = new Libro("L1", "Java Básico", 2020, true, "Juan Pérez", "ISBN001");
        Libro libro2 = new Libro("L2", "Estructuras de Datos", 2021, true, "Ana Gómez", "ISBN002");

        Revista revista1 = new Revista("R1", "Tech Today", 2023, true, 10, "Tecnología");
        Revista revista2 = new Revista("R2", "Science World", 2022, true, 5, "Ciencia");

        // ----------- REGISTRAR EN CATÁLOGO -----------

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);
        sistema.registrarMaterial(revista1);
        sistema.registrarMaterial(revista2);

        // ----------- MOSTRAR CATÁLOGO -----------

        System.out.println("\nCATÁLOGO:");
        sistema.mostrarCatalogo();

        // ----------- BUSCAR MATERIAL -----------

        System.out.println("\nBUSCAR MATERIAL:");
        Material buscado = sistema.buscarMaterial("L1");
        if (buscado != null) {
            buscado.mostrarInfo();
        } else {
            System.out.println("Material no encontrado");
        }

        // Buscar inexistente
        Material noExiste = sistema.buscarMaterial("X1");
        if (noExiste == null) {
            System.out.println("Código inexistente no rompe el sistema");
        }

        // ----------- LISTA DE ESPERA -----------

        libro1.setDisponible(false);

        sistema.agregarEspera("L1", "Carlos");
        sistema.agregarEspera("L1", "María");
        sistema.agregarEspera("L1", "Luis");

        System.out.println("\nLISTA DE ESPERA:");
        System.out.println("Siguiente: " + sistema.siguienteEnEspera("L1"));
        System.out.println("Siguiente: " + sistema.siguienteEnEspera("L1"));

        // ----------- MEMBRESÍAS -----------

        System.out.println("\nMEMBRESÍAS:");
        System.out.println("Registrar Ana: " + sistema.registrarMiembro("Ana"));
        System.out.println("Registrar Pedro: " + sistema.registrarMiembro("Pedro"));
        System.out.println("Registrar Ana otra vez: " + sistema.registrarMiembro("Ana"));

        System.out.println("¿Ana es miembro? " + sistema.tieneMembresia("Ana"));
        System.out.println("¿Luis es miembro? " + sistema.tieneMembresia("Luis"));
    }
}
