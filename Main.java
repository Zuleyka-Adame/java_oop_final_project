/******************************************************************************

The Digital Library
//we can come up with a cuter name idk
//The Little Library?
//The Pocket Library?

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		
	//make library
	Library library = new Library();

	//books
	library.addBook(new Ebook("The Metamorphosis", "Franz Kafka", 0.8));
	library.addBook(new PrintedBook("The 48 Laws of Power", "Robert Greene", true));
	library.addBook(new Ebook("Warriors: Into the Wild", "Erin Hunter", 21.2));
	library.addBook(new PrintedBook("Johnny Got His Gun", "Dalton Trumbo", false));
	library.addBook(new Ebook("Animal Farm", "George Orwell", 0.9));
	library.addBook(new PrintedBook("Pride and Prejudice", "Jane Austen", true));
	library.addBook(new Ebook("We Were Liars", "E. Lockhart", 24.3));
	library.addBook(new PrintedBook("Red Dragon", "Thomas Harris", false ));

	//menu
	LibraryMenu menu = new LibraryMenu(library);


	//initialize it
	menu.displayMenu();
	}
}