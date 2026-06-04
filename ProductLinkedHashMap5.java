import java.util.*;

public class ProductLinkedHashMap5 {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> products = new LinkedHashMap<>();

        products.put(1,"Laptop");
        products.put(2, "Mouse");
        products.put(3,"Keyboard");

        products.remove(2);

        System.out.println("Products: ");

        for(Map.Entry<Integer,String> e: products.entrySet()){
            System.out.println(e.getKey()+" : "+ e.getValue());
        }
    }
}
