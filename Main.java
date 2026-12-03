public class Main {
    public static void main(String[] args) {
        Escuadron escuadron = new Escuadron("Grupo Tactico 3F", "Comisaria 1a Tres de Febrero");

        Policia p1 = new Policia("Carlos", "Gomez", 1001);
        Policia p2 = new Policia("Laura", "Martinez", 1002);
        Policia p3 = new Policia("Diego", "Perez", 1003);
        Policia p4 = new Policia("Sofia", "Rojas", 1004);

        escuadron.agregarPolicia(p1);
        escuadron.agregarPolicia(p2);
        escuadron.agregarPolicia(p3);
        escuadron.agregarPolicia(p4);

        ArmaCorta corta1 = new ArmaCorta("Bersa", 9.0, 17, 50, EstadoArma.EN_USO, false);
        ArmaCorta corta2 = new ArmaCorta("Glock", 7.65, 15, 250, EstadoArma.EN_MANTENIMIENTO, true);

        ArmaLarga larga1 = new ArmaLarga("FMK", 9.0, 25, 150, EstadoArma.EN_USO, true, "Patrullaje urbano", 3);
        ArmaLarga larga2 = new ArmaLarga("Remington", 12.0, 8, 120, EstadoArma.NUEVA, true, "Control perimetral", 5);

        p1.asignarArma(corta1);
        p2.asignarArma(corta2);
        p3.asignarArma(larga1);

        escuadron.agregarArma(corta1);
        escuadron.agregarArma(corta2);
        escuadron.agregarArma(larga1);
        escuadron.agregarArma(larga2);

        System.out.println("Cantidad de integrantes: " + escuadron.cantidadIntegrantes());
        System.out.println("--- Listado de armas ---");
        escuadron.listarArmas();
        System.out.println("Cantidad de armas en condiciones: " + escuadron.cantidadArmasEnCondiciones());

        System.out.println("Corta 1 puede disparar a mas de 200 m: " + corta1.puedeDispararAMasDe200m());
        System.out.println("Corta 2 puede disparar a mas de 200 m: " + corta2.puedeDispararAMasDe200m());

        int comparacion = larga1.compareTo(larga2);
        System.out.println("Resultado de comparar larga1 con larga2: " + comparacion);

        try {
            ArmaLarga armaInvalida = new ArmaLarga("MarcaX", 9.0, 20, 200, EstadoArma.EN_USO, true, "Prueba", 7);
            System.out.println(armaInvalida);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
    }
}
