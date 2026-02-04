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
                    

                case 2:
                    
                case 3:
                   

                case 4:
                    

                default:
                    
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }

        } while (opcion != 7);

        sc.close();
    }


}