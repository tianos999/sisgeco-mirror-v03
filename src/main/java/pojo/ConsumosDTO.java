package pojo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConsumosDTO  implements Serializable {
    private Long inscrip;
    private String nombre;
    private String direccion;
    private String pred;
    private Integer lecant;
    private Integer lecact;
    private Integer ciclo;
    private Integer provincia;
    private Integer distrito;
    private Integer sector;
    private Integer mzn;
    private Integer lote;
    private Integer slote;
    private Integer ruta;
    private Integer secuencia;
    private Integer ambito;
    private Long catego;
    private Integer subcat;
    private Integer cantuso;
    private String tarifa;
    private String cate;
    private String rango;
    private Integer minimo;
    private Integer fmin;
    private String medidor;
    private String fechaGeneracion;
    private Integer consumoDesague;
    private Integer consumoAguaFacturable;
}