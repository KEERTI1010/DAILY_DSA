package Method_java;

public class Parameter {
        
    static void Two_multi(){
        for(int n=1 ; n<=10 ; n++){
            int ans = 2*n;
            System.out.println( ans );
        }
    }
    
    static void Sum(int x, int y){
        System.out.println(x+y);
    }
	public static void main(String[] args) {
	    Sum(140,3);
		System.out.println("Hello..");
		Two_multi();
		System.out.println("Byee..");
	}
}
