import java.util.Scanner;

public class SustainableCity {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Pollution Level:");
        int pollution = sc.nextInt();

        if(pollution < 50){
            System.out.println("City is Sustainable");
        } else {
            System.out.println("City needs Improvement");
        }

        sc.close();
    }
}