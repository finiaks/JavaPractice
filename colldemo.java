
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class colldemo{
    public static void main(String[] args) {
        Collection<String> collec = new ArrayList<>();
        Collections.addAll(collec, "a","b","c");
        var containsA = collec.contains("a");
        System.out.println(collec);
        System.out.println(containsA);

        //list

        List<String> list = new ArrayList<>();
        Collections.addAll(list,"a","b","c","a");
        list.set(0, "x");
        System.out.println(list.get(1));
        System.out.println(list);
        list.remove(0);
        list.set(0, "a");
        System.out.println(list);
        System.out.println(list.indexOf("c"));
        System.out.println(list.lastIndexOf("a")); 
        System.out.println(list.subList
            (0,2));       

    }
}