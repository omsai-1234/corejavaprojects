package project1;

public class ArithmaticTest {
void add(int a,int b) {
		int c=a+b;
		System.out.println("Addition="+c);
	}
int sub(int a,int b) {
	int c=a-b;
	//System.out.println(c);
	return c;
	
}
public static void main(String[]arg) {
	ArithmaticTest a1=new ArithmaticTest();
	a1.add(10, 20);
	int c=a1.sub(10, 5);
	System.out.println(c);
	
}
}
