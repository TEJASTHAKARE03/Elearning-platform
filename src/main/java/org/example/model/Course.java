package org.example.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.*;
@Data
@NoArgsConstructor
@Entity
@Table(name="Course_tbl")
public class Course {
    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    private String description;

    @ManyToMany
    @JoinTable(
        name = "authors_courses",
        joinColumns = @JoinColumn(name = "course_id"),
        inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private List<Author> authors;
    @OneToMany(mappedBy = "course")
    private List<Section>section;
}