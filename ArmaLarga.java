public class ArmaLarga extends Arma implements Comparable<ArmaLarga> {
    private boolean tieneSelloRenar;
    private String descripcionUso;
    private int nivel;

    public ArmaLarga(String marca, double calibre, int capacidadMuniciones, int alcanceMetros, EstadoArma estado,
                     boolean tieneSelloRenar, String descripcionUso, int nivel) {
        super(marca, calibre, capacidadMuniciones, alcanceMetros, estado);
        if (nivel < 1 || nivel > 5) {
            throw new IllegalArgumentException("El nivel del arma larga debe estar entre 1 y 5.");
        }
        this.tieneSelloRenar = tieneSelloRenar;
        this.descripcionUso = descripcionUso;
        this.nivel = nivel;
    }

    public boolean isTieneSelloRenar() {
        return tieneSelloRenar;
    }

    public void setTieneSelloRenar(boolean tieneSelloRenar) {
        this.tieneSelloRenar = tieneSelloRenar;
    }

    public String getDescripcionUso() {
        return descripcionUso;
    }

    public void setDescripcionUso(String descripcionUso) {
        this.descripcionUso = descripcionUso;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        if (nivel < 1 || nivel > 5) {
            throw new IllegalArgumentException("El nivel del arma larga debe estar entre 1 y 5.");
        }
        this.nivel = nivel;
    }

    @Override
    public int compareTo(ArmaLarga otra) {
        if (this.nivel > otra.nivel) {
            return 1;
        } else if (this.nivel < otra.nivel) {
            return -1;
        }
        return 0;
    }

    @Override
    public String toString() {
        return "Arma Larga [" + super.toString()
                + ", Sello RENAR: " + tieneSelloRenar
                + ", Uso: " + descripcionUso
                + ", Nivel: " + nivel + "]";
    }
}
