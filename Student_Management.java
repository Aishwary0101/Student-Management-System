import java.util.ArrayList;

class Student{
    private String enrollment_no;
    private String name;
    private char gender;
    private int age;
    private String address;

    //para constructor
    public Student(String enrollment_no ,String name ,char gender ,int age ,String address){
    this.enrollment_no = enrollment_no;
    this.name = name;
    this.gender = gender;
    this.age = age;
    this.address = address;
    }
    //set values
    public void setEnrollment_no(String enrollment_no){
        this.enrollment_no = enrollment_no;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setGender(char gender){
        this.gender = gender;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setAddress(String address){
        this.address = address;
    }
    //get values
    public String getEnrollment_no(){
        return enrollment_no;
    }
    public String getName(){
        return name;
    }
    public char getGender(){
        return gender;
    }
    public int getAge(){
        return age;
    }
    public String getAddress(){
        return address;
    }
    // overidding to string method
    @Override
    public String toString() {

        return "Enrollment No: " + enrollment_no +
           "\nName: " + name +
           "\nGender: " + gender +
           "\nAge: " + age +
           "\nAddress: " + address;
    }
}
public class Student_Management {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<Student>();
        Student student1 = new Student("EN23IT301001", "Aarav", 'M', 20, "Vijay Nagar, Indore");
        Student student2 = new Student("EN23IT301002", "Aditya", 'M', 21, "Bhawarkua, Indore");
        Student student3 = new Student("EN23IT301003", "Ananya", 'F', 20, "Palasia, Indore");
        Student student4 = new Student("EN23IT301004", "Rohan", 'M', 22, "Rau, Indore");
        Student student5 = new Student("EN23IT301005", "Priya", 'F', 21, "Rajendra Nagar, Indore");
        Student student6 = new Student("EN23IT301006", "Rahul", 'M', 20, "Sudama Nagar, Indore");
        Student student7 = new Student("EN23IT301007", "Sneha", 'F', 19, "Scheme No. 54, Indore");
        Student student8 = new Student("EN23IT301008", "Kunal", 'M', 21, "Mahalaxmi Nagar, Indore");
        Student student9 = new Student("EN23IT301009", "Aishwary", 'M', 20, "Rau, Indore");
        Student student10 = new Student("EN23IT301010", "Ishita", 'F', 20, "Geeta Bhawan, Indore");

        Student student11 = new Student("EN23IT301011", "Arjun", 'M', 22, "Tilak Nagar, Indore");
        Student student12 = new Student("EN23IT301012", "Kavya", 'F', 21, "Navlakha, Indore");
        Student student13 = new Student("EN23IT301013", "Harsh", 'M', 20, "Mhow, Indore");
        Student student14 = new Student("EN23IT301014", "Riya", 'F', 19, "Bengali Square, Indore");
        Student student15 = new Student("EN23IT301015", "Yash", 'M', 21, "Kanadia Road, Indore");
        Student student16 = new Student("EN23IT301016", "Simran", 'F', 20, "LIG Colony, Indore");
        Student student17 = new Student("EN23IT301017", "Akash", 'M', 22, "Pardeshipura, Indore");
        Student student18 = new Student("EN23IT301018", "Muskan", 'F', 20, "Khajrana, Indore");
        Student student19 = new Student("EN23IT301019", "Dev", 'M', 21, "Ring Road, Indore");
        Student student20 = new Student("EN23IT301020", "Nisha", 'F', 22, "Annapurna Road, Indore");

        Student student21 = new Student("EN23IT301021", "Siddharth", 'M', 20, "Airport Road, Indore");
        Student student22 = new Student("EN23IT301022", "Pooja", 'F', 21, "Sudama Nagar, Indore");
        Student student23 = new Student("EN23IT301023", "Ayush", 'M', 19, "Rau, Indore");
        Student student24 = new Student("EN23IT301024", "Neha", 'F', 20, "Vijay Nagar, Indore");
        Student student25 = new Student("EN23IT301025", "Vivek", 'M', 22, "Palasia, Indore");
        Student student26 = new Student("EN23IT301026", "Shreya", 'F', 21, "Bhawarkua, Indore");
        Student student27 = new Student("EN23IT301027", "Manish", 'M', 20, "Rajendra Nagar, Indore");
        Student student28 = new Student("EN23IT301028", "Tanvi", 'F', 19, "Mahalaxmi Nagar, Indore");
        Student student29 = new Student("EN23IT301029", "Ritik", 'M', 21, "Mhow, Indore");
        Student student30 = new Student("EN23IT301030", "Aditi", 'F', 20, "Scheme No. 78, Indore");
        
        // adding it in arraylist
        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);
        students.add(student5);
        students.add(student6);
        students.add(student7);
        students.add(student8);
        students.add(student9);
        students.add(student10);

        students.add(student11);
        students.add(student12);
        students.add(student13);
        students.add(student14);
        students.add(student15);
        students.add(student16);
        students.add(student17);
        students.add(student18);
        students.add(student19);
        students.add(student20);

        students.add(student21);
        students.add(student22);
        students.add(student23);
        students.add(student24);
        students.add(student25);
        students.add(student26);
        students.add(student27);
        students.add(student28);
        students.add(student29);
        students.add(student30);


        student1.setAge(23);
        System.out.println(student1);

    }
}
