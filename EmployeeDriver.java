package StreamProgarm;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeDriver {
    public static void main(String[] args) {

        List<Employee> li= Arrays.asList(
            new Employee(1, "Mayur", 23, "Male", "IT", 2024, 35000),
            new Employee(2, "Rahul", 25, "Male", "HR", 2022, 30000),
            new Employee(3, "Sneha", 22, "Female", "IT", 2023, 40000),
            new Employee(4, "Aarti", 26, "Female", "Finance", 2021, 45000),
            new Employee(5, "Amit", 28, "Male", "IT", 2020, 60000)
        );

//        // Print all employees
//        li.forEach(System.out::println);
//    }
//        //Count  Male and Female Employee
//       Map<String,Long>genderCount=li.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.counting())) ;
//       System.out.println("Gender count:-"+genderCount);
//      //Sorting The Employee using Department 
//       li.stream().filter(i->i.getDepartment().equalsIgnoreCase("IT"))
//       .forEach(System.out::println);
//       // Sorting the Employee using gender
//       li.stream().filter(i->i.getGender().equalsIgnoreCase("Male"))
//       .forEach(System.out::println);
       //Highest Salary of employee
       Employee HighestSalary=li.stream().max(Comparator.comparing(Employee::getSal)).get();
       System.out.println("Highet Salary is "+HighestSalary);
       
       // Average Salary of each department
       
       Map<String,Double>map=li.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSal)));
       System.out.println(map);
       //Joining after 2022
       li.stream().filter(i->i.getYearofjoining()>2022).forEach(System.out::println);
       //Sort the employee by salary
       li.stream().sorted(Comparator.comparing(Employee::getSal).reversed())
       .forEach(System.out::println);
       
       
    }
    
   
}
