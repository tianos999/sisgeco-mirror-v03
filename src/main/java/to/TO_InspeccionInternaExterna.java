/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author cesar
 */
public class TO_InspeccionInternaExterna {
    
    private TO_TbReclamoInspeccionInterna inspeccionInterna;  
    private TO_TbReclamoInspeccionExterna inspeccionExterna;
    private String fechaHoraInicioAtencion;

    public TO_InspeccionInternaExterna() {
    }

    public TO_InspeccionInternaExterna(TO_TbReclamoInspeccionInterna inspeccionInterna, TO_TbReclamoInspeccionExterna inspeccionExterna) {
        this.inspeccionInterna = inspeccionInterna;
        this.inspeccionExterna = inspeccionExterna;    
    }

    public TO_TbReclamoInspeccionExterna getInspeccionExterna() {
        return inspeccionExterna;
    }

    public void setInspeccionExterna(TO_TbReclamoInspeccionExterna inspeccionExterna) {
        this.inspeccionExterna = inspeccionExterna;
    }

    public TO_TbReclamoInspeccionInterna getInspeccionInterna() {
        return inspeccionInterna;
    }

    public void setInspeccionInterna(TO_TbReclamoInspeccionInterna inspeccionInterna) {
        this.inspeccionInterna = inspeccionInterna;
    }

    public String getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(String fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
}
