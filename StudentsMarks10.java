import java.util.*;

public class StudentsMarks10 {
    public static void main(String[] args) {
        TreeMap<Integer,Integer> marks = new TreeMap<>();

        marks.put(101,45);
        marks.put(102, 93);
        marks.put(104, 78);
        marks.put(104, 88);

       System.out.println("Student Records:");
       for(Map.Entry<Integer,Integer> e : marks.entrySet()){
        System.out.println("Roll No:" +e.getKey()+"Marks: "+e.getValue());
       }

       int highest = Collections.max(marks.values());
       int lowest = Collections.min(marks.values());

       int sum = 0;
       for(int m : marks.values())
        sum += m;

       double average = (double) sum/marks.size();

       System.out.println("Highest Marks: "+highest);
       System.out.println("Lowest Marks: "+lowest);
       System.out.println("Average Marks: "+average);
    }
}
