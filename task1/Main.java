//task 1
//1.a Create a class Main with a main method.
public class Main{ 
	public static void main(String[] args){
//1.g In the main method in the Main class, create an instance of 
//the Team class (i.e. instantiate the Team class).

	Team team1 = new Team("Fantastic four");
	Team team2 = new Team("Xmen");
	Team team3 = new Team("Ninja Turtles");
	Team team4 = new Team("Justice League");
	Team team5 = new Team("Avengers");
	Team team6 = new Team("Tokyo mew mew");

// 1.k From the main method, create 5 more Team 
// instances and print them using their toString() method.
	team1.toString();
	team2.toString();
	team3.toString();
	team4.toString();
	team6.toString();

	team1.addPlayer("Mister Fantastic");
	team1.addPlayer("Invisible Woman");
	team1.addPlayer("The Human Torch");
	team1.addPlayer("The Thing");

	team2.addPlayer("Jean");
	team2.addPlayer("Katty");
	team2.addPlayer("NigthCrowler");
	team2.addPlayer("Wolworin");
	team2.addPlayer("Cyclops");
	
	team3.addPlayer("Raffer El");
	team3.addPlayer("Donnatelo");
	team3.addPlayer("Michel Adelow");
	team3.addPlayer("Levnardo");

	team4.addPlayer("Superman");
	team4.addPlayer("Batman");
	team4.addPlayer("Grønnelygte");
	team4.addPlayer("Wonder Women");
	team4.addPlayer("Menneske Jageren");
	team4.addPlayer("Falke pigen");
	team4.addPlayer("The Flash");


	team5.addPlayer("Captain America");
	team5.addPlayer("Black Widow");
	team5.addPlayer("Iron Man");
	team5.addPlayer("Hawkeye");
	team5.addPlayer("Hulk");
	team5.addPlayer("Thor");


	team6.addPlayer("Ichigo");
	team6.addPlayer("Minto");
	team6.addPlayer("Reitasu");
	team6.addPlayer("Purin");
	team6.addPlayer("Zakaru");



	System.out.println(team1);
	System.out.println(team2);
	System.out.println(team3);
	System.out.println(team4);
	System.out.println(team5);
	System.out.println(team6);
	

	}
}