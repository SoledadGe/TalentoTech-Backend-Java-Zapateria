package com.talentotech.zapateria.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "zapato")
public class Zapato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "No debe estar vacío el nombre")
    @Size(max = 200, message = "No debe superar los 200 caracteres el nombre")
    @Column(name = "nombre", nullable = false, length = 200)
    private String nombre;

    @NotNull(message = "No debe estar vacío el precio")
    @Positive(message = "No debe ser menor a cero el precio")
    @Column(name = "precio", nullable = false)
    private Double precio;

    @NotNull(message = "No debe estar vacío el stock")
    @PositiveOrZero(message = "No debe ser negativo el stock")
    @Column(name = "stock", nullable = false)
    private Integer stock;
}
