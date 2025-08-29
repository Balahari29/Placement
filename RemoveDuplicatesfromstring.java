import java.util.*;
public class RemoveDuplicatesfromstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        System.out.println("String without duplicates: " + removeDuplicates(input));
        System.err.println(numbertoWords(input));
    }
public static String removeDuplicates(String str) {
String str1 = "";


// without using built-in methods
 for (int i = 0; i < str.length(); i++) {
        boolean alreadyInResult = false;
      
        for (int j = 0; j < str1.length(); j++) {
            if (str.charAt(i) == str1.charAt(j)) {
                alreadyInResult = true;
                break;
            }
        }
    
        if (!alreadyInResult) {
            str1 += str.charAt(i);
        }
    }
    return str1;
     // for (int i = 0; i < str.length() - 1; i++) {
    //     for (int j = i + 1; j < str.length(); j++) {
    //         if (str.charAt(i) == str.charAt(j)) {
    //             str = str.substring(0, i) + str.substring(i + 1);
    //             System.out.println(str);
    //             j--;
    //         }
    //     } 
    // }
    // return str;

}
public static String numbertoWords(String str) {
    // input: 111010110 ouput : C A B.

  String str1 = "";
    int count = 0;
    
    for(int i = 0; i < str.length(); i++) {
        if(str.charAt(i) == '1') { 
            count++;
        
            if(i == str.length() - 1 && count > 0) {
                str1 += (char)(64 + count);
            }
        }
        else if(str.charAt(i) == '0') {
            if(count > 0) {
                str1 += (char)(64 + count);
                count = 0;
            }
        }
        
    }
    
    return str1;
}
// String [] words = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
// String result = "";

// for(int i = 0; i < str.length(); ) {
//         if(str.charAt(i) == '0') {
//             i++;
//             continue;
//         }
//         int count = 0;
//         for(int j = i; j < str.length()  ; j++) {
//             count++;
//             i++; 
//         }
        
//         if(count > 0) {
//             result += words[count-1];
//         }
//     }
    
//     return result;
}



   


