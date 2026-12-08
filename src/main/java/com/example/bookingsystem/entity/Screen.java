package com.example.bookingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "screen")
@Getter
@Setter
@NoArgsConstructor
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "screen_id")
    private Long screenId;

    @Column(name = "screen_name")
    private String screenName;

    @Column(name = "total_seats")
    private Integer totalSeats;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venue_id",nullable = false)
    private Venue venue;

    @OneToMany(mappedBy = "screen",cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Show> shows;

    @OneToMany(mappedBy = "screen", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Seat> seats;

//    Reason: Screens can have multiple seats and multiple shows. Avoid automatically deleting show history when a screen is deleted.
}
