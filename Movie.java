
package com.moviebooking;

public class Movie {

    private int id;
    private String name;
    private String genre;
    private String language;
    private int price;
    private String image;

    public Movie(int id, String name, String genre,
                 String language, int price, String image) {

        this.id = id;
        this.name = name;
        this.genre = genre;
        this.language = language;
        this.price = price;
        this.image = image;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public String getLanguage() {
        return language;
    }

    public int getPrice() {
        return price;
    }

    public String getImage() {
        return image;
    }
}
