package com.codewithsamboudouc.backendhelpdeskai.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Getter // permet de génèrer les getters pour tous les champs
@Setter // permet de génèrer les setters
@NoArgsConstructor // permet de génèrer un constructeur vide
@AllArgsConstructor // permet de génèrer un constructeur avec tous les champs
@Builder // permet de créer un objet de façon plus lisible pour la classe "service"
@Entity
@Table(name = "ticket_commentaires")
public class TicketCommentEntity {

    @Id
    @GeneratedValue
    private Long id;
    private String content;
    private boolean internal; //false -> commentaire visible par l’utilisateur / true  -> note interne visible seulement par SUPPORT / MANAGER / ADMIN
    @ManyToOne
    @JoinColumn(name = "ticket_id", nullable = false)
    private TicketEntity ticket;
    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private UserEntity author;
    private LocalDate createdAt;



}
