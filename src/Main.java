import Exceptions.adminException;
import Exceptions.clientException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scInt = new Scanner(System.in);
        Scanner scStr = new Scanner(System.in);

        Cliente c1 = new Cliente("1", "Valeria", new BigDecimal(272737));
        Cliente c2 = new Cliente("2", "Santiago", new BigDecimal(78987.9));
        Cliente c3 = new Cliente("3", "Camilo", new BigDecimal(1343456));

        Administrador a1 = new Administrador("4", "Juan");
        Administrador a2 = new Administrador("5", "Natalia");

        List<Cliente> clientes = new ArrayList<Cliente>();
        clientes.add(c1);
        clientes.add(c2);
        clientes.add(c3);

        List<Administrador> administradores = new ArrayList<>();
        administradores.add(a1);
        administradores.add(a2);

        int respuesta;
        do {
            System.out.println(" --- MENU --- ");
            System.out.println("1. Insertar cliente");
            System.out.println("2. Insetar administrador");
            System.out.println("3. Mostrar cliente con monto de compra mayor");
            System.out.println("4. Promedio de compra de los clientes");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");
            respuesta = scInt.nextInt();

            switch (respuesta) {
                case 1:
                    try {
                        System.out.println("Ingresa el id del cliente: ");
                        String id = scStr.nextLine();
                        System.out.println("Ingresa el nombre del cliente: ");
                        String nombre = scStr.nextLine();
                        if (nombre.equals("Brayan") || nombre.equals("Bryan")) {
                            throw new clientException("No se le permite comprar aqui");
                        } else {
                            System.out.println("Ingresa el monto de compra del cliente: ");
                            BigDecimal monto = scStr.nextBigDecimal();
                            Cliente nuevo = new Cliente(id, nombre, monto);
                            clientes.add(nuevo);
                        }
                    } catch (clientException e) {
                        System.out.println(e.getMessage());
                    } finally {
                        break;
                    }

                case 2:
                    try {
                        System.out.println("Ingresa el id del administrador: ");
                        String id2 = scStr.nextLine();
                        System.out.println("Ingresa el nombre del administrador: ");
                        String nombre2 = scStr.nextLine();
                        if (nombre2.equals("Daniela") || nombre2.equals("Valeria") || nombre2.equals("Valentina") || nombre2.equals("Isaac")) {
                            throw new adminException("No se le permite ser administrador");
                        } else {
                            Administrador admin = new Administrador(id2, nombre2);
                            administradores.add(admin);
                        }
                    } catch (adminException e) {
                        System.out.println(e.getMessage());
                    } finally {
                        break;
                    }

                case 3:
                    clienteCompraMayor(clientes);
                    break;

                case 4:
                    promedioCompras(clientes);
                    break;

                case 5:
                    System.out.println("Bye");


            }
        } while (respuesta != 5);
    }

        // Hacer un metodo para encontrar el cliente con el monto de compra más grande
        private static void clienteCompraMayor(List<Cliente> clientes) {
            BigDecimal mayor = BigDecimal.ZERO;
            Cliente clienteMayorCompra = null;
            for (Cliente cliente : clientes) {
                if (cliente.getMontoCompra().compareTo(mayor) == 1) {
                    mayor = cliente.getMontoCompra();
                    clienteMayorCompra = cliente;
                }
            }
            System.out.println("Cliente con el monto de compra mas grande: " + clienteMayorCompra.getNombre());
        }

        private static void promedioCompras(List<Cliente> clientes) {
            BigDecimal contador = BigDecimal.ZERO;
            for (Cliente cliente : clientes) {
                contador = contador.add(cliente.getMontoCompra());
            }
            System.out.println("El promedio de compra de todos los clientes es: " + contador);
        }

}
