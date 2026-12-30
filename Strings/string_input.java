package Strings;

import java.util.Scanner;

public class string_input {
    	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Print karoo");
		String str = sc.next();
		System.out.println("ANS = " +str);
	}
}


// diff btw next and nextline

/*
print karooo..
hi hello
ANS = hi

*/

/*
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Print karoo");
		String str = sc.nextLine();
		System.out.println("ANS = " +str);
	}
}


output :

print karooo..
hi hello
ANS = hi hello

*/
