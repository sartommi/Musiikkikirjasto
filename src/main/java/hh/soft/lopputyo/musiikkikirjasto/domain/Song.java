package hh.soft.lopputyo.musiikkikirjasto.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne
    @JoinColumn(name = "artistid")
    private Artist artist;

    @Column(name = "release_year")
    private int releaseYear;

    private String comment;

    private String commentAuthor;

    @ManyToOne
    @JoinColumn(name = "genreid")
    private Genre genre;

    public Song() {
    }

    public Song(String title, Artist artist, int releaseYear, String comment, String commentAuthor, Genre genre) {
        this.title = title;
        this.artist = artist;
        this.releaseYear = releaseYear;
        this.comment = comment;
        this.commentAuthor = commentAuthor;
        this.genre = genre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getCommentAuthor() {
        return commentAuthor;
    }

    public void setCommentAuthor(String commentAuthor) {
        this.commentAuthor = commentAuthor;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Song [title=" + title + ", artist=" + artist + ", releaseYear=" + releaseYear
                + ", comment=" + comment + ", commentAuthor=" + commentAuthor + ", genre="
                + (genre != null ? genre.getName() : "-") + "]";
    }
}