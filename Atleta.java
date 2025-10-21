public abstract class Atleta {

    // 2. Atributos privados 
    private String nombre;      
    private int dorsal;         
    private String equipo;      

    // 3. Constructor por defecto (vacío)
    public Atleta() {
        // Constructor vacío
    }

    // Constructor parametrizado
    public Atleta(String nombre, int dorsal, String equipo) {
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.equipo = equipo;
    }

    // Getters y Setters para TODOS los atributos
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    // Método propio de la clase padre
    public void concentrarse() {
        System.out.println(this.nombre + " está concentrándose para el partido.");
    }
}