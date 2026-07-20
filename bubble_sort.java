import java.util.*;
public class bubble_sort {
    public static void Bubblesort(int arr[], int n)
    {
        int i, j, temp;
        for (i=0;i<n-1;i++) {
            for (j=0;j<n-i-1;j++) {
                if (arr[j]>arr[j+1]) {
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        System.out.println("Enter the number of salaries: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enter the salaries: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Bubblesort(arr,n);
        for(int j=0;j<n;j++){
            System.out.print(arr[j]+" ");
        }

    }
}
