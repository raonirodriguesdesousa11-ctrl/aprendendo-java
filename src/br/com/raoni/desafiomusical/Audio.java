package br.com.raoni.desafiomusical;

public class Audio {
    private int minutes;
    private String category;
    private int likes;
    private String title;
    private int numerOfReproductions;

    public int getMinutes(){
        return minutes;
    }
    public String getCategory(){
        return category;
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

    public void setMinutes(int minutes){
        this.minutes = minutes;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public void setTitle(String title){
        this.title = title;
    }


    public void curtir(){
        likes++;
    }

}
