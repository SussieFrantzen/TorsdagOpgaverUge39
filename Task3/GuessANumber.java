import java.util.Random;
import java.util.Scanner;  

public class GuessANumber {
    private static int rnd_number;
	
    public static void main(String[] args) {
        // pick a random number
        Random random = new Random();
        rnd_number = random.nextInt(100) + 1;
        System.out.println( "I'm thinking of a number between 1 and 100 (including both).");
	System.out.println( "Can you guess what it is?...");
        makeAGuess();
    }


    private static void makeAGuess(){
	// Create a Scanner object  
     	 Scanner scanner = new Scanner(System.in);

        // use hasNextDouble to check if input is numeric, 
            // if so...
           

         if(scanner.hasNextDouble()){
            double userGuessCheek = scanner.nextDouble();
            int userInput = (int) userGuessCheek;
             System.out.println("You guess on "+ userInput);  // Read user input
              

            if(userGuessCheek != userInput){
            System.out.println("NUMBER PLEASE !!");
            makeAGuess(); // try again           
            return;
            }
        

        // Let the user try again by calling this method recursively

        // Compare it with the random number
        // Let the user know the result of the comparison
          if(userInput == rnd_number ){
            System.out.println("Correct");
             } // Help the user by revealing wether the guess was lower or higher than the target number
            else if(userInput < rnd_number){
            System.out.println("Too low, try again " + rnd_number);
            makeAGuess();
            } else {
                System.out.println("Too high, try again");
                makeAGuess();
            }
        
        } else {  // if input was not numeric show an error message and call this method recursively
            System.out.println("Please input a number");
            scanner.next();
            makeAGuess();
        }
    }

        
      
    }
