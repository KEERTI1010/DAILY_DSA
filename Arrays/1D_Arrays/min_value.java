public class min_value {
    public static void main(String[] args) {
		
    int arr [] = { 1,20 ,-39,143 ,4 ,5};
    int n = arr.length;
    int minValue = arr[0];
    for(int i=0 ; i<=n-1 ;i++){
        if(arr[i] < minValue){
            minValue=arr[i];
        }
    }
    System.out.println(minValue);
}
}

//-39
