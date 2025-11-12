public class Main10 {
    public static void main(String[] args){
        int x = 5;
        int y = 3;
        System.out.println(x > y ); // returns true, because 5 is higher than 3

        int age = 18;

        System.out.println(age >= 18);
        System.out.println(age < 18);

        boolean isLoggedIn = true;
boolean isAdmin = false;

System.out.println("Regular user: " + (isLoggedIn && !isAdmin));
System.out.println("Has access: " + (isLoggedIn || isAdmin));
System.out.println("Not logged in: " + (!isLoggedIn));


int result1 = 2 + 3 * 4;
int result2 = (2+3) * 4;

System.out.println(result1);
System.out.println(result2);

int result3 = 10 - 2 + 5; // (10 - 2) + 5 = 13
int result4 = 10 - (2 + 5); // 10 - 7 = 3

System.out.println(result3);
System.out.println(result4);
    }
    
}
