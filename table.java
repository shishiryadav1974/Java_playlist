import java.util.*;
public class table {
    // print a table
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number whoose table you want print:");
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            int c=i*n;
            System.out.println(n +"*"+ i + "=" + c);
        }
    }
}
