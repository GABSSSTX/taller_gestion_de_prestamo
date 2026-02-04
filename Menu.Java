import java.util.Scanner;

public class Menu {
      Scanner leer = new Scanner(System.in);
      int opcion;
    do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Registrar nuevo préstamo");
            System.out.println("2. Mostrar todos los préstamos");
            System.out.println("3. Buscar préstamo por ID");
            System.out.println("4. Actualizar un préstamo");
            System.out.println("5. Eliminar un préstamo ");
            System.out.println("6. Calcular el total de multas acumuladas")
            System.out.println("7. Salir del programa ");
            


            opcion = leer.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Hola, bienvenido al programa!");
                    break;

                case 2:
                    System.out.print("Ingrese el primer número: ");
                    int a = sc.nextInt();
                    System.out.print("Ingrese el segundo número: ");
                    int b = sc.nextInt();
                    System.out.println("La suma es: " + (a + b));
                    break;

                case 3:
                    System.out.println("Este es un menú iterativo en Java.");
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }

        } while (opcion != 4);

        sc.close();
    }


}