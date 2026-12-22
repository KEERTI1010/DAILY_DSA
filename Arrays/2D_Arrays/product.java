public class product {
    	public static void main(String[] args) {
	    int arr[][] = {{1,2,3} , {1,2,3}};
	    int product = 1;
	    for(int i=0 ;i<arr.length ; i++){
	        for(int j=0; j<arr[i].length ; j++){
	            product = product * arr[i][j];
	        }
	    }
	    System.out.println(product);
	}
}

//36
