import java.util.*;

public class DictionaryTreeMap8 {
    public static void main(String[] args) {
        TreeMap<String,String> dictonary = new TreeMap<>();

        dictonary.put("Apple","A fruit");
        dictonary.put("Book","Collection of pages");
        dictonary.put("Computer","Electronic device");
        dictonary.put("Dog","Domestic animal");

        System.out.println("Dictonary Entries: ");
        for(Map.Entry<String,String> e : dictonary.entrySet()){
            System.out.println(e.getKey()+" : "+ e.getValue());
        }
    }
}
