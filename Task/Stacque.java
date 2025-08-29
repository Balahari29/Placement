

public class Stacque {
    public static void main(String[] args) {
        String input = "aabcddbe"; //input "aabcddbe" output:c.
        QueStr q = new QueStr(input.length());
        StrStack s = new StrStack(input.length());//input "aabcddbe" output:c.
        QueStr q2 = new QueStr(5);
        
        for(int i=0;i<input.length();i++){
            String ch = String.valueOf(input.charAt(i));
            q.enqueue(ch);
        }
        q.display();
    while(!q.isEmpty()){
        String current = q.poll();
       // System.out.println(current+"c");
        int count =0;
        int size = q.size();
        for(int j=0;j<size;j++){
           String temp = q.poll();
           //System.out.println(temp);
           if(temp.equals(current)){
                count++;
           }
         q.enqueue(temp);
            }
            if(count==0){
                System.out.println(current);
                return;
            }
            else{
                int give = q.size();
                for(int i=0;i<give;i++){
                    String temp = q.poll();
                    if(!temp.equals(current)){
                        q.enqueue(temp);
                }
            }
            
            
    }
}
         //s.push("bcabbaacda");
    //     String c=s.peak();
    //     for(int i=0;i<c.length();i++){
    //         q.enqueue(String.valueOf(c.charAt(i)));
    //        // System.out.println("");
    //         //q.display();
    //     } 
    //     for(int i=0;i<c.length();i++){
    //        String ch = q.poll();
    //        int count =0;
    //        for(int j=0;j<c.length();j++){
    //         if(i!=j && ch.equals(String.valueOf(c.charAt(j)))){
    //             count++;
    //             break;
    //         }
    //     }
    //     if(count==0){
    //        System.out.println(ch);
    //         return;
            
    //     }
    // }
    // q2.display(); 
}
}
