import java.util.*;
public class moveZero {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int[]arr={1,0,2,3,0,5};
        int n =arr.length;
        int[]newarr=new int[n];
        int pos=0;
        for(int i=0;i<n;i++){
               if(arr[i]!=0){
            newarr[pos]=arr[i];
            pos++;
               }
        }
        for(int i=0;i<n;i++){
            System.out.print(newarr[i]+" ");
        }
    }
}
