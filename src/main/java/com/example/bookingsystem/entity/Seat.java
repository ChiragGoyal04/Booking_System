package com.example.bookingsystem.entity;

import com.example.bookingsystem.enums.RowLabel;
import com.example.bookingsystem.enums.SeatCategory;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "seat",uniqueConstraints = {
        @UniqueConstraint(
                columnNames = {"screen_id", "row_label", "seat_number"}
        )
})
@Getter
@Setter
@NoArgsConstructor
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_id")
    private Long seatId;

    @Column(name = "row_label")
    @Enumerated(EnumType.STRING)
    private RowLabel rowLabel;

    @Column(name = "seat_number")
    private Integer seatNumber;

    @Column(name = "seat_category")
    @Enumerated(EnumType.STRING)
    private SeatCategory seatCategory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "screen_id",nullable = false)
    private Screen screen;

//    Reason: A physical seat can have show-seat records across many shows. Deleting a seat should not delete historical show-seat records.
    @OneToMany(mappedBy = "seat")
    private List<ShowSeat> seats;
}
