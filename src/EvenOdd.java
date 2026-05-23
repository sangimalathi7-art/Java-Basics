import java.util.Scanner;


public class EvenOdd {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the Name: ");
        int a=sc.nextInt();

        if(a%2==0){
            System.out.println("It is Even Number");
        }
        else{
            System.out.println(("It is Odd Number"));
        }
    }
}
