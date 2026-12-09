// find distinct elements in a array

public class Distinct{
    public static void main(String[] args){
        int arr[] = {10,20,30,40,50};
        int visited = -1;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    arr[j] = visited;
                }
            }
            if(arr[i] != visited){
            System.out.println(arr[i] + " ");
            }
        }
    }
}