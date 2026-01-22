
import java.util.PriorityQueue;
import java.util.Scanner;

public class topelement {
    public static void main(String[] args) {
        int [] arr = {1,2,34,5,6,64,77};
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        PriorityQueue<Integer> que = new PriorityQueue<>(k);
        for (int i = 0 ; i < arr.length-1; i++){
            if(arr[i] > arr[i+1]){
                if(que.peek() == arr[i]){
                    que.remove();
                    que.add(arr[i]);
                }
                else{
                    que.add(arr[i]);
                }
            }
            else{
                que.remove(arr[i]);
                que.add(arr[i+1]);
            }
        }
        System.out.println(que);
        sc.close();
    }
}
