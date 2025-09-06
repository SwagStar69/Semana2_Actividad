import java.util.ArrayList;

public class Semana2_actividad {
    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);
        numeros.add(6);

        int suma = 0;
        for (int numero : numeros) {
            suma += numero;
        }
        System.out.println("La suma es: " + suma);

        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Felipe");
        nombres.add("Swag");
        nombres.add("Juan");
        nombres.add("Alejandro");

        System.out.println("Nombres usando for:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println(nombres.get(i));
        }

        System.out.println("Nombres usando foreach:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }

        System.out.println("Nombres usando while:");
        int j = 0;
        while (j < nombres.size()) {
            System.out.println(nombres.get(j));
            j++;
        }
    }
}

