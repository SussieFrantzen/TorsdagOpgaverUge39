//4.e Create a client class, Main with a main method.
// (You will use this class to test the GameMenu class).
import java.util.ArrayList;

	public class Main{
			public static void main(String[] args){

			//4.f In the main method create an ArrayList<String> called actions. Don't forget to
			// import the ArrayList class. Add the following String values to the actions list:
			ArrayList<String>actions = new ArrayList<>();
			actions.add ("Start game");
			actions.add ("Resume game");
			actions.add ("Pause game");
			actions.add ("End game");



				// System.out.print(actions.get(2)); // expected output: "Pause game" test til at se om der er noget i arrayet

				GameMenu menu = new GameMenu(actions);
				// 4.g Still in the main method, instantiate theGameMenu 
				//class with the actions list as an argument to the constructor.


				//4.i From the main method in Main test the displayMenu()
				// method by calling it on the GameMenu instance created in step 4.g.
				menu.displayMenu();


				// 5.d In the main method of the Main class, call the promptUser() 
				// method on the GameMenu instance you instantiated in 4.g, saving the return value in a variable.
				// String userChoice = getAction();

				String choice = menu.promptUser();
				

				//5.g In step 5.d you created a variable called userChoice with the type String. 
				//Convert the value to an int before using it as an argument in a call to the doAction() method.

				int choiceMenuNumber = Integer.parseInt(choice);


				//5.e Create a new method in the Main class for printing the message that corresponds to the action the user has chosen.
				// The method should have this signature: public static void doAction(int action).


				doAction(choiceMenuNumber); // kalder funktionen 

			}
					public static void doAction(int actions){

						//5.f In the body of the doAction() method, write a switch-case with a case for each of the 4 options added in step

						//5.f. In each case block you will print a message that corresponds to the user's choice:

							// 1: "Starting the game now"
							// 2: "Fetching previously saved game data"
							// 3: "Game paused"
							// 4: "Ending game"
						
								switch(actions){
								case 0:
								System.out.println("Starting the game now");
								break;

								case 1:
								System.out.println("Fetching previously saved game data");
								break;

								case 2:
								System.out.println("Game paused");
								break;

								case 3:
								System.out.println("Ending game");
								break;

								default:
								System.out.println("Please use a number from 0-3");
								break;

						}

			}

}	
		