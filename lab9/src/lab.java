import java.util.Arrays;
import java.util.Random;

public class lab {

    public static void main(String[] args) {
        int tamano = 10;
        int minimo = 1;
        int maximo = 100;

        int[] dataset = generarDatasetEnteros(tamano, minimo, maximo);

        System.out.println( Arrays.toString(dataset));
    }

    public static int[] generarDatasetEnteros(int tamano, int minimo, int maximo) {
        Random random = new Random();
        int[] arreglo = new int[tamano];

        for (int i = 0; i < tamano; i++) {
            arreglo[i] = random.nextInt(maximo - minimo + 1) + minimo;
        }
        return arreglo;
    }

}
