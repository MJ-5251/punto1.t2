import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Metodos {

    public int ValidarEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Por favor digite un numero entero");
            sc.nextLine();
        }
        return sc.nextInt();
    }

    public int[][] llenarMatriz(int[][] m, Scanner sc) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.println("Ingrese el valor para la posicion [" + i + "][" + j + "]: ");
                m[i][j] = ValidarEntero(sc);
            }
        }
        return m;
    }

    public void sumaFilasPila(int[][] m) {
        Stack<ObjDato> pila = new Stack<>();
        for (int i = 0; i < m.length; i++) {
            int suma = 0;
            for (int j = 0; j < m[i].length; j++) {
                suma = suma + m[i][j];
            }
            ObjDato o = new ObjDato(suma);
            pila.push(o);
        }
        System.out.println("Suma de filas en la pila:");
        for (ObjDato o : pila) {
            System.out.println("Fila: " + o.getNumero());
        }
        System.out.println("-----------------------------");
    }

    public void sumaColumnasCola(int[][] m) {
        Queue<ObjDato> cola = new LinkedList<>();
        for (int j = 0; j < m[0].length; j++) {
            int suma = 0;
            for (int i = 0; i < m.length; i++) {
                suma = suma + m[i][j];
            }
            ObjDato o = new ObjDato(suma);
            cola.offer(o);
        }
        System.out.println("Suma de columnas en la cola:");
        for (ObjDato o : cola) {
            System.out.println("Columna: " + o.getNumero());
        }
        System.out.println("-----------------------------");
    }

    public void factorialPila(int[][] m) {
        int n = m.length;
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }
        Stack<ObjDato> pila = new Stack<>();
        ObjDato o = new ObjDato(factorial);
        pila.push(o);
        System.out.println("Factorial de la dimension (" + n + ") en la pila:");
        for (ObjDato obj : pila) {
            System.out.println("Factorial: " + obj.getNumero());
        }
        System.out.println("-----------------------------");
    }

    public void ordenarCola(int[][] m) {
        Queue<ObjDato> cola = new LinkedList<>();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                ObjDato o = new ObjDato(m[i][j]);
                cola.offer(o);
            }
        }

        int t = cola.size();
        int[] aux = new int[t];
        int g = 0;
        for (ObjDato o : cola) {
            aux[g] = o.getNumero();
            g = g + 1;
        }

        for (int i = 0; i < t; i++) {
            for (int j = i + 1; j < t; j++) {
                if (aux[i] < aux[j]) {
                    int temp = aux[i];
                    aux[i] = aux[j];
                    aux[j] = temp;
                }
            }
        }

        Queue<ObjDato> colaOrdenada = new LinkedList<>();
        for (int i = 0; i < t; i++) {
            colaOrdenada.offer(new ObjDato(aux[i]));
        }

        System.out.println("Numeros ordenados de mayor a menor en la cola:");
        for (ObjDato o : colaOrdenada) {
            System.out.print(o.getNumero() + " ");
        }
        System.out.println();
        System.out.println("-----------------------------");
    }
}