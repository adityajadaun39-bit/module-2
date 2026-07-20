import java.util.Scanner;

public class binary_search {
    public static int binarySearch(int arr[], int left, int right, int key)
    {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] < key) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println("Enter the number of IDs: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Enter values");
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter ID to search: ");
        int value = sc.nextInt();
        int result=binarySearch(arr,0,n,value);
        if(result==-1){
            System.out.println("Not found");
        }
        else {
            System.out.println("Log Found");
        }

    }
}
