//4. Treasure Chest Attempts
//
//Concepts: Loop, if-else, break statement
//
//A treasure chest has a fixed unlock code. Assume the correct unlock code is 4321.
//
//The user gets only 3 chances to enter the correct code. If the user enters the correct code in any attempt, print:
//
//Chest Opened
//
//If the user enters the wrong code in all 3 attempts, print:
//
//Chest Locked
//
//Write a Java program using a loop and control statements.
//
//Example 1:
//
//Input:
//        1111
//        2222
//        4321
//
//Output:
//Chest Opened
//
//Example 2:
//
//Input:
//        1111
//        2222
//        3333
//
//Output:
//Chest Locked


import java.util.Scanner;

public class problem_solving_1 {
    public static void main(String[] args) {
        int attempts = 3;
        Scanner sc = new Scanner(System.in);
        int c = 0;
        String correct_lock_code = "4321";
        System.out.println("Enter the password to open the chest: ");
        for(int i = 0; i < attempts; i++) {

            String password = sc.nextLine();
            if(password.equals(correct_lock_code)){
                System.out.println("chest opened");
            }else{
                c++;
                continue;
            }

        }

        if(c == 3){
            System.out.println("chest closed");
        }


    }
}
