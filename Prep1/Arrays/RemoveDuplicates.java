// remove duplicates from a array

public class RemoveDuplicates{
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,30,50,50,60};
        int visited = 45;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    arr[j]=visited;
                }
            }
            if(arr[i]!= visited){
                System.out.println(arr[i] + " ");
            }
        }
    }
}