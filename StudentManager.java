import java.util.ArrayList;
public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    public void addStudent(Student student){
        students.add(student);
    }
    public void displayStudent(){
        System.out.println("displayStudent called");
        for(Student student : students){
            System.out.println(student.getEnrollment_no());
            System.out.println(student.getName());
            System.out.println(student.getAge());
            System.out.println(student.getGender());
            System.out.println(student.getAddress());

        }
    }
    public void searchStudent(String enrollment_no){ 
        for(Student student : students){
            if(student.getEnrollment_no().equals(enrollment_no)){
                System.out.println("Student found!");
                System.out.println(student.getAddress());
                System.out.println(student.getName());
                System.out.println(student.getAge());
            }
        }
    }
    public void removeStudent(String enrollment_no){
        System.out.println("remove student called");
        for(int i=0 ; i<students.size() ; i++){
            if(students.get(i).getEnrollment_no().equals(enrollment_no)){
                students.remove(i);
                return ;
            }
        }
    } 
    public void updateStudent(String enrollment_no) {
        for(int i=0 ; i<students.size() ; i++){
            if(students.get(i).getEnrollment_no().equals(enrollment_no)){
                //students.get(i).setEnrollment_no(enrollment_no);
                students.get(i).setName("New Name");
                students.get(i).setAge(26);
                students.get(i).setAddress("chandni Chowk, New Delhi");
            }
        }
    }
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Student student31 = new Student(
            "EN23IT301031",
            "Aarav",
            'M',
            20,
            "shastri Nagar, Sanawad"
        );
        manager.addStudent(student31);
        // manager.searchStudent("EN23IT301031");
        //manager.removeStudent("EN23IT301031");
        manager.updateStudent("EN23IT301031");
        manager.displayStudent();
    } 
}
