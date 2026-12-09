// find the occurrence of each element in a array

public class Occurrence{
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50,30,20,10,50,60};
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            boolean flag = false;
            for(int k=0;k<i;k++){
                if(arr[i]==arr[k]){
                    flag = true;
                    break;
                }
            }
            if(!flag){
                System.out.println(arr[i] + "->" + count);
            }
        }
    }
}