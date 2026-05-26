public class Main11 {
   public static void main(String[] args){
    String s = null;
    String s1 = "navi";
    if(s.equals(s1))
    {
        System.out.println("Equal");
    }
    System.out.println(9/0);
   } catch(NullPointerException e)
   {
    System.out.println("Null");
   }
   catch(ArthemeticException e)
   {
    system.out.println("AE");
   }
}
