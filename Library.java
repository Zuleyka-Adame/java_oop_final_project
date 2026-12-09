import java.util.ArrayList;

public class Library {
    

    //store books
    private ArrayList<Book> books;

    //initialize
    public Library(){
        books = new ArrayList<Book>();
    }

    //add book to library
    public void addBook(Book book){
        books.add(book);
    }

    //get book via index number
    public Book getBook(int index){
        return books.get(index);
    }

    //get total number of books
    public int getBookCount(){
        return books.size();
    }
}


