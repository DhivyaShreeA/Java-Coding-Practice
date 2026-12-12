import java.util.*;
public class insertEnd{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        int[]arr=new int[10];
        for(int i=0;i<6;i++){
              arr[i]=sc.nextInt();
        }
        arr[6]=10;
        for(int i=0;i<7;i++){
            System.out.print(arr[i]+" ");
            }
    }
}