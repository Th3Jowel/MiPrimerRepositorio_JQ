import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        

        Scanner scanner = new Scanner(System.in);

        System.out.println("--- REGISTRO DE ATLETAS ---");


        System.out.println("\n--- Creando Futbolista ---");
        System.out.print("Introduce el nombre: ");
        String nombreFut = scanner.nextLine();
        
        System.out.print("Introduce el equipo: ");
        String equipoFut = scanner.nextLine();
        
        System.out.print("Introduce la posición (ej: Delantero): ");
        String posFut = scanner.nextLine();
        
        System.out.print("Introduce el dorsal (número): ");
        int dorsalFut = scanner.nextInt();
        

        scanner.nextLine(); 


        Futbolista miFutbolista = new Futbolista(nombreFut, dorsalFut, equipoFut, posFut);


        System.out.println("\n--- Creando Basquetbolista ---");
        System.out.print("Introduce el nombre: ");
        String nombreBas = scanner.nextLine();
        
        System.out.print("Introduce el equipo: ");
        String equipoBas = scanner.nextLine();

        System.out.print("Introduce el dorsal (número): ");
        int dorsalBas = scanner.nextInt();
        
        System.out.print("Introduce la altura en metros (ej: 2.05): ");
        double alturaBas = scanner.nextDouble();


        Basquetbolista miBasquetbolista = new Basquetbolista(nombreBas, dorsalBas, equipoBas, alturaBas);



        System.out.println("\n--- ATLETAS REGISTRADOS ---");

        System.out.println("\n[Datos del Futbolista]");
        System.out.println("Nombre: " + miFutbolista.getNombre());
        System.out.println("Equipo: " + miFutbolista.getEquipo());
        System.out.println("Dorsal: " + miFutbolista.getDorsal());
        System.out.println("Posición: " + miFutbolista.getPosicion());
        // Llamando a sus métodos
        miFutbolista.concentrarse(); 
        miFutbolista.patearAlArco(); 

        System.out.println("\n[Datos del Basquetbolista]");
        System.out.println("Nombre: " + miBasquetbolista.getNombre());
        System.out.println("Equipo: " + miBasquetbolista.getEquipo());
        System.out.println("Dorsal: " + miBasquetbolista.getDorsal());
        System.out.println("Altura: " + miBasquetbolista.getAltura() + "m");
        // Llamando a sus métodos
        miBasquetbolista.concentrarse(); // Método heredado
        miBasquetbolista.hacerDrible();  // Método propio
        
        scanner.close();
    }
}