package pojo;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AsientosContablesFacturacionDetalleDTO implements Serializable {
    private String ldoc1;
    private String llin;
    private String nccos;
    private String lccos;
    private String lubic;
    private String lanal;
    private String lid;
    private String iline;
    private String echeq;
    private String lcond;
    private String coddd;
    private String lresp;
    private String lcomp;
    private String ltrab;
    private String lccta;
    private String ndocu;
    private String lfech;
    private String lfect;
    private String lglos;

    private BigDecimal limpo;

    private String lflagdh;
    private Integer ltivo;
    private Integer lorig;
    private Integer lcoddd;
    private Integer lppto;
    private Integer proru;

}
