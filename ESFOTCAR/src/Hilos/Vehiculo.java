package Hilos;

import lombok.Getter;
import lombok.Setter;

public class Vehiculo {
    @Getter private final String codigo;
    @Getter @Setter private String marca;
    @Getter @Setter private String modelo;
    @Getter @Setter private double precio;

    public  Vehiculo(String codigo) {
        this.codigo = codigo;
    }

}
