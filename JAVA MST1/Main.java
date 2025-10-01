import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        try{
            System.out.print("Enter size of list: ");
            n = sc.nextInt();
        }
        catch(Exception e){
            System.out.println("Enter integer");
            sc.next();
            n = sc.nextInt();
        }

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int x;
            try {
                x = sc.nextInt();

            }
            catch (Exception e) {
                System.out.println("please enter an integer");
                sc.next();
                x = sc.nextInt();
            }
            list.add(x);
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += list.get(i);
        }
        try {
            int avg = sum / n;
            System.out.println("Average is: " + avg);
        }
        catch (ArithmeticException e) {
            System.out.println("List is empty");
        }

    }
}