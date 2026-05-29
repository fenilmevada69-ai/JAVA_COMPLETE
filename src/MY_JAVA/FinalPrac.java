// public class FinalPrac {
// 	public static void main(String[] args) {
// 		byte age = 18;
// 		int phone = 908787112;
// 		long phone2 = 234567234L;
// 		float pie = 3.14f;
// 		char ch = '@';
// 		boolean isPass = true;
// 	}
// }



// abstract class Person {
//     private String name;
//     private int age;

//     public Person(String name, int age) {
//         this.name = name;
//         this.age = age;
//     }

//     // Encapsulation: getters and setters
//     public String getName() {
//         return name;
//     }

//     public void setName(String name) {
//         this.name = name;
//     }

//     public int getAge() {
//         return age;
//     }

//     public void setAge(int age) {
//         if (age > 0) {
//             this.age = age;
//         } else {
//             System.out.println("Age must be positive.");
//         }
//     }

//     // Abstraction
//     public abstract void displayDetails();
// }

// class Student extends Person {
//     private int rollNo;
//     private String course;
//     private double marks;

//     public Student(String name, int age, int rollNo, String course, double marks) {
//         super(name, age);
//         this.rollNo = rollNo;
//         this.course = course;
//         this.marks = marks;
//     }

//     public int getRollNo() {
//         return rollNo;
//     }

//     public void setRollNo(int rollNo) {
//         this.rollNo = rollNo;
//     }

//     public String getCourse() {
//         return course;
//     }

//     public void setCourse(String course) {
//         this.course = course;
//     }

//     public double getMarks() {
//         return marks;
//     }

//     public void setMarks(double marks) {
//         if (marks >= 0 && marks <= 100) {
//             this.marks = marks;
//         } else {
//             System.out.println("Marks must be between 0 and 100.");
//         }
//     }

//     // Polymorphism: method overriding
//     @Override
//     public void displayDetails() {
//         System.out.println("Student Details:");
//         System.out.println("Name: " + getName());
//         System.out.println("Age: " + getAge());
//         System.out.println("Roll No: " + rollNo);
//         System.out.println("Course: " + course);
//         System.out.println("Marks: " + marks);
//     }
// }

// public class FinalPrac {
//     public static void main(String[] args) {
//         Person p = new Student("Fenil", 20, 101, "Java", 85.5);

//         p.displayDetails();
//     }
// }