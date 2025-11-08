public class optimizedpower {
    // optimized way to print power whoose time complexities is 0(logn)
    public static int optimizedPower(int a,int n){
        if(n==0){// Base case
            return 1;
        }
        int halfpower=optimizedPower(a, n/2);
        int halfPowersq=halfpower*halfpower;

        // when n is odd
        if(n%2 !=0){
            halfPowersq= a * halfPowersq;

        }
        return halfPowersq;
    }
    public static void main(String args[]){
        int a=2;
        int n=5;
        System.out.println(optimizedPower(a, n));
    }
}
