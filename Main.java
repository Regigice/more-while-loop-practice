import java.util.Scanner;
public class Main {

    //while loop = repeat some code forever
    //             while some condition remains true
    //             if the condition is no longer true then we skip through while loop and go through the program



    public static void main(String[] args){

     Scanner scanner = new Scanner(System.in);

       int number = 0;

       while(number<1 || number>10){
           System.out.println("enter a number between 1-10");
           number = scanner.nextInt();
       }


       System.out.println("you picked: " + number);
     scanner.close();



    }
}
