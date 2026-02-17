import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        String[] fruits = {"banana", "apple", "pineapple", "coconut", "pear"};

        // imprimir elemento em X posiçao
        System.out.println(fruits[0]); // banana
        System.out.println(fruits[4]); // pear
        // System.out.println(fruits[5]); - Exception out of bounds
        System.out.println("---");

        //Alterar elemento em X posiçao:
        fruits[0] = "mango"; // altera o elemento na pos 0(1) para mango
        System.out.println(fruits[0]);
        System.out.println("---");

        // Para "medir" conteudo do array:
        int numFruits = fruits.length;
        System.out.println(numFruits); // nr de elementos no array fruits - 5
        System.out.println("---");

        //Preencher array com o mesmo valor:
        // Arrays.fill(fruits, "Tomato"); -> altera todos os valores do array para 'Tomato'

        // para imprimir o vetor por linha:
        for (int i = 0; i < fruits.length; i++) {
            System.out.println(fruits[i]); // fruits[0] - iria imprimir 5 vezes banana
        }
        System.out.println("---");

        //Organizar Array:
        Arrays.sort(fruits); // Reordena por (str)->ordem alfabetica (int/doubles)->ordem crescente

        // ENHANCED FOR LOOP (foreach loop):
        //(datatype identifier : array)
        for (String fruit : fruits){ // for each fruit in array fruits, do this:
            System.out.println(fruit); // fruit é o elemento que varia por loop - identifier
        }



    }
}
