package com.booking.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String name;
    private String descrption;
    private String genre;
    private Integer duration;
    private LocalDate releaseDate;
    @Column(name = "language")
    private String language;

    @OneToMany(mappedBy = "movie" ,cascade=CascadeType.ALL , fetch =FetchType.LAZY)
    private List<Show> show;

}
