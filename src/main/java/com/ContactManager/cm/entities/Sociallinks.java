package com.ContactManager.cm.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.aot.generate.Generated;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sociallinks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String link;
    private String title;

    @ManyToOne
    private Contact contact;

}
