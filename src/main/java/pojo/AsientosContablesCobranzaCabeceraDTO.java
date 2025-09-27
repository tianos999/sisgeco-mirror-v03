package pojo;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AsientosContablesCobranzaCabeceraDTO implements Serializable {
    private String doc1;
    private String n_ren;
    private String fect;
    private Integer orig;
    private Integer asie;
    private String nro;
    private String glos;
    private BigDecimal ctot;
    private String echq;
    private String enom;
    private String banc;
    private String carcord;
    private String mesano;
    private Integer tipope;
    private String plani;
    private Integer recib;
    private Integer comis;
    private Integer factu;
    private Integer treci;
    private Integer tfact;
    private Integer st;
    private Integer mon_tip;
    private Integer mon_sol;
}
