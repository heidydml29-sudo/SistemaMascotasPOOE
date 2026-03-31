import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        
        Scanner sc = new Scanner(System.in);
        ArrayList<Mascota> listaMascotas = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Registrar mascota");
            System.out.println("2. Mostrar mascotas");
            System.out.println("3. Ejecutar sonido");
            System.out.println("4. Buscar por nombre");
            System.out.println("5. Salir");
            System.out.print("Seleccione: ");

            try {
                opcion = sc.nextInt();

                switch (opcion) {

                    case 1:
                        System.out.println("Tipo de mascota:");
                        System.out.println("1. Perro");
                        System.out.println("2. Gato");
                        System.out.println("3. Ave");
                        int tipo = sc.nextInt();

                        System.out.print("Ingrese ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Ingrese nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Ingrese edad: ");
                        int edad = sc.nextInt();

                        if (id <= 0 || edad <= 0 || nombre.isEmpty()) {
                            System.out.println("Datos inválidos. No se registró.");
                            break;
                        }

                        Mascota mascota = null;

                        if (tipo == 1) {
                            mascota = new Perro(id, nombre, edad);
                        } else if (tipo == 2) {
                            mascota = new Gato(id, nombre, edad);
                        } else if (tipo == 3) {
                            mascota = new Ave(id, nombre, edad);
                        }

                        listaMascotas.add(mascota);
                        System.out.println("Mascota registrada correctamente");
                        break;

                    case 2:
                        if (listaMascotas.isEmpty()) {
                            System.out.println("Lista vacía");
                        } else {
                            for (Mascota m : listaMascotas) {
                                m.mostrarInfo();
                                System.out.println("Tipo: " + m.getClass().getSimpleName());
                                System.out.println("Sonido: " + m.hacerSonido());
                                System.out.println("-------------------");
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Ingrese ID: ");
                        int buscarId = sc.nextInt();
                        boolean encontrado = false;

                        for (Mascota m : listaMascotas) {
                            if (m.getId() == buscarId) {
                                System.out.println(m.hacerSonido());
                                encontrado = true;
                            }
                        }

                        if (!encontrado) {
                            System.out.println("Mascota no encontrada");
                        }
                        break;

                    case 4:
                        sc.nextLine();
                        System.out.print("Ingrese nombre: ");
                        String buscarNombre = sc.nextLine();
                        boolean encontradoNombre = false;

                        for (Mascota m : listaMascotas) {
                            if (m.getNombre().equalsIgnoreCase(buscarNombre)) {
                                m.mostrarInfo();
                                System.out.println("Tipo: " + m.getClass().getSimpleName());
                                System.out.println("Sonido: " + m.hacerSonido());
                                encontradoNombre = true;
                            }
                        }

                        if (!encontradoNombre) {
                            System.out.println("Mascota no encontrada");
                        }
                        break;

                    case 5:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opción inválida");
                }

            } catch (Exception e) {
                System.out.println("Error de entrada");
                sc.nextLine();
                opcion = 0;
            }

        } while (opcion != 5);

        sc.close();
    }
}