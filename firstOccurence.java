public class firstOccurence {
    //to find the first occurence usin recurrsion
    public static int firstOccurence(int arr[],int key,int i){
        if(i==arr.length){//base case
        }
        if(arr[i]==key){
            return i;

        }
        return firstOccurence(arr,key,i+1);
    }
    public static void main(String args[]){
        int arr[]={8,3,6,9,5,10,2,5,3};
        System.out.println(firstOccurence(arr, 5, 0));
    }

}
