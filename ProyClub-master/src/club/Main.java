package club;

import java.util.Scanner;
import club.Socio.Tipo;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int op;
        Club c = new Club();

        do{
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio");
            System.out.println("5. Aumentar fondos de la cuenta de un socio");
            System.out.println("6. Salir");
            System.out.print("Ingrese una opcion: ");
            op = Integer.parseInt(sc.next());
            switch (op){
                case 1:{
                    try
                    {
                        System.out.print("Ingrese la cédula: ");
                        String cedula = sc.next();

                        System.out.print("Ingrese el nombre: ");
                        String nombre = sc.next();

                        System.out.print("Ingrese el tipo (VIP o REGULAR): ");
                        Tipo tipo = Tipo.valueOf(sc.next().toUpperCase());

                        c.afiliarSocio(cedula, nombre, tipo);

                        System.out.println("Socio afiliado correctamente.");
                    }
                    catch(Exception e)
                    {
                        System.out.println(e.getMessage());
                    }

                }break;
                case 2:{
                    try
                    {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.next();

                        System.out.print("Ingrese el nombre del autorizado: ");
                        String autorizado = sc.next();

                        c.agregarAutorizadoSocio(cedula, autorizado);

                        System.out.println("Autorizado agregado correctamente.");
                    }
                    catch(Exception e)
                    {
                        System.out.println(e.getMessage());
                    }
                }break;
                case 3:{
                    try
                    {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.next();

                        System.out.print("Ingrese el índice de la factura: ");
                        int indice = Integer.parseInt(sc.next());

                        c.pagarFacturaSocio(cedula, indice);

                        System.out.println("Factura pagada correctamente.");
                    }
                    catch(Exception e)
                    {
                        System.out.println(e.getMessage());
                    }

                }break;
                case 4:{
                    try
                    {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.next();

                        System.out.print("Ingrese el nombre de quien realizó el consumo: ");
                        String nombre = sc.next();

                        System.out.print("Ingrese el concepto: ");
                        String concepto = sc.next();

                        System.out.print("Ingrese el valor: ");
                        double valor = Double.parseDouble(sc.next());

                        c.registrarConsumo(cedula, nombre, concepto, valor);

                        System.out.println("Consumo registrado correctamente.");
                    }
                    catch(Exception e)
                    {
                        System.out.println(e.getMessage());
                    }
                }break;
                case 5:{
                    try
                    {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.next();

                        System.out.print("Ingrese el valor a aumentar: ");
                        double valor = Double.parseDouble(sc.next());

                        c.aumentarFondosSocio(cedula, valor);

                        System.out.println("Fondos aumentados correctamente.");
                    }
                    catch(Exception e)
                    {
                        System.out.println(e.getMessage());
                    }

                }break;
                case 6:{
                    System.out.println("Gracias!");
                }break;
                default:
                    System.out.println("opcion invalida");
            }

        }while(op!=6);


    }
}