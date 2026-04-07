import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();

        System.out.println("Ingrese la dimension de la matriz cuadrada: ");
        int n = m.ValidarEntero(sc);

        int[][] matriz = new int[n][n];
        matriz = m.llenarMatriz(matriz, sc);

        boolean seguir = true;
        while (seguir) {
            System.out.println("Elija la opcion que desea realizar: ");
            System.out.println("1) Suma de filas en pila");
            System.out.println("2) Suma de columnas en cola");
            System.out.println("3) Factorial de la dimension en pila");
            System.out.println("4) Numeros ordenados de mayor a menor en cola");
            System.out.println("5) Salir");
            int opt = m.ValidarEntero(sc);
            switch (opt) {
                case 1:
                    m.sumaFilasPila(matriz);
                    break;
                case 2:
                    m.sumaColumnasCola(matriz);
                    break;
                case 3:
                    m.factorialPila(matriz);
                    break;
                case 4:
                    m.ordenarCola(matriz);
                    break;
                case 5:
                    System.out.println("Hasta luego.");
                    seguir = false;
                    break;
                default:
                    System.out.println("Por favor ingrese una opcion entre 1 y 5.");
                    break;
            }
        }
    }
}