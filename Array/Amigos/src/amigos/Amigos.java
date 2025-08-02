/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package amigos;

/**
 *
 * @author nelson
 */
public class Amigos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Amigo {
    private String nombre;
    private String apellido;
    private String apodo;
    private int edad;
    private String estadoSentimental;

    public Amigo(String nombre, String apellido, String apodo, int edad, String estadoSentimental) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.apodo = apodo;
        this.edad = edad;
        this.estadoSentimental = estadoSentimental;
    }

    public String getEstadoSentimental() {
        return estadoSentimental;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre +
               ", Apellido: " + apellido +
               ", Apodo: " + apodo +
               ", Edad: " + edad +
               ", Estado Sentimental: " + estadoSentimental;
    }
}

public class RegistroAmigos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Amigo> listaAmigos = new ArrayList<>();

        System.out.println("=== REGISTRO DE AMIGOS ===");

        while (true) {
            System.out.print("¿Desea registrar un nuevo amigo? (si/no): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();

            if (!respuesta.equals("si")) {
                break;
            }

            System.out.print("Ingrese el nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingrese el apellido: ");
            String apellido = scanner.nextLine();

            System.out.print("Ingrese el apodo: ");
            String apodo = scanner.nextLine();

            System.out.print("Ingrese la edad: ");
            int edad = Integer.parseInt(scanner.nextLine());

            System.out.print("Ingrese el estado sentimental (soltero, casado, amante, etc.): ");
            String estadoSentimental = scanner.nextLine();

            Amigo amigo = new Amigo(nombre, apellido, apodo, edad, estadoSentimental);
            listaAmigos.add(amigo);
        }

        System.out.println("\n=== LISTA DE TODOS LOS AMIGOS ===");
        for (Amigo amigo : listaAmigos) {
            System.out.println(amigo);
        }

        System.out.println("\n=== LISTA DE AMIGOS SOLTEROS ===");
        for (Amigo amigo : listaAmigos) {
            if (amigo.getEstadoSentimental().equalsIgnoreCase("soltero")) {
                System.out.println(amigo);
            }
        }

        scanner.close();
    }
}

}
    

