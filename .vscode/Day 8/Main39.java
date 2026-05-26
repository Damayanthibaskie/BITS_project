import java.util.*;
public class Main39{
    public static void main(String[] args){
        HashSet<String> s1 = new HashSet<>();
        s1.add(1);
        s1.add(3);
        s1.add(5);
        HashSet<Integer> s2 = new HashSet<>();
        s2.add(5);
        s2.add(9);
        s2.add(4);
        s1.addAll(s2);
        System.out.println(s1);
    }
}
    
}
