import java.util.*;
public class one_array
 {
          public static void main(String []args){
                    Scanner sc = new Scanner  (System.in);
                    System.out.println("size");
                    int size =sc.nextInt();
                    int[]n =new int[size];
                    for (int i=0;i<n.length;i++){
                               n[i]=sc.nextInt();

                              }
                               System.out.println("result ");
                               for (int j=0;j<size;j++ ){
                               System.out.printf(j+" ");
                               }

                    
          }
}


