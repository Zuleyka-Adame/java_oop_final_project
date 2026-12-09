public class PrintedBook extends Book {
    private boolean hardcover;

    public PrintedBook(String title, String author, boolean hardcover){
        super(title, author);
        this.hardcover = hardcover;
    }

    public boolean isHardcover(){
        return hardcover;
    }
    
   @Override 
   public String getFormat(){
      return "Printed Book";
   }
}


