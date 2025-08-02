package new_project;
import java .util.*;
public class calender {

	public static void main (String args[]) {
		Calendar c = Calendar.getInstance();
		Date d = c.getTime();
		c.set(2023,c.SEPTEMBER,13);
		
	   int year =c.getWeekYear();
	   System.out.println(year);
	   int h = c.getFirstDayOfWeek();
	   System.out.println(h);
	   System.out.println(c.get(Calendar .DAY_OF_WEEK));
	   System.out.println(c.get (Calendar.DAY_OF_WEEK));
	   System.out.println(c.get(Calendar.WEEK_OF_MONTH));
	   System.out.println(c.get(Calendar.DAY_OF_WEEK_IN_MONTH));
	   System.out.println(c.get (Calendar.MINUTE));
	   System.out.println(c.get(Calendar.HOUR));
	   System.out.println(c.get(Calendar.AM_PM));
	   System.out.println(c.get(Calendar.HOUR_OF_DAY));
	   
	   }
}
