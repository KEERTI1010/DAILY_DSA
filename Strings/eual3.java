package Strings;

public class eual3 {
    	public static void main(String[] args) {
    String str = "KkS";
    String name = "KKS";
    System.out.println(str.equals(name));
    System.out.println(str.equalsIgnoreCase(name));
	}
}


/*

false 
true

*/

/*

	public static void main(String[] args) {
    String str = "KKS";
    String name = "KKS";
    System.out.println(str.equals(name));
    System.out.println(str.equalsIgnoreCase(name));
	}

output:
truetrue

*/

/*

	public static void main(String[] args) {
    String str = "AKS";
    String name = "KKS";
    System.out.println(str.equals(name));
    System.out.println(str.equalsIgnoreCase(name));
	}


output:

false
false

*/


/*

import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
    String str = "AKS";
    String name = "AkS";
    System.out.println(str.equals(name));
    System.out.println(str.equalsIgnoreCase(name));
	}
}

output:
false
true

*/

