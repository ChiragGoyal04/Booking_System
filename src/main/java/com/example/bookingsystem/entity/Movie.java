package com.example.bookingsystem.entity;

import com.example.bookingsystem.enums.MovieStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "movie")
@Getter
@Setter
@NoArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private Long movieId;

    private String title;

    private String description;

    //in minutes
    private Long duration;

    private String language;

    private String genre;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "movie_status")
    @Enumerated(EnumType.STRING)
    private MovieStatus movieStatus;

    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "movie")
    private List<Show> shows;
}
