//task 1
//1.a Create a class Main with a main method.
public class Main{ 
	public static void main(String[] args){
//1.g In the main method in the Main class, create an instance of 
//the Team class (i.e. instantiate the Team class).

	Team team1 = new Team("PowerPuf");
	Team team2 = new Team("Xmen");
	Team team3 = new Team("Ninja Turtles");
	Team team4 = new Team("Power Rangers");
	Team team5 = new Team("Nødde Patroljen");
	Team team6 = new Team("Tokyo mew mew");

// 1.k From the main method, create 5 more Team 
// instances and print them using their toString() method.
	team1.toString();
	team2.toString();
	team3.toString();
	team4.toString();
	team6.toString();

	team1.addPlayer("Blomst");
	team1.addPlayer("Belis");
	team1.addPlayer("Bobble");

	team2.addPlayer("Jean");
	team2.addPlayer("Katty");
	team2.addPlayer("NigthCrowler");
	team2.addPlayer("Wolworin");
	team2.addPlayer("Cyblos");
	
	team3.addPlayer("Raffer El");
	team3.addPlayer("Donnatelo");
	team3.addPlayer("Michel Adelow");
	team3.addPlayer("Levnardo");

	team4.addPlayer("Red");
	team4.addPlayer("Pink");
	team4.addPlayer("Black");
	team4.addPlayer("White");

	team5.addPlayer("Dipsi");
	team5.addPlayer("Chip");
	team5.addPlayer("Chap");
	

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