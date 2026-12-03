public class Policia {
    private String nombre;
    private String apellido;
    private int legajo;
    private Escuadron escuadron;
    private Arma arma;

    public Policia(String nombre, String apellido, int legajo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.legajo = legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getLegajo() {
        return legajo;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public Escuadron getEscuadron() {
        return escuadron;
    }

    public void setEscuadron(Escuadron escuadron) {
        this.escuadron = escuadron;
    }

    public Arma getArma() {
        return arma;
    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }

    // Paso 7: se rechaza la asignacion si el arma es nula, si el policia ya tiene un arma asignada
    // o si el arma ya pertenece a otro policia; si es valida, se actualizan ambos lados.
    public void asignarArma(Arma arma) {
        if (arma == null) {
            System.out.println("No se puede asignar un arma nula.");
            return;
        }
        if (this.arma != null) {
            System.out.println("Asignacion rechazada: el policia " + nombre + " " + apellido + " ya tiene un arma asignada.");
            return;
        }
        if (arma.getPolicia() != null && arma.getPolicia() != this) {
            System.out.println("Asignacion rechazada: el arma ya esta asignada a otro policia.");
            return;
        }
        this.arma = arma;
        if (arma.getPolicia() != this) {
            arma.setPolicia(this);
        }
    }

    @Override
    public String toString() {
        return "Policia: " + nombre + " " + apellido + " (Legajo: " + legajo + ")";
    }
}
