package day4;
import java.util.Arrays;
import java.util.*;

public class StringDemo {
public static void main(String[] args) {
	String s="Hi";
	
	/* Delimiter Demo
	String s1=String.join("-", "red","blue","green"); //(delimiter, argumnents)
	System.out.println(s1);
	*/
	
	
	/* typecast
	int number=123;
	String s=String.valueOf(number);
	System.out.println(s);
	*/
	
	
	/* return()
	String s="Hi";
	System.out.println(s.repeat(3));  //return HiHiHi
	*/
	
	
	/* toCharArray
	String s1="Hi";
	char[] ch=s1.toCharArray();
	System.out.println(ch);    //returns Hi
	System.out.println(Arrays.toString(ch));   //gives [H,i]
	*/
	
	
	/* isBlank()
	System.out.println(s.isBlank());    //return false
	*/
	
	
	/*
	System.out.println("  ".isEmpty());  //returns false
	System.out.println("".isEmpty());     //returns true  
	*/
	
	
	/*split function 
	String s1="red,blue,green";
	String[] ch=s1.split(",");
	System.out.println(Arrays.toString(ch));
	*/
	
	
	/* replaceAll()
	String s1="1a23sjfk";
	System.out.println(s1.replaceAll("[0-9]",""));  //returns asjfk
	*/
	
	
	/* replace
	String s1="banana";
	System.out.println(s1.replace("a", "o"));   //returns bonono
	*/
	
	
	/* strip()
	String s1="   java      ";
	System.out.println(s1.strip());     //removes leading and trailing spaces
	*/
	
	
	/* trim()
	String s1="   j a va   ";
	System.out.println(s1.trim());      //doestn consider all unicode characters unlike strip()
	*/
	
	
	/* charAt()
	System.out.println(s.charAt(0));   //returns H
	*/
	
	
	/* equalIgnoreCase
	String s1="angelina";
	String s2="ANGELINA";
	System.out.println(s1.equalsIgnoreCase(s2));     //returns true(ignores upper and lower cases and runs equal()
	*/
	
	
}
}
