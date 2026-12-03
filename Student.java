import java.util.Scanner;

class Student
{
    String USN, Name;

    void accept()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();
    }

    void display()
    {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }
}

class Main
{
    public static void main(String args[])
    {
        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println("Enter Student 1 Details:");
        s1.accept();

        System.out.println("\nEnter Student 2 Details:");
        s2.accept();

        System.out.println("\nStudent Details:");

        s1.display();
        s2.display();
    }
}