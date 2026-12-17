public class multi_array {
    public static void main(String[] args) {
		
    int arr[] = {1,2,3,4,5};
    int multi = 1;
    int n = arr.length;
    for(int i=0 ; i<=n-1 ; i++){
        int value = arr[i];
        multi = multi * value;
    }
    System.out.println(multi);
}
}
