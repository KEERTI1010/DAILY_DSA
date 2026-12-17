public class Sum {
    	public static void main(String[] args) {
		int[] arr = {10,100,10,10,13};
        int sum = 0;
        for(int i = 0; i< arr.length;i++) {
        sum = sum + arr[i];
        }
        System.out.println(sum);
	}
}
