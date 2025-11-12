public class Main8Math {
    public static void main(String[] args) {
        int sum1 = 100 + 50;
        int sum2 = sum1 + 250;
        int sum3 = sum2 + sum2;
        System.out.println(sum1);
        System.out.println(sum2);
        System.out.println(sum3);
        int x = 100 + 50;
        System.out.println(x);

        int z = 10;
        int y = 3;

        System.out.println(z+y);
        System.out.println(z - y);
        System.out.println(z * y);
        System.out.println(z / y);
        System.out.println(z % y);

        int p = 5;
        ++p;
        System.out.println(p); // 6
        --p;
        System.out.println(p); // 5

        int a = 10;
        int b = 3;
        System.out.println(a / b); // Integer division, result is 3

        double c = 10.0d;
        double d = 3.0d;
        System.out.println(c / d); // Decimal division, result is 3.333...
    }
}
