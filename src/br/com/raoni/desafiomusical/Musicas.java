package br.com.raoni.desafiomusical;

public class Musicas extends Audio {
    private String artist;
    private String album;
    private String genre;

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public double getClassification() {
        if (getNumerOfReproductions() >= 1000){
            return 10;
        } else if (this.getNumerOfReproductions() <= 99 && this.getNumerOfReproductions() >=90) {
            return 9;
        } else {
            return 0;
        }
    }
}
