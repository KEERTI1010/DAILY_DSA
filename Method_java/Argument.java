package Method_java;

public class Argument {
        static int add(int a , int b ){
        int sum = a+b;
        return sum;
    }
    
    static int add(int a , int b , int c ){
        int ans = a+b+c;
        return ans;
    }
	public static void main(String[] args) {
		int ans1 = add(2,5);
		int ans2 = add(1,2,3);
		System.out.println(ans1);
		System.out.println(ans2);
	}
}



/*
7
6
*/