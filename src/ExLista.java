import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExLista {
    public static void main(String[] args) {

        List<String> nomes = new ArrayList<>();

        nomes.add("Eduarda");
        nomes.add("Alice");
        nomes.add("Bruno");
        nomes.add("Matheus");
        nomes.add("João");
        nomes.add("Eduarda");

        for(String nome : nomes){
            System.out.println(nome);
        }

        nomes.remove("Eduarda");
        nomes.remove("Bruno");

        System.out.println("\nApós remoção: ");
        for(String nome : nomes){
            System.out.println(nome);
        }

        Collections.sort(nomes);
        System.out.println(nomes);

        String nome = "Alex";
        boolean existe = nomes.contains(nome);
        System.out.println("Nome " + nome + " existe na lista: " + existe);

        System.out.println("Nome na posição 0: " + nomes.get(0));
    }
}
