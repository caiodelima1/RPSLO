import java.util.Random;
import java.util.Scanner;

public class RPSLO {

    // Rock = 0, Paper = 1, Scissors = 2, Lizzard = 3, Spock = 4
    // Scissors cut Paper
    // Paper covers Rock
    // Rock crushes Lizard
    // Lizard poisons Spock
    // Spock smashes Scissors
    // Scissors decapitate Lizard
    // Lizard eats Paper
    // Paper disproves Spock
    // Spock vaporizes Rock
    // Rock crushes Scissors

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            
        System.out.println("Enter your play: R, P, S, L, O");
        String userInput = sc.nextLine();
        
        int userPlay = -1;

     switch (userInput) {
        
        case "R": userPlay = 0; break;
        case "P": userPlay = 1; break;
        case "S": userPlay = 2; break;
        case "L": userPlay = 3; break;
        case "O": userPlay = 4; break;

     default:
        System.out.println("Invalid Input (valid inputs: R, P, S, L, O)");
        System.exit(0);
        
      }
            String[] names = {"Rock", "Paper", "Scissors", "Lizard", "Spock"};
    
            System.out.println("You choose: " + names[userPlay]);
  
    
            Random generator = new Random();
            int botPlay = generator.nextInt(5); 
        
            System.out.println("Bot choose: " + names[botPlay]);


         switch (userPlay) {
             
            case 0:
               
            if (botPlay == 0){
                  System.out.println("It is a tie!");
               
               }else if(botPlay== 1 || botPlay == 4 ){
                  System.out.println("Bot wins!");

               }else {
                  System.out.println("Player wins!");
                     }
            break;

            case 1:
               
               if (botPlay ==1){
                  System.out.println("It is a tie!");

               
               }else if(botPlay== 2 || botPlay == 3 ){
                  System.out.println("Bot wins!");


               }else {
                  System.out.println("Player wins!");
                     }
            break;

            case 2:
               if (botPlay ==2){
                  System.out.println("It is a tie!");

               
               }else if(botPlay== 0 || botPlay == 4 ){
                  System.out.println("Bot wins!");


               }else {
                  System.out.println(" Player wins!");
                     }
            break;

            case 3:
               if (botPlay ==3){
                  System.out.println("It is a tie!");

               
               }else if(botPlay== 0 || botPlay == 2 ){
                  System.out.println("Bot wins!");

               }else {
                  System.out.println(" Player wins!");
                     }
            break;

            case 4:
               if (botPlay ==4){ 
                  System.out.println("It is a tie!");

               
               }else if(botPlay== 1 || botPlay == 3 ){
                  System.out.println("Bot wins!");


               }else {
                  System.out.println(" Player wins!");
                     }
            break;

               
             default:
                 
         }

    sc.close();

         } 
       }
