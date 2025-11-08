import java.util.*;
public class compare3number {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int a=sc.nextInt();
        System.out.println("enter the number:");
        int b=sc.nextInt();
        System.out.println("enter the number:");
        int c=sc.nextInt();
        if(a>=b && b<=c){
            System.out.println("a is larger");
        }
        else if(b>=c) {
            System.out.println("b is larger");
        }
        else{
            System.out.println("c is larger");
        }
    }
}
