import model.Inventario;
import model.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Inventario inventario = new Inventario();
        while(true){
            System.out.println("----Sistema de Inventario------");
            System.out.println("1) Agregar producto");
            System.out.println("2) Listar productos");
            System.out.println("Ingrese el numero de la opcion: ");
            int opcion = input.nextInt();

            switch(opcion){
                case 1:
                        while(true){
                            System.out.println("----Seleccione el tipo de producto: ");
                            System.out.println("1) Comida");
                            System.out.println("2) Ropa");
                            System.out.println("3) Electronico");
                            int op =  input.nextInt();
                            switch(opcion){
                                case 1:
                                    System.out.println("Ingrese el nombre: ");
                                    String nombre1 = input.nextLine();
                                    input.nextLine();

                                    System.out.println("Ingrese el precio: ");
                                    Double precio1 = input.nextDouble();

                                    Comida comida = new Comida();
                                    inventario.add(comida);

                                case 2:
                                    System.out.println("Ingrese el nombre: ");
                                    String nombre1 = input.nextLine();
                                    input.nextLine();

                                    System.out.println("Ingrese el precio: ");
                                    Double precio1 = input.nextDouble();

                                    Ropa ropa = new Ropa();
                                    inventario.add(ropa);


                            }


                        }

                    System.out.println("Ingrese el nombre: ");
                    String nombre1 = input.nextLine();
                    input.nextLine();

                    System.out.println("Ingrese el precio: ");
                    Double precio1 = input.nextDouble();

                    Ropa ropa = new Ropa();
                    inventario.add(ropa);

            }

        }



    }
}
