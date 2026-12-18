package Arrays.2D_Arrays;

public class basic3 {
        public static void main(String[] args) {
    int arr[][];
    arr = new int[3][4];
    
    Scanner sc = new Scanner(System.in);
    System.out.println("Value Provide karo bee");
    for(int i=0 ;i<arr.length-1 ; i++){
        for(int j=0 ; j<arr[i].length-1 ; j++){
            
            System.out.println("row ke liye = " + i + " Aur coloumn ke liye = " + j);
            arr[i][j] = sc.nextInt();
        }
        System.out.println( );
    }
    
	}
    
}
