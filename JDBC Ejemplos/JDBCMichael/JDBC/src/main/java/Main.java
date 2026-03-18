import java.util.Scanner;

import model.Usuario;
import repository.UsuarioRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioRepository usuarioRepository = new UsuarioRepository();

        while (true) {
            System.out.println("\n--- MENÚ DE USUARIOS ---");
            System.out.println("1. Insertar usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Buscar usuario por nombre");
            System.out.println("4. Eliminar usuario por ID");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            Integer opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese edad: ");
                    Long edad = scanner.nextLong();

                    Usuario usuario = new Usuario(nombre, edad);
                    usuarioRepository.insertarUsuario(usuario);
                    break;

                case 2:
                    System.out.println("Lista de usuarios:");
                    for (Usuario u : usuarioRepository.listarUsuarios()) {
                        System.out.println("Id: " + u.getId() +
                                " | Nombre: " + u.getNombre() +
                                " | Edad: " + u.getEdad());
                    }
                    break;

                case 3:
                    System.out.print("Ingrese nombre del usuario a buscar: ");
                    String nombreBuscar = scanner.nextLine();
                    Usuario encontrado = usuarioRepository.buscarUsuarioPorNombre(nombreBuscar);
                    if (encontrado != null) {
                        System.out.println("Usuario encontrado: Id: " + encontrado.getId() +
                                ", Nombre: " + encontrado.getNombre() +
                                ", Edad: " + encontrado.getEdad());
                    } else {
                        System.out.println("Usuario no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese ID del usuario a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    usuarioRepository.eliminarUsuarioPorId(idEliminar);
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
