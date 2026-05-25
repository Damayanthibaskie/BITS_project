 import java.util.Scanner;
 public class Case1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    for(int i=0;i<n;i++){
        int t = sc.nextInt();
        if((n&1)==0)
        {
            System.out.println("Even");
        }else{
            System.out.println("odd");
        }
    
    } sc.close();
}
 }
    
