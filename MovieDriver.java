import java.util.Scanner;

public class MovieDriver {
	public static void main(String[] args) {
		
		//Create scanner
		Scanner keyboard = new Scanner(System.in);
		//Create movie object
		Movie movie1 = new Movie();
		
		//Prompt the user and ask for input
		System.out.println("Enter the name of a movie");
		movie1.setTitle(keyboard.nextLine());
		System.out.println("Enter the rating of the movie");
		movie1.setRating(keyboard.nextLine());
		System.out.println("Enter the number of tickets sold for this movie");
		movie1.setSoldTickets(keyboard.nextInt());
		
		//Display results into the console
		System.out.println(movie1.toString());
		
		keyboard.close();
		System.out.println("Goodbye");
	}
}
