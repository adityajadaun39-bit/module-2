import java.util.*;
public class selection_sort {
    public static void selectionSort(int arr[], int n) {
        int i,j,temp,min;
        for(i=0;i<n-1;i++) {
            min=i;
            for(j=i+1;j<n;j++) {
                if(arr[j]<arr[min]) {
                    min=j;
                }
            }
            temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
    }
    public static void main(String[] args) {
        System.out.println("Enter the number of scores ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enter values :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        selectionSort(arr,n);
        for(int j=0;j<n;j++){
            System.out.print(arr[j]+" ");
        }

    }
}
