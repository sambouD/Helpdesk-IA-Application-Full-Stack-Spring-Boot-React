package com.codewithsamboudouc.backendhelpdeskai.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


import java.time.LocalDateTime;


@Getter // permet de génèrer les getters pour tous les champs
@Setter // permet de génèrer les setters
@NoArgsConstructor // permet de génèrer un constructeur vide
@AllArgsConstructor // permet de génèrer un constructeur avec tous les champs
@Builder // permet de créer un objet de façon plus lisible pour la classe "service"
@Entity
@Table(name = "tickets")
public class TicketEntity {

    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String description;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    private LocalDateTime closeAt;

    @ManyToOne
    @JoinColumn(name = "created_by_id", nullable = false)
    private UserEntity createdBy;

    @ManyToOne
    @JoinColumn (name = "assigned_to_id")
    private UserEntity assignedTo;

    @Enumerated(EnumType.STRING)
    private TicketStatus ticketStatus;

    @Enumerated(EnumType.STRING)
    private TicketPriority ticketPriority;




}
