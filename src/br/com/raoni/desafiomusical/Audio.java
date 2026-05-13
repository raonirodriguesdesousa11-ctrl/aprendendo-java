package br.com.raoni.desafiomusical;

public class Audio {
    private int minutes;
    private int likes;
    private String title;
    private int numerOfReproductions;
    private double classification;

    public int getMinutes(){
        return minutes;
    }
    public int getLikes(){
        return likes;
    }
    public String getTitle(){
        return title;
    }
    public int getNumerOfReproductions(){
        return numerOfReproductions;
    }
    public double getClassification(){
        return classification;
    }

    public void setMinutes(int minutes){
        this.minutes = minutes;
    }
    public void setTitle(String title){
        this.title = title;
    }


    public void curtir(){
        likes++;
    }
    public void reproduce(){
        numerOfReproductions++;
    }
}
