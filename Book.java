
public abstract class Book {
    
    //Book info
    private String title;
    private String author;
    private boolean available;
    private Rating rating;

    
    //initialize 
    public Book(String title, String author){
this.title = title;
this.author = author;
this.available = true;
this.rating = null;
    }
    
    //book title
    public String getTitle(){
        return title;
    }

    //author
    public String getAuthor(){
        return author;
    }
    
    //check book format
    public abstract String getFormat();

    //check availability
    public boolean isAvailable(){
        return available;
    }

    //borrow book
    public boolean borrow(){
        if (available){
            available = false;
            return true;
        }
        else{
        return false;
        }

    //return book
    }public boolean returnBook(){
        if(!available){
            available = true;
            return true;
        }
        else{
            return false;
        }
    }
    //rate
    public void addRating(int score){
        if (score >= 1 && score <= 5){
            rating = new Rating(score);
        }
    }

    //retirieve rating
    public int getRating(){
        if (rating==null){
            return 0;
        }
        else{
            return rating.getScore();
        }
    }
}


