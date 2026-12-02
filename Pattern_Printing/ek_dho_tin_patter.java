package Pattern_Printing;

public class ek_dho_tin_patter {
    	public static void main(String[] args) {
		int  n =4;
		for(int r=1 ; r<=n ;r++){
		    for(int c=1 ; c<=n-r ; c++){
		        System.out.print(" ");
		    }
		    for(int c=1 ; c<=(2*r-1) ; c++){
		        System.out.print(r );
		    } 
		    System.out.println( );
		}
	}
}



