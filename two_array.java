import java.util.*;
public class two_array{
          public static void main(String args []){
              Scanner sc= new Scanner (System.in);
              System.out.printf("enter the size");
              int size =sc.nextInt();
              System.out.println("enter the sizec");
              int sizec =sc.nextInt();
           int [][]n = new int[size][sizec];

           System.out.print("enter the element");
                    for(int i=0;i<size;i++){
                              for (int j=0;j<sizec;j++){
                                        n[i][j]=sc.nextInt();
                              }
                    }
                                System.out.println("2d array is ");
                                for (int i=0;i<size;i++){
                                          for (int j=0;j<sizec;j++){
                                                    System.out.print(n[i][j]+" ");
          
                                        }
                                        System.out.println();
                              }
                                        }
                              }


                             
                              


          


                    

          
