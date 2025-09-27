package pojo;

import lombok.*;


import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AsientosContablesFacturacionCabeceraDTO implements Serializable {
    private String ldoc1;
    private String fect;
    private Integer orig;
    private String glos;
    private BigDecimal ctot;
    private BigDecimal ctod;
    private BigDecimal ctoh;
    private String doc1;
    private Integer tivo;
    private Integer codd;
    private String ndocu;
    private String codr;
    private String echq;
    private Integer asi;
    private String nomb;
    private String ctab;
    private String feci;
    private Integer zona;
    private Integer loca;
    private String fechalink;
}
