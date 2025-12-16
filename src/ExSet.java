import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class ExSet {
    public static void main(String[] args) {

        //Interface Set: conjunto sem elementos duplicados, mas não garante a ordem dos elementos
        //HashSet: não garante a ordem dos elementos
        //TreeSet: MAntém os elementos em ordem, mas é mais lento que o HashSet

        Set<String> nomes = new HashSet<>();
        nomes.add("O Senhor dos Anéis");
        nomes.add("As Crônicas de Nárnia");
        nomes.add("Outsider");
        System.out.println(nomes);

        Set<String> livros = new HashSet<>(Set.of("Star Wars", "It", "Harry Potter"));
        Set<String> livros2 = new HashSet<>(Set.of("Harry Potter", "Jogos Vorazes"));

        Set<String> uniao = new HashSet<>(livros);
        uniao.addAll(livros2);
        System.out.println(uniao);

        //Interseção dos elementos em comum
        uniao.retainAll(livros2);
        System.out.println(uniao);

        //diferença
        uniao.removeAll(livros);
        System.out.println(uniao);

        Set<String> treeset = new TreeSet<>();
        treeset.add("A");
        treeset.add("C");
        treeset.add("E");
        treeset.add("R");
        treeset.add("B");

        System.out.println(treeset);

    }
}
