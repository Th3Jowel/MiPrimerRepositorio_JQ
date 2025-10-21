public class Futbolista extends Atleta {

    // Atributo propio 
    private String posicion;

    // Constructor por defecto
    public Futbolista() {
        super(); 
    }

    // Constructor parametrizado
    public Futbolista(String nombre, int dorsal, String equipo, String posicion) {
        super(nombre, dorsal, equipo);
        this.posicion = posicion;
    }

    // Getter y Setter para el atributo propio
    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    // Método propio de Futbolista
    public void patearAlArco() {
        System.out.println("¡" + getNombre() + " patea al arco!");
    }
}