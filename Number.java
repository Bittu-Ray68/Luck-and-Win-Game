import java.util.Scanner;

public class Number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int k=1;
        int ranNum = (int)( Math.random() * 100) +1;
        System.out.println(ranNum);

        System.out.println("Welcome to Get luck Win Game. \nWe hope , you will enjoy this Game");
        System.out.println("Instruction : \n 1) You have three attempt for play the Game.\n 2) Your work is guess a number. \n 3) If your guesses number match with the system. \n 4) you will going to win the game.");

        System.out.println("-------------------Game Started----------------------");
        System.out.print("Type a number from 1 to 100 : ");
        int userNumber = sc.nextInt();

        while (k <= 3) {
            System.out.println("Attempt : "+k);
            if (userNumber > 100 || userNumber < 1){
                System.out.println("Invalid Input");
                break;
            }else if(ranNum != userNumber){
                if(userNumber > ranNum){
                    System.out.print("Guess less than "+userNumber+" : ");
                    userNumber = sc.nextInt();
                    k++;
                }
                else{
                    System.out.print("Guess greater than "+userNumber+" : ");
                    userNumber = sc.nextInt();
                    k++;
                }
            }
            else{
                System.out.println("Congratulation , You win the game.");
                break;
            }
            
        }

        sc.close();
    }
}
