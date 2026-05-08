
package lab3p1_julioruiz;
import java.util.Scanner;

public class Lab3P1_JulioRuiz {

    public static void main(String[] args) {
    
    int opcion = 0;
    while (opcion != 4){
        Scanner entrada = new Scanner(System.in);
        System.out.println("MENU");
        System.out.println("1.- La puerta misteriosa");
        System.out.println("2.- Sumatoria");
        System.out.println("3.- Arca y Flecha");
        System.out.println("4.- Salir");
        opcion = entrada.nextInt();
        switch (opcion){
            case 1:{
                System.out.println("Ingrese la cantidad de terminos (N > 0) :");
                int cantidad = entrada.nextInt();
                if (cantidad < 0) {
                    System.out.println("Ingrese un numero mayor que 0: ");
                    cantidad = entrada.nextInt();
                }else {
                System.out.println("Resultado de la sucesion: ");   
                int n1 = 3;
                int n2 = 0;
                int n3 = 2;
                int suma;
                for (int i = 0; i < cantidad; i=i+1) {
                    if (i == 1) {
                        System.out.println(n1);
                    } else if (i == 2) {
                        System.out.println(n2);
                    } else if (i == 3) {
                        System.out.println(n3);
                    } else {
                        suma = n1 + n2;
                        System.out.println(suma);
                        n1 = n2;
                        n2 = n3;
                        n3 = suma;
                    }
                } 
                }
            }
            break;
            case 2:{
                System.out.println("Ingrese el limite:(n)");
                int limite = entrada.nextInt();
                double acum = 0;
                double factorial;
                if (limite > 0){
                    for(int i=1; i<=limite; i=i+1){
                        factorial = 1;
                        for(int n=1; n<= 2*i+1; n=n+1){
                            factorial = factorial*n;
                        }
                        double n1 =(i*i + 3*i + 1);
                        double n2 = (i+2); 
                        double resultado = (n1*n2)/factorial;
                        acum = acum + resultado;
                        System.out.printf("n=%d, suma = %f%n",i,acum);
                    }   

                }
            }break;
            case 3:{
                System.out.println("Ingrese el tamaño del arco:");
                int cuadro = entrada.nextInt();
                if (cuadro >= 7){
                    for(int i=0; i<cuadro; i=i+1){
                        for(int j=0; j<cuadro; j=j+1){
                            if(j==0 || i==(cuadro-1) || i==j || i+j == (8-1)){
                                System.out.print("*");
                            }
                            else{
                                System.out.print(" ");
                            }System.out.print(" ");
                        }System.out.println(" ");
                        
                        
                    }   
                }
            }
        }
    }    
    }    
}



