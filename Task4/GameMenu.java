//Task 4. and Task 5: Add user interaction
 //Textbased menu for a game
//In this program the user is presented with a list of actions to choose from. There 
//will be two classes. The class GameMenu represents the menu and the other class Main 
//instantiates and uses the menu.
import java.util.ArrayList;
import java.util.Scanner;

//4.a Create an entity class called GameMenu.
public class GameMenu{
	
//4.b Add a private instance variable actions with 
	// the type ArrayList<String> to the class.
private ArrayList<String> actions;

// 4.c Add a constructor with a parameter of the type ArrayList to the constructor.
// This is so that objects of the GameMenu class can be instantiated 
// with a list of actions.(shown in step 4.f)

	

	public GameMenu(ArrayList<String> actions){

	//4.d In the GameMenu contructor, assign the list received
	// as an argument to the instance variable actions.	
		this. actions = actions;

	}

	//4.h In the GameMenu class add a method displayMenu() 
	//that prints out the elements of the actions attribute.

	public void displayMenu(){
	System.out.println();
	for (String action : actions){
		System.out.println(action);
			}
		}

	//5.a Create a method in the GameMenu class promptUser() 
	//that prints the sentence "Type a number to choose an action" and then prints each elements in the actions attribute.

	public String promptUser() {
		System.out.println("Indtast et tal for at vælge en handling 0-3");
		//5.b Next, in the promptUser() method, create a new Scanner object. 
		// Declare a variable String choice and assign it the user's input. (Similar to what you did in step 2.c and 2.d).

		Scanner scan = new Scanner(System.in); // scanner are created.
		String choice = scan.nextLine();

		//5.c The method promptUser() should return the user's input. (If the method has void as return type, 
		//change that to the return type String). Then return the choice variable you declared in step 5.b

		return choice;  

		
	}

}
