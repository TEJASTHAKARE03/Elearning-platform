package org.example.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.*;

@Data
@NoArgsConstructor
@Entity
@Table(name="AUTHOR X_TBL")
public class Author {
@Id
@GeneratedValue
        /*(
     strategy= GenerationType.TABLE,
        generator = "author_id_generator"
)*/

    private Integer id;
    @Column(
            name="f_name"
    )

    private String firstName;
    private String lastName;
    @Column(
            unique = true,
            nullable=false
    )
    private String email;
    private int age;

    @Column(
            updatable = false,
            nullable = false
    )
private LocalDateTime createdAt;
    @Column(
            insertable = false
    )
private LocalDateTime lastModified;
    @ManyToMany(mappedBy = "authors")
    private List <Course>courses;
}
