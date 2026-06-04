import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class CharacterFrequency3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string: ");
        String str = sc.nextLine();

        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch: str.toCharArray()){
            map.put(ch,map.getOrDefault(ch, 0)+1);
        }

        System.out.println("Character Frequencies: ");
        for(Map.Entry<Character, Integer> e : map.entrySet()){
            System.out.println(e.getKey()+"="+e.getValue());
        }
    }
}
