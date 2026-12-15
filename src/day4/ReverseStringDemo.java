package day4;

public class ReverseStringDemo {
public static void main(String[] args) {
	String s="helllllllo";
	
	char[] ch=s.toCharArray();
	
	int left=0; int right=ch.length-1;
	while(left<right) {
		char temp=ch[left];
		ch[left]=ch[right];
		ch[right]=temp;
		
		left++;
		right--;
	}
	
	String rev=new String(ch);
	System.out.println(rev);
	
	
	
	
	/*for(int i=s.length()-1;i>=0;i--) {
		res+=s.charAt(i);
	}
	System.out.println(res); */
	
	
}
}
