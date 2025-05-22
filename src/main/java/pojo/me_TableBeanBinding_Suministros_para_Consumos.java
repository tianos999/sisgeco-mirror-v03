/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQueries({    
    @NamedNativeQuery(name = "me_TableBeanBinding_Suministros_para_Consumos.getDataSuministrosConsumos",
        query = "select * from sp_me_lecturas_unidad_uso_consumo(?,?,?,?,?,?)",
        resultSetMapping = "mappingMedidcionDataSuministrosConsumos"),
     @NamedNativeQuery(name = "me_TableBeanBinding_Suministros_para_Consumos.getDataSuministroConMedicion",
        query = "select * from sp_me_lecturas_unidad_uso_suministro_con_medicion(?,?,?);",
        resultSetMapping = "mappingMedidcionDataSuministrosConsumos")
})
@SqlResultSetMapping(name = "mappingMedidcionDataSuministrosConsumos", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_Suministros_para_Consumos.class, fields = {
                @FieldResult(name = "id", column = "id"),
                @FieldResult(name = "num_inscrip", column = "num_inscrip"),
                @FieldResult(name = "id_medidor_act", column = "id_medidor_act"),
                @FieldResult(name = "id_medidor_ant", column = "id_medidor_ant"),
                @FieldResult(name = "id_origen_lect", column = "id_origen_lect"),
                @FieldResult(name = "estado_med", column = "estado_med"),//id_motivo integer, OUT id_resultado
	        @FieldResult(name = "id_motivo", column = "id_motivo"),
                @FieldResult(name = "id_resultado", column = "id_resultado"),
                @FieldResult(name = "num_unid_uso", column = "num_unid_uso"),
                @FieldResult(name = "promedio_con", column = "promedio_con"),
                @FieldResult(name = "subcategoria", column = "subcategoria"),
                @FieldResult(name = "prorrateo", column = "prorrateo"),
                @FieldResult(name = "num_hist_lect", column = "num_hist_lect"),
                @FieldResult(name = "num_hist_lect_ant", column = "num_hist_lect_ant"),
                @FieldResult(name = "lect_actual", column = "lect_actual"),
                @FieldResult(name = "lect_anterior", column = "lect_anterior"),
                @FieldResult(name = "dias", column = "dias"),
                @FieldResult(name = "vol_min", column = "vol_min"),
                @FieldResult(name = "vol_asig", column = "vol_asig"),
                @FieldResult(name = "id_tipo_suministro", column = "id_tipo_suministro"),
                @FieldResult(name = "sumin_padre", column = "sumin_padre"),
                @FieldResult(name = "flag_gradualidad", column = "flag_gradualidad"),
                @FieldResult(name = "meses_instalacion", column = "meses_instalacion"),
                @FieldResult(name = "id_tipo_lectura", column = "id_tipo_lectura"),
                @FieldResult(name = "id_observacion", column = "id_observacion"),
                @FieldResult(name = "id_impedimento", column = "id_impedimento"),
                @FieldResult(name = "id_impedimento_mes_anterior", column = "id_impedimento_mes_anterior"),
                @FieldResult(name = "id_servicio_contratado", column = "id_servicio_contratado"),
                @FieldResult(name = "id_servicio_generado", column = "id_servicio_generado"),
                @FieldResult(name = "consumo_solo_desague", column = "consumo_solo_desague"),
                @FieldResult(name = "num_inspeccion", column = "num_inspeccion"),
                @FieldResult(name = "flag_insp_ejecutada", column = "flag_insp_ejecutada"),
                @FieldResult(name = "flag_exite_fugas", column = "flag_exite_fugas"),
                @FieldResult(name = "flag_eps_culpable", column = "flag_eps_culpable"),
                @FieldResult(name = "cantidadUnidadesUsoSuministro", column = "cantidad_unidades_uso_suministro"),
                @FieldResult(name = "suministroEsClaseResidencial", column = "v_suministro_es_clase_residencial")
            })
})
public class me_TableBeanBinding_Suministros_para_Consumos implements Serializable {
    @Id
    Long id;
    Long num_inscrip ;
    String id_medidor_act;
    String id_medidor_ant;
    Integer id_origen_lect;
    String estado_med;
    Integer id_motivo;
    Integer id_resultado;
    Long num_unid_uso;
    BigDecimal promedio_con;
    Integer subcategoria ;
    Double prorrateo ;
    Long num_hist_lect ;
    Long num_hist_lect_ant;
    Integer lect_actual ;
    Integer lect_anterior ;
    Integer dias;
    Integer vol_min ;
    Integer vol_asig ;
    Integer id_tipo_suministro ;
    Long sumin_padre ;
    Boolean flag_gradualidad;
    Integer meses_instalacion;
    Integer id_tipo_lectura;
    Integer id_observacion;
    Integer id_impedimento;
    Integer id_impedimento_mes_anterior;
    Integer id_servicio_contratado;
    Integer id_servicio_generado;
    Integer consumo_solo_desague;
    Long num_inspeccion ;
    Boolean flag_insp_ejecutada ;
    Boolean  flag_exite_fugas ;
    Boolean  flag_eps_culpable;
    Integer cantidadUnidadesUsoSuministro;
    Boolean suministroEsClaseResidencial;

    public me_TableBeanBinding_Suministros_para_Consumos(Long id, Long num_inscrip, String id_medidor_act, String id_medidor_ant, Integer id_origen_lect, String estado_med, Integer id_motivo, Integer id_resultado, Long num_unid_uso, BigDecimal promedio_con, Integer subcategoria, Double prorrateo, Long num_hist_lect, Integer lect_actual, Integer lect_anterior, Integer dias, Integer vol_min, Integer vol_asig, Integer id_tipo_suministro, Long sumin_padre, Boolean flag_gradualidad, Integer meses_instalacion, Integer id_tipo_lectura, Integer id_observacion, Integer id_impedimento, Integer id_impedimento_mes_anterior, Integer id_servicio_contratado, Integer id_servicio_generado, Integer consumo_solo_desague, Long num_inspeccion, Boolean flag_insp_ejecutada, Boolean flag_exite_fugas, Boolean flag_eps_culpable) {
        this.id = id;
        this.num_inscrip = num_inscrip;
        this.id_medidor_act = id_medidor_act;
        this.id_medidor_ant = id_medidor_ant;
        this.id_origen_lect = id_origen_lect;
        this.estado_med = estado_med;
        this.id_motivo = id_motivo;
        this.id_resultado = id_resultado;
        this.num_unid_uso = num_unid_uso;
        this.promedio_con = promedio_con;
        this.subcategoria = subcategoria;
        this.prorrateo = prorrateo;
        this.num_hist_lect = num_hist_lect;
        this.lect_actual = lect_actual;
        this.lect_anterior = lect_anterior;
        this.dias = dias;
        this.vol_min = vol_min;
        this.vol_asig = vol_asig;
        this.id_tipo_suministro = id_tipo_suministro;
        this.sumin_padre = sumin_padre;
        this.flag_gradualidad = flag_gradualidad;
        this.meses_instalacion = meses_instalacion;
        this.id_tipo_lectura = id_tipo_lectura;
        this.id_observacion = id_observacion;
        this.id_impedimento = id_impedimento;
        this.id_impedimento_mes_anterior = id_impedimento_mes_anterior;
        this.id_servicio_contratado = id_servicio_contratado;
        this.id_servicio_generado = id_servicio_generado;
        this.consumo_solo_desague = consumo_solo_desague;
        this.num_inspeccion = num_inspeccion;
        this.flag_insp_ejecutada = flag_insp_ejecutada;
        this.flag_exite_fugas = flag_exite_fugas;
        this.flag_eps_culpable = flag_eps_culpable;
    }
    public me_TableBeanBinding_Suministros_para_Consumos() {
    }
    
    public Long getNum_hist_lect_ant() {
        return num_hist_lect_ant;
    }

    public void setNum_hist_lect_ant(Long num_hist_lect_ant) {
        this.num_hist_lect_ant = num_hist_lect_ant;
    }
    
    public String getId_medidor_act() {
        return id_medidor_act;
    }

    public void setId_medidor_act(String id_medidor_act) {
        this.id_medidor_act = id_medidor_act;
    }

    public String getId_medidor_ant() {
        return id_medidor_ant;
    }

    public void setId_medidor_ant(String id_medidor_ant) {
        this.id_medidor_ant = id_medidor_ant;
    }
    
    public Integer getId_origen_lect() {
        return id_origen_lect;
    }

    public void setId_origen_lect(Integer id_origen_lect) {
        this.id_origen_lect = id_origen_lect;
    }

    
    public Boolean getFlag_eps_culpable() {
        return flag_eps_culpable;
    }

    public void setFlag_eps_culpable(Boolean flag_eps_culpable) {
        this.flag_eps_culpable = flag_eps_culpable;
    }

    public Boolean getFlag_exite_fugas() {
        return flag_exite_fugas;
    }

    public void setFlag_exite_fugas(Boolean flag_exite_fugas) {
        this.flag_exite_fugas = flag_exite_fugas;
    }

    public Boolean getFlag_insp_ejecutada() {
        return flag_insp_ejecutada;
    }

    public void setFlag_insp_ejecutada(Boolean flag_insp_ejecutada) {
        this.flag_insp_ejecutada = flag_insp_ejecutada;
    }

    public Long getNum_inspeccion() {
        return num_inspeccion;
    }

    public void setNum_inspeccion(Long num_inspeccion) {
        this.num_inspeccion = num_inspeccion;
    }
    
    public Integer getConsumo_solo_desague() {
        return consumo_solo_desague;
    }

    public void setConsumo_solo_desague(Integer consumo_solo_desague) {
        this.consumo_solo_desague = consumo_solo_desague;
    }
    
    public Integer getId_servicio_contratado() {
        return id_servicio_contratado;
    }

    public void setId_servicio_contratado(Integer id_servicio_contratado) {
        this.id_servicio_contratado = id_servicio_contratado;
    }

    public Integer getId_servicio_generado() {
        return id_servicio_generado;
    }

    public void setId_servicio_generado(Integer id_servicio_generado) {
        this.id_servicio_generado = id_servicio_generado;
    }
    
    public Integer getDias() {
        return dias;
    }

    public void setDias(Integer dias) {
        this.dias = dias;
    }

    public String getEstado_med() {
        return estado_med;
    }

    public void setEstado_med(String estado_med) {
        this.estado_med = estado_med;
    }

    public Boolean getFlag_gradualidad() {
        return flag_gradualidad;
    }

    public void setFlag_gradualidad(Boolean flag_gradualidad) {
        this.flag_gradualidad = flag_gradualidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getId_impedimento() {
        return id_impedimento;
    }

    public void setId_impedimento(Integer id_impedimento) {
        this.id_impedimento = id_impedimento;
    }

    public Integer getId_impedimento_mes_anterior() {
        return id_impedimento_mes_anterior;
    }

    public void setId_impedimento_mes_anterior(Integer id_impedimento_mes_anterior) {
        this.id_impedimento_mes_anterior = id_impedimento_mes_anterior;
    }

    public Integer getId_motivo() {
        return id_motivo;
    }

    public void setId_motivo(Integer id_motivo) {
        this.id_motivo = id_motivo;
    }

    public Integer getId_observacion() {
        return id_observacion;
    }

    public void setId_observacion(Integer id_observacion) {
        this.id_observacion = id_observacion;
    }

    public Integer getId_resultado() {
        return id_resultado;
    }

    public void setId_resultado(Integer id_resultado) {
        this.id_resultado = id_resultado;
    }

    public Integer getId_tipo_lectura() {
        return id_tipo_lectura;
    }

    public void setId_tipo_lectura(Integer id_tipo_lectura) {
        this.id_tipo_lectura = id_tipo_lectura;
    }

    public Integer getId_tipo_suministro() {
        return id_tipo_suministro;
    }

    public void setId_tipo_suministro(Integer id_tipo_suministro) {
        this.id_tipo_suministro = id_tipo_suministro;
    }

    public Integer getLect_actual() {
        return lect_actual;
    }

    public void setLect_actual(Integer lect_actual) {
        this.lect_actual = lect_actual;
    }

    public Integer getLect_anterior() {
        return lect_anterior;
    }

    public void setLect_anterior(Integer lect_anterior) {
        this.lect_anterior = lect_anterior;
    }

    public Long getNum_hist_lect() {
        return num_hist_lect;
    }

    public void setNum_hist_lect(Long num_hist_lect) {
        this.num_hist_lect = num_hist_lect;
    }

    public Long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(Long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public Long getNum_unid_uso() {
        return num_unid_uso;
    }

    public void setNum_unid_uso(Long num_unid_uso) {
        this.num_unid_uso = num_unid_uso;
    }

    public BigDecimal getPromedio_con() {
        return promedio_con;
    }

    public void setPromedio_con(BigDecimal promedio_con) {
        this.promedio_con = promedio_con;
    }

    public Double getProrrateo() {
        return prorrateo;
    }

    public void setProrrateo(Double prorrateo) {
        this.prorrateo = prorrateo;
    }

    public Integer getSubcategoria() {
        return subcategoria;
    }

    public void setSubcategoria(Integer subcategoria) {
        this.subcategoria = subcategoria;
    }

    public Long getSumin_padre() {
        return sumin_padre;
    }

    public void setSumin_padre(Long sumin_padre) {
        this.sumin_padre = sumin_padre;
    }

    public Integer getVol_asig() {
        return vol_asig;
    }

    public void setVol_asig(Integer vol_asig) {
        this.vol_asig = vol_asig;
    }

    public Integer getVol_min() {
        return vol_min;
    }

    public void setVol_min(Integer vol_min) {
        this.vol_min = vol_min;
    }

    public Integer getMeses_instalacion() {
        return meses_instalacion;
    }

    public void setMeses_instalacion(Integer meses_instalacion) {
        this.meses_instalacion = meses_instalacion;
    }

    public Integer getCantidadUnidadesUsoSuministro() {
        return cantidadUnidadesUsoSuministro;
    }

    public void setCantidadUnidadesUsoSuministro(Integer cantidadUnidadesUsoSuministro) {
        this.cantidadUnidadesUsoSuministro = cantidadUnidadesUsoSuministro;
    }

    public Boolean getSuministroEsClaseResidencial() {
        return suministroEsClaseResidencial;
    }

    public void setSuministroEsClaseResidencial(Boolean suministroEsClaseResidencial) {
        this.suministroEsClaseResidencial = suministroEsClaseResidencial;
    }
}
