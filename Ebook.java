public class Ebook extends Book {
   private double fileSize;
   
   public Ebook(String title, String author, double fileSize) {
    super(title, author);
    this.fileSize = fileSize;
   }
   
   public double getFileSize(){
    return fileSize;
   }

   @Override 
   public String getFormat(){
      return "EBook";
   }
}
