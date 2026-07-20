import java.util.*;
public class linear_search {
    public static String linearsearch(int arr[],int n,int item)
    {
        for(int i=0;i<n;i++)
        {
            if(arr[i]==item)
            {
                return "Fraud Transaction found";
            }
        }
        return "Transaction not found";

    }

    public static void main(String[] args) {
        System.out.println("Enter the number of transactions: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Enter values");
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter fraud transaction: ");
        int value = sc.nextInt();
        System.out.println(linearsearch(arr,n,value));

    }
}
