import java.util.Arrays;
public class ReverseLogic{
    public static void solution(int[] arr,int k){
        int size = arr.length;
        k = k % size;

        reverse(arr, 0, k-1);
        reverse(arr, k, size-1);
        reverse(arr, 0, size-1);
    }
    public static void reverse(int[] arr, int left, int right){

        while(left < right) {
            int temp = arr[left];
            arr[left] = arr[left];
            arr[left] = temp;

        }
    }
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        solution(arr,2);
        System.out.println(Arrays.toString(arr));
    }
}