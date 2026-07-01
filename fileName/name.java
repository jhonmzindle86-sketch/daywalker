package fileName;

import java.util.Scanner;

public class name {
    public static void main (String[]args){

        Scanner scanner = new Scanner(System.in);
       String name = scanner.nextLine();

       if (name.isEmpty()){
        System.out.print("please enter your name");
        name = scanner.nextLine();
       }

       System.out.print ("your name is " + name);



       scanner.close();
    }
    
}
