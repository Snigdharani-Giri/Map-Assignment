import java.util.*;

public class BrowserHistory6 {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> history = new LinkedHashMap<>();

        history.put(1,"www.google.com");
        history.put(2,"www.youtube.com");
        history.put(3,"www.github.com");
        history.put(4,"www.wikipedia.org");

        System.out.println("Browser History: ");
        for(Map.Entry<Integer, String> e : history.entrySet()){
            System.out.println(e.getValue());
        }
    }
}
