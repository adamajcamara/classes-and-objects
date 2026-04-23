public class Student {
    String name;
    String major;
    int age;
    String residence;

    // This is a Simple method behavior
    public  void introduce() {
        System.out.println("Hi! My name is " + name + "\n" + "I am a " + major +" Student" + "\n" + "I'm " + age + " years old" + "\n" + "I live in " + residence);
    }

    public static void main(String [] args) {


        Student myStudent = new Student();// This is an object
        myStudent.name = "Adama J. Camara";
        myStudent.major = "Computer Science";
        myStudent.age = 20;
        myStudent.residence = "Farato";

        // Use the method behavior to print result
        myStudent.introduce();
    }
}
