import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentHashMap{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> students = new HashMap<>();
        
        while(true){
            System.out.println("\n1.Add 2.Search 3.Display 4.Delete 5.Exit");
            System.out.println("Enter choice: ");
            int ch = sc.nextInt();

            switch(ch){
                case 1:
                    System.out.println("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Student Name: ");
                    String name = sc.nextLine();
                    students.put(id,name);
                    break;

                case 2:
                    System.out.println("Enter Student ID to search: ");
                    id = sc.nextInt();
                    if(students.containsKey(id)){
                        System.out.println("Student Name: "+students.get(id));
                    }else{
                        System.out.println("Student not found");
                    }
                    break;
                
                case 3:
                    System.out.println("Student Records: ");
                    for(Map.Entry<Integer,String>e : students.entrySet()){
                        System.out.println(e.getKey()+":"+e.getValue());
                    }
                    break;
                
                case 4:
                    System.out.println("Enter Student ID to delete: ");
                    id = sc.nextInt();
                    students.remove(id);
                    System.out.println("Record deleted");
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}