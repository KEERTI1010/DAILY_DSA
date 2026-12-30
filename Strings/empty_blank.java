package Strings;

public class empty_blank {
    	public static void main(String[] args) {
    String str = "";
    String name = "     AkS    ";
    System.out.println(str.length());
    System.out.println(str.isEmpty());
    System.out.println(str.isBlank());
    System.out.println(name.isBlank());   
    System.out.println(name.length());

    // trim = trims the leading space

    name = name.trim();
    System.out.println(name.length());
	}
}


/*

0
true
true
false
12
3

*/