public class Basquetbolista extends Atleta {

    // Atributo propio (Dato Primitivo)
    private double altura; // en metros

    // Constructor por defecto
    public Basquetbolista() {
        super();
    }

    // Constructor parametrizado
    public Basquetbolista(String nombre, int dorsal, String equipo, double altura) {
        super(nombre, dorsal, equipo);
        this.altura = altura;
    }

    // Getter y Setter para el atributo propio
    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    // Método propio de Basquetbolista
    public void hacerDrible() {
        System.out.println(getNombre() + " (" + this.altura + "m) está haciendo un drible.");
    }
}