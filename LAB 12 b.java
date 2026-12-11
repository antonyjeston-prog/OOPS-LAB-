import java.util.*;

class Student {
    String USN, Name, Branch;
    double CGPA;

    Student(String USN, String Name, String Branch, double CGPA) {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.CGPA = CGPA;
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println("--------------------");
    }
}

public class CollegePlacement {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<Student>();
        HashMap<String, Student> map = new HashMap<String, Student>();

        Scanner sc = new Scanner(System.in);

        // Registering students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Student Details:");

            System.out.print("Enter USN: ");
            String usn = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Branch: ");
            String branch = sc.nextLine();

            System.out.print("Enter CGPA: ");
            double cgpa = sc.nextDouble();
            sc.nextLine();

            Student s = new Student(usn, name, branch, cgpa);

            students.add(s);
            map.put(usn, s);

            System.out.println("Student registered successfully!");
        }

        // Searching student by USN
        System.out.print("\nEnter USN to search: ");
        String searchUSN = sc.nextLine();

        if (map.containsKey(searchUSN)) {
            System.out.println("\nStudent Found:");
            map.get(searchUSN).display();
        } else {
            System.out.println("Student not found!");
        }

        // Removing student by USN
        System.out.print("Enter USN to remove: ");
        String removeUSN = sc.nextLine();

        if (map.containsKey(removeUSN)) {
            Student s = map.remove(removeUSN);
            students.remove(s);
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Student not found!");
        }

        // Displaying all registered students using Iterator
        System.out.println("\nAll Registered Students:");

        Iterator<Student> itr = students.iterator();

        while (itr.hasNext()) {
            Student s = itr.next();
            s.display();
        }

        sc.close();
    }
}