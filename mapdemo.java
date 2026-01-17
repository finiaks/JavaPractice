import java.util.HashMap;
import java.util.Scanner;

public class mapdemo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();
        char [] ch1 = str1.toCharArray();
        char [] ch2 = str2.toCharArray();
        for(char c1 : ch1){
            map1.put(c1,map1.getOrDefault(c1, 0)+1);
        }

        for(char c2 : ch2){
            map2.put(c2,map2.getOrDefault(c2, 0)+1);
        }

        for(char to: map1.keySet()){
            int val1 = map1.getOrDefault(to, 0);
            int val2 = map2.getOrDefault(to, 0);

            map1.put(to, val1 - val2);
        }
    
        System.out.println(map1);
        sc.close();
    }
}