import java.util.Scanner;

public class input {
   	public static void main(String[] args) {
		
    int arr[] = new int[5];
    Scanner sc = new Scanner(System.in);
    int n = arr.length;
    for(int i=0 ; i<= n-1 ; i++){
        System.out.println("Provide index for index " + i);
        arr[i] = sc.nextInt();
    }
    System.out.println("Array contains : ");
    for(int val : arr){
        System.out.println(val);
    }
} 
}
