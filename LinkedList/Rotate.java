public class Rotate {
    /**
     * @param args
     */
    public static void main(String args[]){
        String s = "waterbottle";
       int k=3;
         String s1="",s2="",another ="erbottlewat";
        


        // 
        for(int i=0;i<s.length();i++){
            if(i<k) s1+=s.charAt(i);
            else s2+=s.charAt(i);
        }
        System.out.println("Original String: "+s2+s1);
        String s3 =s2+s1;


        
        if(s3.equals(another)){
        System.out.println("True");
        }
        else{
            System.out.print("false");
        }

        //swap first and last characters of s output like this: qwerty -> ywertq
        
    //     for(int i=0;i<s.length();i++){
    //         if(i==0) s1+=s.charAt(s.length()-1);
    //         else if(i==s.length()-1) s2+=s.charAt(0);
    //         else s1+=s.charAt(i);

    // }
    // System.out.println(s1+s2);

    //check if the given string is rotation of the another string : input "waterbottle" , erbottlewat output true.
    // String inputstr = "waterbottle";
    // String rotated = "erbottlewat";
}


}
