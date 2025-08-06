import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
public class login {
          public static void main(String args[]){
                    Scanner sc = new Scanner (System.in);
                    int intime =sc.nextInt();
                    int outTime =sc.nextInt();
                    int logout=sc.nextInt();
                    int login=sc.nextInt();

                    int persontime=sc.nextInt();

                    LocalTime  r =LocalTime.of(intime,outTime);
                    LocalTime y=LocalTime.of(logout,login );
                    LocalTime u =LocalTime.now();
                    System.out.println(r);
                    System.out.println(u);
                    System.out.println(y);
                    if ( intime.isBefore(y) || intime.isAfter(y) ){
                              System.out.println("late");
                    }else{
                              System.out.println("intime");
                    }
                  

          }
}
