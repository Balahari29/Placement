import java.util.LinkedList;

public class Reversewords {
    public static void main(String[] args) {
        // String  s = "Better than Yesterday";
        // LinkedList<String> words = new LinkedList<String>();
        // String [] wordsarray = s.split(" ");
        // for(int i = wordsarray.length - 1; i >= 0; i--) {
        //     words.add(wordsarray[i] + " "  );
        // }
        // System.out.println(words);


    //     for (String word : s.split(" ")) {
    //         words.add(word);
    //     }
    //     Stack<String> stack =new Stack<>();
    //     while(!words.isEmpty()) {
    //         stack.push(words.pollLast());
    //     }
    //     while(!stack.isEmpty()) {
    //     words.add(stack.pop());
    //     }
    //     System.out.println(words.toString());
LinkedList<Integer> list = new LinkedList<Integer>();
LinkedList<Integer> even = new LinkedList<Integer>();

 //input list = 2,,5,8,11,14,7 k=2 output list = 8 ,5,14,11,2,7
list.add(2);
list.add(5);
list.add(8);
list.add(11);
list.add(14);
list.add(7);
//int arr[] = new int[3];
//int j=0;
for(int i=0;i<list.size();i++){
if(list.get(i)%2==0){
   even.add(list.get(i));
   //arr[j++]=i;
}
}
int k=2; 
for(int i=0;i<k;i++){
    if(!list.isEmpty()){
   int  rot= even.removeLast();
   even.addFirst(rot);
}
}
int index =0;
for(int i=0;i<list.size();i++){
    if(list.get(i)%2==0){
        list.set(i,even.get(index++));
    }
}
System.out.println(list);
     }
}
