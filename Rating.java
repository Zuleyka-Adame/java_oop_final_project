public class Rating {
    
    //stores score
    private int score;

    //constructor
    public Rating(int score){
       setScore(score);
    }
    
    //set rating
    public void setScore(int score){
        if (score >=1 && score <= 5){
            this.score = score;
        }
        else{
            this.score = 0;
        } 
    }
    
    //gets rating
    public int getScore(){
        return score;
    }

    
}
