package org.example.urlwriter.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Entity
@Table(name = "links") // Nazwa tabeli w obu serwisach!
@Getter @Setter
public class Link {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String longUrl;

    @Column(unique = true)
    private String shortCode;

    private Instant expiryDate;
}