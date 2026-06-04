import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class WordFrequency2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        HashMap<String, Integer> map = new HashMap<>();

        String words[] = sentence.split("\\s+");

        for(String word: words){
            map.put(word, map.getOrDefault(word, 0)+1);
        }

        System.out.println("Word Frequencies: ");
        for(Map.Entry<String, Integer> e: map.entrySet()){
            System.out.println(e.getKey()+"="+e.getValue());
        }
    }
}
