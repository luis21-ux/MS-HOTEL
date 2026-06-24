package com.mx.habitaciones.dominio;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "MS_HABITACIONES_DB")
@Data
public class Habitaciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "NUMERO_HABITACION")
    private Integer id;

    @Enumerated(EnumType.STRING)
    private Tipo tipo;

    private Double precioNoche;
    private Integer capacidad;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    private Integer piso;
    private String descripcion;

    @PrePersist
    public void prePersist() {
        this.estado = Estado.DISPONIBLE;

        if (this.tipo == Tipo.SIMPLE) {
            this.capacidad = 2;
            this.precioNoche = 500.0;
            this.descripcion = "- Una habitación.\n"
                             + "- Un baño completo.\n"
                             + "- Dos camas individuales";
        } else if (this.tipo == Tipo.DOBLE) {
            this.capacidad = 4;
            this.precioNoche = 950.0;
            this.descripcion = "- Dos habitaciones.\n"
                             + "- Un baño completo.\n"
                             + "- Cuatro camas individuales";
        } else if (this.tipo == Tipo.SUITE) {
            this.capacidad = 6;
            this.precioNoche = 1500.0;
            this.descripcion = "- Tres habitaciones.\n"
                             + "- Dos baños completos.\n"
                             + "- Un medio baño.\n"
                             + "- Seis camas individuales.\n"
                             + "- Una sala";
        }
    }
}

