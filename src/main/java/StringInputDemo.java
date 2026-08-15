import java.util.Scanner;

public class StringInputDemo {
    static void main() {


        Scanner scanner = new Scanner(System.in);


        System.out.print("What is your fav color? ");

        String color = scanner.nextLine();

        System.out.print("What is your fav hobby? ");

        String hobby = scanner.nextLine();


        System.out.println("Your fav color is " + color);
        System.out.println("Your fav hobby is " + hobby);

        scanner.close();

    }
}
