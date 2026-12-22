public class MaxValue {
    	public static void main(String[] args) {
	    int arr[][] = {{1,2,3} , {10,92,93}};
	    int max = arr[0][0];
	    for(int i=0 ;i<arr.length ; i++){
	        for(int j=0; j<arr[i].length ; j++){
	            if(max < arr[i][j]){
	                max = arr[i][j];
	            }
	        }
	    }
	    System.out.println(max);
	}
}


//93