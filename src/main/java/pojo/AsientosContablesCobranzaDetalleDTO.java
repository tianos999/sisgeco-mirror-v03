package pojo;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AsientosContablesCobranzaDetalleDTO implements Serializable {
    private Integer lorig;
    private String ldoc1;
    private String fect;
    private String lline;
    private Long n_ren;
    private String pro_ruc;
    private String iline;
    private String lasie;
    private String lccos;
    private String nccos;
    private String lfech;
    private Integer lccar;
    private String lubic;
    private String lccta;
    private String lctac;
    private String ltope;
    private String lcheq;
    private String lanal;
    private String lcomp;
    private String ltrab;
    private String lppto;
    private String glosa;
    private Integer lcaja;
    private BigDecimal limpos;
    private String flagdh;
    private Integer limpod;
    private String fladdh;
    private String liden;
    private String rcaja;
    private Long cod_cpto;
}
