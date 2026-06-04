import java.util.*;

public class EmployeeTreeMap9 {
    public static void main(String[] args) {
        TreeMap<Integer, String> employees = new TreeMap<>();

        employees.put(103,"Rahul");
        employees.put(101,"Amit");
        employees.put(104,"Priya");
        employees.put(102,"Neha");

        System.out.println("Employee Records: ");
        for(Map.Entry<Integer,String>e:employees.entrySet()){
            System.out.println(e.getKey() + " : "+e.getValue());
        }
    }
}
