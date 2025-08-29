import java.util.Arrays;
public class Zoho {
    public static void main(String  args[]){
        int a [] = {5,8,4,3,2,6,1,7};
        //Zoho obj = new Zoho();
        oddvseven(a);
    }
    public static void oddvseven(int a[]){
        int odd =0, even = 0;
        for(int i=0; i<a.length; i++){
            if(a[i]%2==0){
                even++;
            }else{
                odd++;
            }
        }
        int [] oddarr= new int[odd];
        int [] evenarr= new int[even];
        int o = 0, e = 0;
        for(int i=0; i<a.length; i++){
            if(a[i]%2==0){
                evenarr[e++] = a[i];
            }else{
                oddarr[o++] = a[i];
            }
        }
        Arrays.sort(oddarr);
        Arrays.sort(evenarr);
        System.out.println("Odd elements: " + Arrays.toString(oddarr));
        //System.out.println("Even elements: " + Arrays.toString(evenarr));
        for(int i=0;i<evenarr.length/2;i++){
            int temp = evenarr[i];
            evenarr[i] = evenarr[evenarr.length-1-i];
            evenarr[evenarr.length-1-i] = temp;
        }
        System.out.println("Even elements: " + Arrays.toString(evenarr));
        int result[] = new int[odd+even];
        for(int i=0;i<oddarr.length;i++){
            result[i] = oddarr[i];
        }
        for(int i=0;i<evenarr.length;i++){
            result[odd+i] = evenarr[i];
        } 
        System.out.print("Merged elements: " + Arrays.toString(result));
    }
    
}
