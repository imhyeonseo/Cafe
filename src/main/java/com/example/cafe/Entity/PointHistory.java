package com.example.cafe.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Table(name = "`Point_History`")
public class PointHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "point_id")
    private Long pointHistoryId;

    @ManyToOne
    @JoinColumn(name = "Cus_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "Order_id")
    private Orders order;

    @Column(name = "amount")
    private int amount;

    @Enumerated(EnumType.STRING)
    private PointHistoryType type;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
