import java.util.ArrayList;

public class Escuadron {
    private String nombre;
    private String comisaria;
    private ArrayList<Policia> policias;
    private ArrayList<Arma> armas;

    public Escuadron(String nombre, String comisaria) {
        this.nombre = nombre;
        this.comisaria = comisaria;
        this.policias = new ArrayList<>();
        this.armas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComisaria() {
        return comisaria;
    }

    public void setComisaria(String comisaria) {
        this.comisaria = comisaria;
    }

    public ArrayList<Policia> getPolicias() {
        return policias;
    }

    public ArrayList<Arma> getArmas() {
        return armas;
    }

    // Paso 7: agrega el policia evitando duplicados y actualiza su referencia al escuadron.
    public void agregarPolicia(Policia p) {
        if (p != null && !policias.contains(p)) {
            policias.add(p);
            p.setEscuadron(this);
        }
    }

    // Paso 7: agrega el arma evitando duplicados y, si ya tiene policia asignado, lo vincula al escuadron.
    public void agregarArma(Arma a) {
        if (a != null && !armas.contains(a)) {
            armas.add(a);
            if (a.getPolicia() != null && a.getPolicia().getEscuadron() != this) {
                agregarPolicia(a.getPolicia());
            }
        }
    }

    public int cantidadIntegrantes() {
        return policias.size();
    }

    public void listarArmas() {
        for (int i = 0; i < armas.size(); i++) {
            Arma armaActual = armas.get(i);
            System.out.println(armaActual.toString());
        }
    }

    public int cantidadArmasEnCondiciones() {
        int contador = 0;
        for (int i = 0; i < armas.size(); i++) {
            if (armas.get(i).estaEnCondiciones()) {
                contador++;
            }
        }
        return contador;
    }
}
