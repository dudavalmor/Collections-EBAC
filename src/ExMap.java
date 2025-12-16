import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class ExMap {
    public static void main(String[] args) {
        //map: representa chave -> valor, e cada chave é única
        //HashMap, TreeMap, LinkedHashMap

        Map<String, String> capitais = new HashMap();

        capitais.put("Rio de Janeiro", "RJ");
        capitais.put("São Paulo", "SP");
        capitais.put("Minas Gerais", "BH");
        capitais.put("Rio de Janeiro", null);

        System.out.println(capitais);
        System.out.println(capitais.get("São Paulo"));
        System.out.println(capitais.get("Brasil"));

        System.out.println(capitais.containsKey("Brasil"));
        System.out.println(capitais.containsKey("Rio de Janeiro"));

        System.out.println(capitais.containsValue("Brasil"));
        System.out.println(capitais.containsValue("SP"));

        capitais.remove("Rio de Janeiro");
        System.out.println(capitais);

        capitais.put("Santa Catarina", "FL");
        capitais.put("Paraná", "CWB");
        capitais.put("Rio Grande fo Sul", "POA");

        for(Map.Entry<String, String> entrada : capitais.entrySet()){
            System.out.println("Cidade: " + entrada.getKey());
            System.out.println("Capital: " + entrada.getValue());
            System.out.println();
        }

        Map<String, String> frutas = new TreeMap<>();
        frutas.put("morango", "vermelha");
        frutas.put("banana", "amarela");
        frutas.put("abacate", "verde");
        frutas.put("maçã", "vermelha");
        frutas.put("melão", "amarela");
        System.out.println(frutas);


    }
}
