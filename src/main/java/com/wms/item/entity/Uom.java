package com.wms.item.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "uoms")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Uom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;   // PCS, BOX, KG

    private String description;
}
