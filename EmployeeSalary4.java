import java.util.HashMap;
import java.util.Map;

public class EmployeeSalary4 {
    public static void main(String[] args) {
        HashMap<Integer, Double> emp = new HashMap<>();

        emp.put(101,50000.0);
        emp.put(102,75000.0);
        emp.put(103,60000.0);

        System.out.println("Employee Records: ");
        for(Map.Entry<Integer,Double> e:emp.entrySet()){
            System.out.println("ID: "+e.getKey()+"Salary: "+e.getValue());

        }
        int maxId = 0;
        double maxSalary = 0;

        for(Map.Entry<Integer,Double> e : emp.entrySet()){
            if(e.getValue() > maxSalary)
                maxSalary = e.getValue();
                maxId = e.getKey();
        }
        System.out.println("Highest Salary Employee ID: "+ maxId + " Salary: "+maxSalary);
    }
}
