

public class Qmain {
   public  static boolean  prime(int n){
                if(n<2)
                   return false;
             for(int i=2;i<n/2;i++){
                if(n%i==0)
                    return false;
                
            }
 		        return true;
             }

    public static void main(String args[]){
        Queue q = new Queue(5);
        Queue q1= new Queue(5);
          Queue op= new Queue(10); 
          int k=9;
         q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        q.enqueue(5);
        q1.enqueue(8);
        q1.enqueue(4);
        q1.enqueue(8);
        q1.enqueue(12);
        q1.enqueue(4);

     while(!q.isEmpty() && !q1.isEmpty()){
         int a = q.poll();
         int b=q1.poll();
         if(a+b == k){
                op.enqueue(a);
                op.enqueue(b);
          
         }
     }
     op.display();















        //   //odd or even add
        // q.enqueue(2);
        // q.enqueue(7);
        // q.enqueue(4);
        // q.enqueue(9);
        // q1.enqueue(3);
        // q1.enqueue(6);
        // q1.enqueue(5);
        // q1.enqueue(2);
        // q1.enqueue(10);
        //    while(!q.isEmpty() || !q1.isEmpty()){
        //     int a = !q.isEmpty() ? q.poll() : 0;
        //     int b = !q1.isEmpty() ? q1.poll() : 0;
        //     if(a%2==0 && a!=0){
        //         op.enqueue(a+b);
        //     }
        //     else if(a!=0)
        //         op.enqueue(Math.abs(a-b));
        //     else
        //         op.enqueue(b);
        //    }
        //    op.display();

        
        //   q.enqueue(1);
        // q.enqueue(2);
        // q.enqueue(3);
        // q.enqueue(4);
        // q.enqueue(5);

// q1.enqueue(5);
// q1.enqueue(4);
// q1.enqueue(3);
// q1.enqueue(2);
// q1.enqueue(6);


// String s = "Null";
// boolean foundPrime = false;

// while(!q.isEmpty() && !q1.isEmpty()) {
//     int a = q.poll();
//     int b = q1.poll();
//     System.out.println(a + " " + b);
    
//     int sum = a + b;
//     if(prime(sum)) {
//         op.enqueue(sum);
//         foundPrime = true;
//     }
// }


// if(foundPrime) {
//     System.out.println("The prime numbers are:");
//     op.display();
// } else {
//     System.out.println(s);
// }
        

}
}