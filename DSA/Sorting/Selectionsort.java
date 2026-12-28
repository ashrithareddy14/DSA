//13 46 24 52 20 9
//TC - O(N^2)
//SC - O(1)
import java.util.*;

class Selectionsort{
    public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int mini;
    for(int i=0;i<=n-2;i++){
        mini = i;
        for(int j=i;j<=n-1;j++){
            if(arr[j]<arr[mini]){
                mini=j;
            }
        }
        int temp=arr[i];
        arr[i]=arr[mini];
        arr[mini]=temp;
    }
    for(int i=0;i<n;i++){
        System.out.println(arr[i]);
    }
}}
