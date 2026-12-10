// find n number of subArrays in a array

public class NSubArrays{
    public static void main(String[] args){
        int arr[] = {10,20,30,40,50};
        int n = 2;
        for(int i=0;i<=arr.length-n;i++){
            for(int j=i;j<i+n;j++){
                System.out.print(arr[j] + " ");
            }
            System.out.println();
        }
    }
}