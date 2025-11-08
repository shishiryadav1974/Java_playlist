public class pattern1{
    public static void main(String args[]){
        int n=4;
        for(int lines=1;lines<=n;lines++){
            for(int stars=1;stars=(n-lines+1);stars++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}