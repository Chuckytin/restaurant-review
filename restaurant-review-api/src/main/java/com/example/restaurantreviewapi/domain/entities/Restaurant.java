package com.example.restaurantreviewapi.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.GeoPointField;
import org.springframework.data.elasticsearch.core.geo.GeoPoint;

import java.util.ArrayList;
import java.util.List;

@Document(indexName = "restaurants") // restaurants es el índice (equivalente a una tabla)
@Data // No hay relaciones bidireccionales
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Restaurant {

    @Id // @Id se usa para mapear el _id interno de Elasticsearch
    private String id;

    @Field(type = FieldType.Text)
    private String name;

    @Field(type = FieldType.Text)
    private String cuisineType;

    @Field(type = FieldType.Keyword)
    private String contactInformation;

    @Field(type = FieldType.Float)
    private Float averageRating;

    @GeoPointField // Búsqueda por ubicación
    private GeoPoint geoLocation;

    @Field(type = FieldType.Nested) // Nested para mantener las relaciones de Address
    private Address address;

    @Field(type = FieldType.Nested) // Nested para mantener las relaciones de los días del a semana
    private OperatingHours operatingHours;

    @Field(type = FieldType.Nested) // Nested para mantener las relaciones de Photo
    private List<Photo> photos = new ArrayList<>();

    @Field(type = FieldType.Nested) // Nested para mantener las relaciones de Review
    private List<Review> reviews = new ArrayList<>();

    @Field(type = FieldType.Nested) // Nested para mantener las relaciones de User
    private User createdBy;

}
