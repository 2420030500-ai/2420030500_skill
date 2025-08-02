package new_project;
import java.util.*; 
public class Date_example {

	public static void main(String args[]) {
		
		Scanner c = new Scanner (System.in) ;
		Date d = new Date ();
		System.out.println(d);
		int month= d.getMonth();
		System.out.println(month);
		int year = d.getYear();
		System.out.println(year);
		}
	}
	
}
