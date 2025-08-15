import java.util.*;

public class Cajero {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StringBuilder menu = new StringBuilder();
        StringBuilder mensajeBienvenida = new StringBuilder();
        int opcion = 0;
        int ventas = 0;

        mensajeBienvenida.append("Ingresa la opción deseada:");

        menu.append("1. Consultar ventas registradas\n");
        menu.append("2. Agregar nueva venta\n");
        menu.append("3. Salir\n");

        while (opcion != 3) {
            System.out.println(mensajeBienvenida);
            System.out.println(menu);
            opcion = scan.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("--------");
                    System.out.println("Ventas actuales: " + ventas);
                    System.out.println("--------");
                    break;

                case 2:
                    System.out.println("--------");
                    System.out.print("Ingresa la venta a registrar: ");
                    int ventaIngresada = scan.nextInt();
                    if (ventaIngresada <=0){
                        System.out.println("Ingresa un monto válido");
                        break;
                    }
                    
                    ventas += ventaIngresada;
                    System.out.println("Ventas actuales: " + ventas);
                    System.out.println("--------");
                    break;

                case 3:
                    System.out.println("--------");
                    System.out.println("Ventas que fueron registradas:"+ventas);
                    System.out.println("Hasta luego");
                    System.out.println("--------");
                    break;

                default:
                    System.out.println("Ingresa una opción válida");
            }
        }
        scan.close();
    }
}
