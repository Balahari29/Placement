

public class Qumain {

    public static void main(String[] args){
        int k =3;
        Que q = new Que(5);
        Stacknu s = new Stacknu(k);
        Que q2 = new Que(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        for(int i=0;i<k;i++){

            s.push(q.poll());
        }
        while(!s.isEmpty()){
            q2.enqueue(s.pop());

        }
        while(!q.isEmpty()){
            q2.enqueue(q.dequeue());
        }
        q2.display();

    }
}
