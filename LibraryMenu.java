import java.util.Scanner;

public class LibraryMenu {
    
    private Library library;
    private Scanner scanner;

//initialize library
public LibraryMenu(Library library){
    this.library =  library;
 scanner = new Scanner(System.in);
}

//main menu
public void displayMenu(){

    //set initial val to 0
    int choice = 0;

    do{
        System.out.println("\n The Pocket Library");
        System.out.println("1.) View all Books");
        System.out.println("2.) Check out a Book");
        System.out.println("3.) Return a Book");
        System.out.println("4.) Rate a Book");
        System.out.println("5.) Exit");

        System.out.println("Pick an option: ");
        choice = scanner.nextInt();
        //clears line
         scanner.nextLine();

         //swich case
         switch(choice) {

            case 1:
                viewBooks();
                break;

            case 2:
                checkOutBook();
                break;

            case 3:
                returnBook();
                break;

            case 4:
                rateBook();
                break;

            case 5:
                System.out.println("Thank you for using the Pocket Library!");
                break;

            default:
                System.out.println("Invalid option. Pick a valid number"); 

         }
    }
    while (choice != 5);
}
    //display the books
    private void viewBooks(){
        displayBookList();
    }

    //check out a book
    private void checkOutBook(){
        if(library.getBookCount() == 0){
            System.out.println("Currently no books are available. :( )");
            return;
        }

    displayBookList();
    System.out.println("Select Your book (enter book number, or return with 0): ");
    int bookNumber = scanner.nextInt();
    scanner.nextLine();

    if (bookNumber == 0 ){
    return;
    }

//choice out of range
    if (bookNumber < 1 || bookNumber > library.getBookCount()){
        System.out.println("Invalid book number.");
        return;
    }

Book selectedBook = library.getBook(bookNumber - 1);

//borrow book
if(selectedBook.borrow()){
    System.out.println("Book checked out!");
}
else {System.out.println("This book is already borrowed :( ");
    }

}

//return book
private void returnBook(){

    if(library.getBookCount() == 0){
        System.out.println("There are no books in the library :( ");
        return;
    }

    displayBookList();
    System.out.println("Enter the book number you want to return (return with 0): ");
    int bookNumber = scanner.nextInt();
    scanner.nextLine();

    if (bookNumber == 0){
        return;
    }

    if (bookNumber < 1 || bookNumber > library.getBookCount()){
        System.out.println("Invalid book number.");
        return;
    }

    Book selectedBook = library.getBook(bookNumber - 1);

//return book
if(selectedBook.returnBook()){
    System.out.println("Book returned!");
}
else {System.out.println("This book was not borrowed.");
    }
}

//rate book
private void rateBook(){
    if (library.getBookCount()==0 ){
        System.out.println("There are no books to rate. :( ");
        return;
    }

    displayBookList();

    System.out.println("Enter the book number you want to rate (return with 0): ");
    int bookNumber = scanner.nextInt();
    scanner.nextLine();

    if (bookNumber == 0 ){
        return;
    }

    if (bookNumber < 1 ||bookNumber > library.getBookCount()) {
        System.out.println("Invalid book number.");
        return;
    }

    Book selectedBook = library.getBook(bookNumber - 1);

    System.out.println("Enter a rating from 1 to 5 stars: ");
    int score = scanner.nextInt();
    scanner.nextLine();

    if (score >= 1 && score <= 5) {
        selectedBook.addRating(score);
        System.out.println("Rating saved!");

        displayBookList();
    }
    else {
        System.out.println("Please enter a rating between 1 and 5.");
    }
}

//display books
private void displayBookList(){
    System.out.println("---Book Collection---");

for (int i= 0;i<library.getBookCount();i++){
    Book book = library.getBook(i);

    System.out.println("\n" + (i+1) + ". "+ book.getTitle());
    System.out.println("Author: "+book.getAuthor());
    System.out.println("Format: " + book.getFormat());
    //File Size or Hardcover
    if (book instanceof Ebook){
      
        Ebook ebook = (Ebook) book;
        System.out.println("File Size : " + ebook.getFileSize());
    }
    else if (book instanceof PrintedBook) {
        PrintedBook printed = (PrintedBook) book;
        
        if (printed.isHardcover()) {
            System.out.println("Cover: Hardcover");
        }
        else {
            System.out.println("Cover: Paperback");
        }
    }
    //availability
    if( book.isAvailable()){
        System.out.println("Status: Available");
    } else {
        System.out.println("Status: Borrowed");
            }
    
    //rating
if (book.getRating() == 0) {
    System.out.println("Rating: Not rated yet");
} else {
    System.out.println("Rating: " + book.getRating() + "/5 stars");
}
        }
    }
}