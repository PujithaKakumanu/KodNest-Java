import java.util.*;
public class OrAndXorOperationInArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[] = new int[n];
        for(int i =0; i<n;i++){
            arr[i] = sc.nextInt();
        }
        int res =0;
        for(int i =0; i<n;i++){
            res = res^arr[i];
            //res = res&arr[i];
            //res = res|arr[i];

        }
        System.out.println(res);
    }
    
}
