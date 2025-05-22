/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbServicio;
import comercial.helper.Parametro;
import java.math.BigDecimal;

/**
 *
 * @author root
 */
public class TO_Servicio {

    private Integer id;
    private String descripcion;
    private boolean pago;
    private BigDecimal precio;
    private String area;
    private String tserv;
    private String idTipoCliente;
    private String descTipoCliente;
    private int tiempo;
    private Integer grupo;
    private boolean fact;
    private boolean flag_cantidad;
    private boolean uniMedCant;
    private boolean imponible;

    public TO_Servicio() {
    }

    public TO_Servicio(TbServicio tbServicio) {
        this.id = tbServicio.getNumServicio();
        this.descripcion = tbServicio.getDescripcion();
        this.pago = tbServicio.getFlagPago();
        this.precio = tbServicio.getPrecio();
        this.area = tbServicio.getIdAreaReponsableT();
        this.tserv = tbServicio.getIdTipoServicioT();
        this.idTipoCliente = tbServicio.getIdTipoClienteT();
        this.descTipoCliente = Parametro.getTipoCliente(this.idTipoCliente).getDescripcion();
        this.tiempo = tbServicio.getTiempoAtencion();
        this.grupo = tbServicio.getGrupoCompatible();
        this.fact = tbServicio.getGeneraFactibilidad();
        this.flag_cantidad = tbServicio.getFlagEspecificarCantidad();
        this.uniMedCant = Parametro.isUnidadMedidaCantidad(tbServicio.getIdUnidadMedidaT());
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getDescTipoCliente() {
        return descTipoCliente;
    }

    public void setDescTipoCliente(String descTipoCliente) {
        this.descTipoCliente = descTipoCliente;
    }

    public String getIdTipoCliente() {
        return idTipoCliente;
    }

    public void setIdTipoCliente(String idTipoCliente) {
        this.idTipoCliente = idTipoCliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isFact() {
        return fact;
    }

    public void setFact(boolean fact) {
        this.fact = fact;
    }

    public boolean isFlag_cantidad() {
        return flag_cantidad;
    }

    public void setFlag_cantidad(boolean flag_cantidad) {
        this.flag_cantidad = flag_cantidad;
    }

    public Integer getGrupo() {
        return grupo;
    }

    public void setGrupo(Integer grupo) {
        this.grupo = grupo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean isPago() {
        return pago;
    }

    public void setPago(boolean pago) {
        this.pago = pago;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public String getTserv() {
        return tserv;
    }

    public void setTserv(String tserv) {
        this.tserv = tserv;
    }

    public void setUniMedCant(boolean uniMedCant) {
        this.uniMedCant = uniMedCant;
    }

    public boolean isUniMedCant() {
        return uniMedCant;
    }

    public boolean isImponible() {
        return imponible;
    }

    public void setImponible(boolean imponible) {
        this.imponible = imponible;
    }
  
}
