public class Main9 {
    public static void main(String[] args){
    int x = 5;

    ++x;
    System.out.println(x); //6
    --x;
    System.out.println(x); //4

    int peopleInRoom = 0;

    // 3 people enter
    peopleInRoom++;
    peopleInRoom++;
    peopleInRoom++;

    System.out.println(peopleInRoom); // 3

    // 1 person leaves
    peopleInRoom--;

    System.out.println(peopleInRoom); //2
    }
}
