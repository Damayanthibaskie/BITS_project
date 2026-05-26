import java.util.*;
public class Main30 {
    public static void main(String[] args){
        HashMap<String , Integer> map = new HashMap<>();
        map.put("ravi",89);
        map.put("navi",99);
        map.put("sai",69);
        map.put("raj",69);
        for(String c : map.keySet())
        {
            if(map.get(c)==99)
            {
                System.out.println(c);
            }
        }
    }
    
}
