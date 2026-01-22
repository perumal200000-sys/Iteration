package Iteration;



import java.util.HashSet;
import java.util.Set;

public class EmployeeSet {

    public static void main(String[] args) {

        Set<Integer> employeeIds = new HashSet<>();

        // Adding employee IDs
        employeeIds.add(101);
        employeeIds.add(102);
        employeeIds.add(103);
        employeeIds.add(101); // Duplicate ID
        employeeIds.add(104);

        // Display employee IDs
        System.out.println("Employee IDs:");
        for (int id : employeeIds) {
            System.out.println(id);
        }
    }
}

