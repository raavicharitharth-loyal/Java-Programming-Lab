package Basic;
import java.util.Scanner;
public class StudentMarksAndGrade {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the marks of the first subject:");
		int m1=sc.nextInt();
		System.out.println("enter the marks of the secound subject:");
		int m2=sc.nextInt();
		System.out.println("enter the marks of the third subject:");
		int m3=sc.nextInt();
		System.out.println("enter the marks of the fourth subject:");
		int m4=sc.nextInt();
		System.out.println("enter the marks of the fifth subject:");
		int m5=sc.nextInt();
		int total=(m1+m2+m3+m4+m5);
		int per=total/5;
		if(per>=90&&per<=100)
		System.out.println("grade A");
		else if(per>=80&&per<=90)
		System.out.println("grade B");
		else if(per>=70&&per<=80)
		System.out.println("grade C");
		else if(per>=60&&per<=70)
		System.out.println("grade D");
		else if(per>=50&&per<=60)
		System.out.println("grade e");
		else
		System.out.println("fail");
		sc.close();
		
		
		
		
		
		
	}
	
	
	
	

}
