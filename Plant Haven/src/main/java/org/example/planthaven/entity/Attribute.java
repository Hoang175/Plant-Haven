package org.example.planthaven.entity;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.List;

@Entity
@Table(name = "attributes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Attribute {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String type; // text, number, select

    private Boolean required = false;

    @OneToMany(mappedBy = "attribute", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<AttributeValue> values;
}
