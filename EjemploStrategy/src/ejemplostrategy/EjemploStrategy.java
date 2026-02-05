/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejemplostrategy;

import java.util.Scanner;

/**
 *
 * @author Hp
 */
public class EjemploStrategy {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Carrito carrito = new Carrito();

        System.out.println("--- MÉTODO DE PAGO ---");
        System.out.println("1. Efectivo");
        System.out.println("2. Tarjeta");
        System.out.print("Elija opción: ");

        int opcion = sc.nextInt();

        System.out.print("Ingrese monto: ");
        double monto = sc.nextDouble();
        switch (opcion) {

            case 1:
                carrito.setMetodoPago(new PagoEfectivo());
                break;

            case 2:
                carrito.setMetodoPago(new PagoTarjeta());
                break;

            default:
                System.out.println("Opción inválida");
                return;
        }

        carrito.procesarPago(monto);

        sc.close();
    }
    
}
