// find duplicate elements in an array

public class Duplicate{
    public static void main(String[] args){
        int arr[] = {10,20,30,40,30,20,50,60,60};
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<i;j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}