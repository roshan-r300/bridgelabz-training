import java.util.Scanner;

public class CountdownFor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		int counter = scan.nextInt();
		for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }
    }
}