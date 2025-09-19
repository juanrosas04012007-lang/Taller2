package model;
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private List<Habitacion> habitaciones;
    private List<Reserva> reservas;
    private static final String HABITACIONES_FILE = "habitaciones.txt";
    private static final String RESERVAS_FILE = "reservas.txt";

    public Hotel() {
        this.habitaciones = new ArrayList<>();
        this.reservas = new ArrayList<>();
        cargarHabitaciones();
    }

    private void cargarHabitaciones() {
        try (BufferedReader br = new BufferedReader(new FileReader(HABITACIONES_FILE))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                int numero = Integer.parseInt(datos[0].trim());
                String tipo = datos[1].trim();
                double precio = Double.parseDouble(datos[2].trim());
                boolean disponible = Boolean.parseBoolean(datos[3].trim());
                habitaciones.add(new Habitacion(numero, tipo, precio, disponible));
            }
            System.out.println("Habitaciones cargadas exitosamente.");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de habitaciones no encontrado. Creando uno por defecto...");
            crearArchivoHabitacionesDefault();
            cargarHabitaciones(); // Intentar cargar de nuevo
        } catch (IOException e) {
            System.out.println("Error al leer el archivo de habitaciones: " + e.getMessage());
        }
    }

    private void crearArchivoHabitacionesDefault() {
        try (PrintWriter pw = new PrintWriter(HABITACIONES_FILE)) {
            pw.println("101,Simple,100.0,true");
            pw.println("102,Doble,200.0,true");
            pw.println("201,Suite,350.0,true");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void listarHabitacionesDisponibles() {
        System.out.println("\n--- Habitaciones Disponibles ---");
        boolean hayDisponibles = false;
        for (Habitacion h : habitaciones) {
            if (h.isDisponible()) {
                System.out.println(h);
                hayDisponibles = true;
            }
        }
        if (!hayDisponibles) {
            System.out.println("Lo sentimos, no hay habitaciones disponibles en este momento.");
        }
    }

    public void crearReserva(String nombreCliente, String emailCliente, int numeroHabitacion, int diasEstadia) {
        Habitacion habitacionSeleccionada = null;
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numeroHabitacion) {
                habitacionSeleccionada = h;
                break;
            }
        }

        if (habitacionSeleccionada == null) {
            System.out.println("Error: Habitación " + numeroHabitacion + " no encontrada.");
            return;
        }

        if (!habitacionSeleccionada.isDisponible()) {
            System.out.println("Lo sentimos, la habitación " + numeroHabitacion + " no está disponible.");
            return;
        }

        Cliente cliente = new Cliente(nombreCliente, emailCliente);
        LocalDateTime fechaEntrada = LocalDateTime.now();
        Reserva nuevaReserva = new Reserva(cliente, habitacionSeleccionada, fechaEntrada, diasEstadia);

        habitacionSeleccionada.setDisponible(false);
        reservas.add(nuevaReserva);

        System.out.println("\nReserva creada exitosamente:");
        System.out.println(nuevaReserva);

        guardarReservas();
    }

    public void guardarReservas() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RESERVAS_FILE, true))) {
            for (Reserva r : reservas) {
                pw.println(r.getCliente().getNombre() + "," +
                           r.getCliente().getEmail() + "," +
                           r.getHabitacion().getNumero() + "," +
                           r.getFechaEntrada() + "," +
                           r.getDiasEstadia());
            }
            reservas.clear();
            System.out.println("Reservas guardadas en " + RESERVAS_FILE);
        } catch (IOException e) {
            System.out.println("Error al guardar las reservas: " + e.getMessage());
        }
    }
}