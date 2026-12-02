package Pattern_Printing;

public class A_B_C_pattern {
    	public static void main(String[] args) {
		int  n =4;
		for(int r=1 ; r<=n ;r++){
		    for(int c=1 ; c<=n-r ; c++){
		        System.out.print("  ");
		    }
		    for(int c=1 ; c<=r ; c++){
		        int a =c;
		        int b= 'A'-1;
		        int k= a+b ;
		        char finalAns =(char)k;
		        System.out.print(finalAns+ " ");
		    } 
		    char s=(char)(r + 'A'-2);
		    for(int c=1 ; c<=r-1 ; c++){
		        System.out.print(s + " ");
		        s--;
		    }
		    System.out.println( );
		}
	}
}
