import model.Hotel;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 3) {
            System.out.println("\n--- Menú de Gestión de Hotel ---");
            System.out.println("1. Listar habitaciones disponibles");
            System.out.println("2. Crear una reserva");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                switch (opcion) {
                    case 1:
                        hotel.listarHabitacionesDisponibles();
                        break;
                    case 2:
                        System.out.print("Ingrese su nombre: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Ingrese su email: ");
                        String email = scanner.nextLine();
                        hotel.listarHabitacionesDisponibles();
                        System.out.print("Ingrese el número de la habitación a reservar: ");
                        int numeroHabitacion = scanner.nextInt();
                        System.out.print("Ingrese la cantidad de días de estadía: ");
                        int diasEstadia = scanner.nextInt();
                        hotel.crearReserva(nombre, email, numeroHabitacion, diasEstadia);
                        break;
                    case 3:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine(); // Limpiar el buffer del scanner
                opcion = 0; // Reiniciar la opción para el siguiente bucle
            }
        }
        scanner.close();
    }
}