/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbHistoricoLecturas;
import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class TO_LecturaCriticadaLevantar implements Serializable{
    private TbHistoricoLecturas tbHistoricoLecturasCriticado;
    private TbHistoricoLecturas tbHistoricoLecturasLevantarCritica;
    
    public TO_LecturaCriticadaLevantar(){
        
    }
    public TbHistoricoLecturas getTbHistoricoLecturasCriticado() {
        return tbHistoricoLecturasCriticado;
    }

    public void setTbHistoricoLecturasCriticado(TbHistoricoLecturas tbHistoricoLecturasCriticado) {
        this.tbHistoricoLecturasCriticado = tbHistoricoLecturasCriticado;
    }

    public TbHistoricoLecturas getTbHistoricoLecturasLevantarCritica() {
        return tbHistoricoLecturasLevantarCritica;
    }

    public void setTbHistoricoLecturasLevantarCritica(TbHistoricoLecturas tbHistoricoLecturasLevantarCritica) {
        this.tbHistoricoLecturasLevantarCritica = tbHistoricoLecturasLevantarCritica;
    }
    
}
