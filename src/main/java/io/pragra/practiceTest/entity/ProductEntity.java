package io.pragra.practiceTest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class ProductEntity {

    @Id
    private int id;

    private String name;

    private String description;

    @NotNull
    private Double price;


}
