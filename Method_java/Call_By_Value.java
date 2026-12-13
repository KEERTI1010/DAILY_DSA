package Method_java;

public class Call_By_Value {
        static void add(int sum ){
        System.out.println("Inside main " + sum);
        sum = sum + 10 ;
        System.out.println("Insidde add " + sum);
    }
    
	public static void main(String[] args) {
    int sum = 5;
    System.out.println("Inside main " + sum);
    add(sum);
    System.out.println("Inside main  " + sum);
	}
}


/*

inside main : 5
inside add : 5
inside addd : 15
inside main : 5

*/