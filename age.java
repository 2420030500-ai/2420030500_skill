import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
public class age {
          public static void main(String args[]){
                    Scanner sc = new Scanner (System.in);
                     int age = sc.nextInt();
                     int year=sc.nextInt();
                     int days=sc.nextInt();
                     int month = sc.nextInt();
                    LocalDate date = LocalDate.of (year,month,days);
                    LocalDate f = LocalDate.now();
                    System.out.println("date:"+date);
                    System.out.println("my age:"+age);
                    System.out.println("current date :"+f);


          }
}