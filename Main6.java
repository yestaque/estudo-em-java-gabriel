public class Main6 {
    public static void main(String[] args) {
        String name = "John";
        System.out.println("Hello " + name);
        String firstName = "John ";
        String lastName = "Doe";
        String fullName = firstName + lastName;
        System.out.println(fullName);
        int x = 5;
        int y = 6;
        int z = 50;
        System.out.println(x + y);
        System.out.println("The sum is " + x + y); // Prints: The sum is 56
        System.out.println("The sum is " + (x+y)); // Prints: The sum is 11
        System.out.println(x + y + z);
            // Good
    int minutesPerHour = 60;

    // OK, but not so easy to understand what m actually is
    int m = 60;
    
    System.out.println(minutesPerHour);
    System.out.println(m);

        final int MINUTES_PER_HOUR = 60;
    final int BIRTHYEAR = 1980;

    System.out.println(MINUTES_PER_HOUR);
    System.out.println(BIRTHYEAR);
    }
}
