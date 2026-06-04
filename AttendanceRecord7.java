import java.util.LinkedHashMap;
import java.util.Map;

public class AttendanceRecord7 {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> attendance = new LinkedHashMap<>();

        attendance.put(101,"Present");
        attendance.put(102,"Absent");
        attendance.put(101,"Present");
        attendance.put(101,"Present");

        System.out.println("Attendance Records: ");
        for(Map.Entry<Integer, String> e : attendance.entrySet()){
            System.out.println("Roll No: "+e.getKey()+" Status: "+e.getValue());
        }
    }
}
