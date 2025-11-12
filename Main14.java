public class Main14 {
    public static void main(String[] args) {
    int[] numbers = {1, 5, 10, 25};
    int sum = 0;

    // Loop through the array and add each element to sum
    for (int i = 0; i < numbers.length; i++) {
      sum += numbers[i];
    }

    System.out.println("The sum is: " + sum);

        int[][] myNumbers = { {1, 4, 2}, {3, 6, 8, 5, 2} };

    for (int row = 0; row < myNumbers.length; row++) {
      for (int col = 0; col < myNumbers[row].length; col++) {
        System.out.println("myNumbers[" + row + "][" + col + "] = " + myNumbers[row][col]);

            int[][] myNumbers = { {1, 4, 2}, {3, 6, 8, 5, 2} };

    for (int[] row : myNumbers) {
      for (int num : row) {
        System.out.println(num);

            int[][] myNumbers = { {1, 4, 2}, {3, 6, 8} };
    myNumbers[1][2] = 9;
    System.out.println(myNumbers[1][2]); // Outputs 9 instead of 8