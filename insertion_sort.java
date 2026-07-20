import java.util.*;
public class insertion_sort {
    public static void insertion(int arr[], int n)
    {
        int i, j, temp;
        for (i = 1; i < n; i++)
        {
            temp = arr[i];
            j = i - 1;
            while (j >=0 && arr[j] > temp )
            {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = temp;
        }
    }

    public static void main(String[] args) {
        System.out.println("Enter the number of response");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enter values");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        insertion(arr,n);
        for(int j=0;j<n;j++){
            System.out.print(arr[j]+" ");
        }

    }
}
