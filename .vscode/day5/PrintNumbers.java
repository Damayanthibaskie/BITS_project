public class PrintNumbers{
    public static void func(int n){
        // base case
        if(n == 0) return;

        System.out.print(n + " ");

        func(n-1);
    }
        public static void main(String[] args){
            func (5);
        }
    }
