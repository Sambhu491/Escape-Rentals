//package com.fullstack.escape_rentals.property.entity;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//@Entity
//@Table(
//        name = "property_amenities",
//        uniqueConstraints = {
//                @UniqueConstraint(
//                        name = "uk_property_amenity",
//                        columnNames = {"property_id", "amenity"}
//                )
//        }
//)
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class PropertyAmenityEntity {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "property_id", nullable = false)
//    private PropertyEntity property;
//
//    @Column(name = "amenity", nullable = false, length = 300)
//    private String amenity;
//}
