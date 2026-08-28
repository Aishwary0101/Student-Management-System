import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StudentManager manager = new StudentManager();
        System.out.println("+--------------------------------------+");
        System.out.println("+-------Student Management System------+");
        System.out.println("+--------------------------------------+");
        while(true){
            System.out.println("1. Add Student");
            System.out.println("2. Display Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Exit");
            
            System.out.println("Enter your choice: ");
            int choice = Integer.parseInt(br.readLine());
            if(choice == 1){

                System.out.println("Enter Enrollment no.: ");
                String enrollment_no = br.readLine();
                System.out.println("Enter name: ");
                String name = br.readLine();
                System.out.println("Enter Gender: ");
                char gender = br.readLine().charAt(0);
                System.out.println("Enter age: ");
                int age = Integer.parseInt(br.readLine());
                System.out.println("Enter address: ");
                String address = br.readLine();
                Student student = new Student(
                    enrollment_no,
                    name,
                    gender,
                    age,
                    address
                );
                manager.addStudent(student);
            }
            else if(choice == 2){
                manager.displayStudent();
            }else if(choice == 3){
                System.out.println("Enter enrollment_no. : ");
                String enrollment_no = br.readLine();
                manager.searchStudent(enrollment_no);
            }else if(choice == 4){
                System.out.println("Enter enrollment_no. : ");
                String enrollment_no = br.readLine();
                manager.updateStudent(enrollment_no);
            }else if(choice == 5){
                System.out.println("Enter enrollment_no. : ");
                String enrollment_no = br.readLine();
                manager.removeStudent(enrollment_no);
            }
            else if(choice == 6){
                break;
            }
            else{System.out.println("Invalid choice!");}
        }
    }
}
