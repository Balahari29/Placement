public class Ispalindrome {
    public static void main(String[] args) {

     int x= 121;
       int num =x;
    int rev =0;
    while(x>0){
       rev =rev*10 + x%10;
       x/=10;
    }
    if(num == rev){
       System.out.println("Number is palindrome");
    }
    else{
       System.out.println("Number is not palindrome");
    }
   

}

}