import java.util.*;

class Arraaylist{
    public static void main(String [] args){
        // ArrayList<String> list = new ArrayList<>();
        // list.add("Aero");
        // list.add("Cse");
        // list.add("Aiml");
        // list.add("IT");
        // list.add("ece");
        // list.removeIf(lists -> lists.length()%2==0);
        // System.out.println(list);
    //       Stack <Character> stack = new Stack<>();
    // Stack <Integer> countStack = new Stack<>();
    // String s = "3[a2[c]]";
    // String result = "";
    
   
    // for(int i=0;i<s.length();i++){
    //    char ch = s.charAt(i);

    //     if(Character.isDigit(ch)){
    //         countStack.push(Character.getNumericValue(ch));
    //     }
    //     else if(ch == '['){
    //         stack.push(s.charAt(i));

    //     }
    //     else if(ch == ']'){
    //         int count = countStack.pop();
    //         String temp = "";
    //         while(!stack.isEmpty() && stack.peek()!= '['){
    //             temp = stack.pop() + temp;
    //         }
    //         stack.pop(); 
    //         for(int j=0;j<count;j++){
    //             result= result + temp;
    //         }



        
    //     }
    //     else{
    //         stack.push(s.charAt(i));
    //     }


    // }
    // System.out.println(result);
    // }
   
    // input [2,3,4,7,6,3,1,9] output [1,2,3,4,5,6,7,8,9]
//    HashMap<Integer,Boolean> map = new HashMap<>();
//    int [] arr = {2,3,4,7,6,3,1,9};
//    Arrays.sort(arr);
//     for(int i=0;i<arr.length;i++){
//         map.put(arr[i], true);
//     }
//     for(int i=1;i<arr.length;i++){
//         if(!map.containsKey(i)){
//             System.out.println(i);
//         }
//     }

// input s="success" output s-3 u-1 c-2 e-1.
// 
//  HashMap<Character,Integer> map=new HashMap<>();
//         String s="success";
//         for(int i=0;i<s.length();i++){
//             char ch=s.charAt(i);
//             if(map.containsKey(ch))
//             map.put(ch, map.get(ch)+1);
//             else
//             map.put(ch, 1);
//         }
       // System.out.println(map);

 // input [eat,tea,tan,ate,nat,bat] output [[eat,tea,ate],[tan,nat],[bat]]
 String [] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = new ArrayList<>();
        HashMap<String,Integer> map = new HashMap<>();
        int j = 0;
       for(int i=0;i<strs.length;i++){
         char ch[] = strs[i].toCharArray();
         Arrays.sort(ch);
         if(map.containsKey(String.valueOf(ch))){
             List<String> temp = result.get(map.get(String.valueOf(ch)));
             temp.add(strs[i]);
            // System.out.println(temp);
         }
         else{
             List<String> temp = new ArrayList<>();
             temp.add(strs[i]);
             //System.out.println(temp);
             result.add(temp);
             map.put(String.valueOf(ch), j);
             j++;
         }

    }
        
        System.out.println(result);


    }
}
//order number in as even numbers in descending order