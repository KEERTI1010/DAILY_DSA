public class basic2 {
        public static void main(String[] args) {
	int[][] arr;
	arr =  new int[3][4];
	int[][] brr = {{1,2},{2,3,4,5},{3,4,5,6,7},{4}};
	//System.out.println(brr[0][0]);
	
	int ilength = brr.length;
	//int jlength = brr[0].length;

    for(int i=0 ; i<= ilength-1 ; i++){
        int jlength = brr[i].length;
        for(int j=0 ; j<= jlength-1 ;j++){
            System.out.print(brr[i][j] + "  ");
        }
        System.out.println();
    }
    
	}
}

//OR

/*

for(int i=0 ; i<= brr.length-1 ; i++){
    for(int j=0 ;j<=brr[i].length-1 ; j++ ){
        println(brr[i][j])
    }
    System.out.println();
}
*/