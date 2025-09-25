//4.e Create a client class, Main with a main method.
// (You will use this class to test the GameMenu class).

public class Main{
	public void main(String[]args){

//4.f In the main method create an ArrayList<String> called actions. Don't forget to
// import the ArrayList class. Add the following String values to the actions list:
GameMenu actions = new GameMenu(ArrayList<>());
actions.addActions ("Start game");
actions.addActions ("Resume game");
actions.addActions ("Pause game");
actions.addActions ("End game");


System.out.print(actions.get(2)) // expected output: "Pause game"

int theGameMenu;
// 4.g Still in the main method, instantiate theGameMenu 
//class with the actions list as an argument to the constructor.


//4.i From the main method in Main test the displayMenu()
// method by calling it on the GameMenu instance created in step 4.g.
displayMenu();
	}
	
}