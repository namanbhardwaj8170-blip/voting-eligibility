import java.util.*;

public class Solutions {
    public static boolean isEligible(int  age){
        System.out.println("Your Result is: ");
        if(age>=18){
            return true;
        }
        else{
            return false;
        }
    }
    
	public static  void main (String[] args) {
	    System.out.println("Enter Your Age: ");
	    Scanner sc = new Scanner(System.in);
	    int age = sc.nextInt();
		System.out.println(isEligible(age));
	}
}