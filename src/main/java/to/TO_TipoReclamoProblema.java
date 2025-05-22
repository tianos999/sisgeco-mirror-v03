/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author test
 */
public class TO_TipoReclamoProblema {

    private Long id;
    private String descripcion;    
    private String otroCampo;
    private Boolean flagRequiereInspeccion;    
    private String idTipoDiasTProblema;
    private String descTipoDiasTProblema;
    private String idTipoDiasTReclamo;
    private String descTipoDiasTReclamo;
    private boolean flagRequiereNumInscripcion;
    private boolean flagEsProblema;
    private boolean flagEsReclamo;
    private String idClaseReclamoT;
    private String descClaseReclamoT;
    private String idClaseProblemaT;
    private String descClaseProblemaT;
    private String idSubtipoFacturacionT;
    private Integer plazoAtencionComoReclamo;
    private Integer plazoAtencionComoProblema;
    private String abreviaturaSunass;
    private String idAreaSiguienteT;
    private String descAreaSiguienteT;
    private String idTipoReclamoT;
    private String descTipoReclamoT;
    private String idTipoProblemaT;
    private String descTipoProblemaT;
    private String reclamoProblema;
    private String abreviaturaDescripcion;
    private Boolean flagRequiereInspeccionOpcional;
    private Boolean flagHabilitado;

    public TO_TipoReclamoProblema() {
    }

    public TO_TipoReclamoProblema(Long id, String abreviaturaDescripcion, String descripcion) {
        this.id = id;
        this.abreviaturaDescripcion = abreviaturaDescripcion;
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOtroCampo() {
        return otroCampo;
    }

    public void setOtroCampo(String otroCampo) {
        this.otroCampo = otroCampo;
    }

    public Boolean getFlagRequiereInspeccion() { //con isFlagRequiereInspeccion() no se envía dentro del json a la vista
        return flagRequiereInspeccion;
    }

    public void setFlagRequiereInspeccion(Boolean flagRequiereInspeccion) {
        this.flagRequiereInspeccion = flagRequiereInspeccion;
    }
    
    public String getIdTipoDiasTProblema() {
        return idTipoDiasTProblema;
    }

    public void setIdTipoDiasTProblema(String idTipoDiasTProblema) {
        this.idTipoDiasTProblema = idTipoDiasTProblema;
    }

    public String getDescTipoDiasTProblema() {
        return descTipoDiasTProblema;
    }

    public void setDescTipoDiasTProblema(String descTipoDiasTProblema) {
        this.descTipoDiasTProblema = descTipoDiasTProblema;
    }

    public String getIdTipoDiasTReclamo() {
        return idTipoDiasTReclamo;
    }

    public void setIdTipoDiasTReclamo(String idTipoDiasTReclamo) {
        this.idTipoDiasTReclamo = idTipoDiasTReclamo;
    }

    public String getDescTipoDiasTReclamo() {
        return descTipoDiasTReclamo;
    }

    public void setDescTipoDiasTReclamo(String descTipoDiasTReclamo) {
        this.descTipoDiasTReclamo = descTipoDiasTReclamo;
    }

    public boolean isFlagRequiereNumInscripcion() {
        return flagRequiereNumInscripcion;
    }

    public void setFlagRequiereNumInscripcion(boolean flagRequiereNumInscripcion) {
        this.flagRequiereNumInscripcion = flagRequiereNumInscripcion;
    }

    public boolean isFlagEsProblema() {
        return flagEsProblema;
    }

    public void setFlagEsProblema(boolean flagEsProblema) {
        this.flagEsProblema = flagEsProblema;
    }

    public boolean isFlagEsReclamo() {
        return flagEsReclamo;
    }

    public void setFlagEsReclamo(boolean flagEsReclamo) {
        this.flagEsReclamo = flagEsReclamo;
    }

    public String getIdClaseReclamoT() {
        return idClaseReclamoT;
    }

    public void setIdClaseReclamoT(String idClaseReclamoT) {
        this.idClaseReclamoT = idClaseReclamoT;
    }

    public String getDescClaseReclamoT() {
        return descClaseReclamoT;
    }

    public void setDescClaseReclamoT(String descClaseReclamoT) {
        this.descClaseReclamoT = descClaseReclamoT;
    }
    
    public String getIdClaseProblemaT() {
        return idClaseProblemaT;
    }

    public void setIdClaseProblemaT(String idClaseProblemaT) {
        this.idClaseProblemaT = idClaseProblemaT;
    }

    public String getDescClaseProblemaT() {
        return descClaseProblemaT;
    }

    public void setDescClaseProblemaT(String descClaseProblemaT) {
        this.descClaseProblemaT = descClaseProblemaT;
    }
    
    public String getIdSubtipoFacturacionT() {
        return idSubtipoFacturacionT;
    }

    public void setIdSubtipoFacturacionT(String idSubtipoFacturacionT) {
        this.idSubtipoFacturacionT = idSubtipoFacturacionT;
    }

    public Integer getPlazoAtencionComoReclamo() {
        return plazoAtencionComoReclamo;
    }

    public void setPlazoAtencionComoReclamo(Integer plazoAtencionComoReclamo) {
        this.plazoAtencionComoReclamo = plazoAtencionComoReclamo;
    }

    public Integer getPlazoAtencionComoProblema() {
        return plazoAtencionComoProblema;
    }

    public void setPlazoAtencionComoProblema(Integer plazoAtencionComoProblema) {
        this.plazoAtencionComoProblema = plazoAtencionComoProblema;
    }

    public String getAbreviaturaSunass() {
        return abreviaturaSunass;
    }

    public void setAbreviaturaSunass(String abreviaturaSunass) {
        this.abreviaturaSunass = abreviaturaSunass;
    }
    
    public String getIdAreaSiguienteT() {
        return idAreaSiguienteT;
    }

    public void setIdAreaSiguienteT(String idAreaSiguienteT) {
        this.idAreaSiguienteT = idAreaSiguienteT;
    }

    public String getDescAreaSiguienteT() {
        return descAreaSiguienteT;
    }

    public void setDescAreaSiguienteT(String descAreaSiguienteT) {
        this.descAreaSiguienteT = descAreaSiguienteT;
    }

    public String getIdTipoReclamoT() {
        return idTipoReclamoT;
    }

    public void setIdTipoReclamoT(String idTipoReclamoT) {
        this.idTipoReclamoT = idTipoReclamoT;
    }

    public String getDescTipoReclamoT() {
        return descTipoReclamoT;
    }

    public void setDescTipoReclamoT(String descTipoReclamoT) {
        this.descTipoReclamoT = descTipoReclamoT;
    }

    public String getIdTipoProblemaT() {
        return idTipoProblemaT;
    }

    public void setIdTipoProblemaT(String idTipoProblemaT) {
        this.idTipoProblemaT = idTipoProblemaT;
    }

    public String getDescTipoProblemaT() {
        return descTipoProblemaT;
    }

    public void setDescTipoProblemaT(String descTipoProblemaT) {
        this.descTipoProblemaT = descTipoProblemaT;
    }

    public String getReclamoProblema() {
        return reclamoProblema;
    }

    public void setReclamoProblema(String reclamoProblema) {
        this.reclamoProblema = reclamoProblema;
    }
    
    public String getAbreviaturaDescripcion() {
        return abreviaturaDescripcion;
    } 

    public void setAbreviaturaDescripcion(String abreviaturaDescripcion) {
        this.abreviaturaDescripcion = abreviaturaDescripcion;
    }

    public Boolean getFlagRequiereInspeccionOpcional() {
        return flagRequiereInspeccionOpcional;
    }

    public void setFlagRequiereInspeccionOpcional(Boolean flagRequiereInspeccionOpcional) {
        this.flagRequiereInspeccionOpcional = flagRequiereInspeccionOpcional;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }
    
}
