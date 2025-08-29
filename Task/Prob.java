//input s="3[a]2[bc]" output aaabcbc.
import java.util.Stack;
class Prob{
    public static void main(String args[]){
  Stack <Character> stack = new Stack<>();
    Stack <Integer> countStack = new Stack<>();
    String s = "3[a]2[bc]";
    String result = "";
    
   
    for(int i=0;i<s.length();i++){
       char ch = s.charAt(i);

        if(Character.isDigit(ch)){
            countStack.push(Character.getNumericValue(ch));
        }
        else if(ch == '['){
            stack.push(s.charAt(i));


        }
        else if(ch == ']'){
            int count = countStack.pop(),c=1;
            String temp = "",res = "";
            while(!stack.isEmpty() && stack.peek()!= '['){
                temp = stack.pop() + temp;

            }
            res = temp;
            //System.out.println(res);
            stack.pop(); 
            if(stack.contains('[')){
               String  temp1 = "";
               while(!stack.isEmpty() && stack.peek()!= '['){
                    temp1 = stack.pop() + temp1;
                }
                
                if(count>c){
                    res+= temp;
                c++;
                }
                
                res = temp1 + res;
            
                int count1 = countStack.peek();
                for(int j=0;j<count1;j++){
                result= result + res;
            }


            }
            else{
            for(int j=0;j<count;j++){
                result= result + temp;
            }
        }



        
        }
        else{
            stack.push(s.charAt(i));
        }


    }
    System.out.println(result);
    }
}
 // for(String str : strs){

        //     // String sorted = new StringBuilder(str).reverse().toString();
        //     //  System.out.println(sorted);
        //      char[] arr1 = str.toLowerCase().toCharArray();
        //      Arrays.sort(arr1);
        //     if(map.containsKey(arr1)){
        //         List<String> temp = result.get(map.get(str));
        //         temp.add(str);
        //     }
        //     else{
        //         List<String> temp = new ArrayList<>();
        //         temp.add(str);
        //         result.add(temp);
        //         map.put(str, result.size()-1);
        //     }

            
        // }
