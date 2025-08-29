
import java.util.Scanner;

public class Queue2 {
    public static void main(String args[]){
        Que q = new Que(8);
        Que q1 = new Que(4);
        Que q2 = new Que(8);
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            int num = sc.nextInt();
            q.enqueue(num);
        }
       
        for(int i=0;i<n/2;i++){
            q1.enqueue(q.dequeue());
        }
       
        while(!q1.isEmpty() ||!q.isEmpty()){
           q2.enqueue(q1.dequeue());
           q2.enqueue(q.dequeue());
        }
        q2.display();

    }
}
