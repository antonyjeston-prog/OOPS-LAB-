import java.util.Scanner;

class Hello
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email Address: ");
        String email = sc.nextLine();

        // 1. Length
        System.out.println("Length: " + email.length());

        // 2. Extract Username
        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        // 3. Extract Domain
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if(domain.equals("bmsce.ac.in"))
            System.out.println("Valid Institution Email");
        else
            System.out.println("Not an Institution Email");

        // 4. Convert to lowercase
        String lower = email.toLowerCase();
        System.out.println("Lowercase: " + lower);

        // 5. Check prefix
        System.out.print("Enter Prefix: ");
        String prefix = sc.nextLine();

        if(email.startsWith(prefix))
            System.out.println("Email starts with given prefix");
        else
            System.out.println("Email does not start with given prefix");

        // 6. Check suffix
        if(email.endsWith("bmsce.ac.in"))
            System.out.println("Email ends with valid domain");
        else
            System.out.println("Email does not end with valid domain");

        // 7. Replace domain
        String updated = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updated);

        // 8. Check sequence
        System.out.print("Enter sequence to search: ");
        String seq = sc.nextLine();

        if(email.contains(seq))
            System.out.println("Sequence Found");
        else
            System.out.println("Sequence Not Found");

        // 9. Remove leading and trailing spaces
        String trimmed = email.trim();
        System.out.println("Trimmed Email: " + trimmed);

        // 10. Compare two email addresses
        System.out.print("Enter Second Email: ");
        String email2 = sc.nextLine();

        if(email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Both Email Addresses are Identical");
        else
            System.out.println("Email Addresses are Different");

        sc.close();
    }
}