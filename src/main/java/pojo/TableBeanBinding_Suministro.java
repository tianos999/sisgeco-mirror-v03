/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "TableBeanBinding_Suministro.sp_cmed_getclientemedidor",
query = "select * from sp_cmed_getclientemedidor( ?,?);",
resultSetMapping = "mapping")
@SqlResultSetMapping(name = "mapping", entities = {
    @EntityResult(entityClass = TableBeanBinding_Suministro.class, fields = {
        @FieldResult(name = "num_inscripcion", column = "pnumIncri"),
        @FieldResult(name = "nombre_titular_suministro", column = "pnomCliente"),
        @FieldResult(name = "direccion_predio", column = "pdireccion"),
        @FieldResult(name = "id_provincia", column = "pregion"),
        @FieldResult(name = "id_distrito", column = "plocali"),
        @FieldResult(name = "id_sector", column = "psector"),
        @FieldResult(name = "id_manzana", column = "pmzn"),
        @FieldResult(name = "lote", column = "plote"),
        @FieldResult(name = "sublote", column = "psublote"),
        @FieldResult(name = "id_tipo_suministro_t", column = "id_tipo_suministro_t"),
        @FieldResult(name = "id_tipo_servicio_t", column = "id_tipo_servicio_t"),
        @FieldResult(name = "habilitado", column = "habilitado")
            
    })})
public class TableBeanBinding_Suministro implements Serializable {

    @Id
    @GeneratedValue
    private BigInteger num_inscripcion;
    private String nombre_titular_suministro;
    private String direccion_predio;
    private int id_provincia;
    private int id_distrito;
    private int id_sector;
    private int id_manzana;
    private int lote;
    private int sublote;
    private String id_tipo_suministro_t;
    private String id_tipo_servicio_t;
    private boolean habilitado;

    public TableBeanBinding_Suministro() {
    }

    public String getDireccion_predio() {
        return direccion_predio;
    }

    public void setDireccion_predio(String direccion_predio) {
        this.direccion_predio = direccion_predio;
    }

    public int getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(int id_distrito) {
        this.id_distrito = id_distrito;
    }

    public int getId_provincia() {
        return id_provincia;
    }

    public void setId_provincia(int id_provincia) {
        this.id_provincia = id_provincia;
    }

    public int getId_sector() {
        return id_sector;
    }

    public void setId_sector(int id_sector) {
        this.id_sector = id_sector;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public int getId_manzana() {
        return id_manzana;
    }

    public void setId_manzana(int id_manzana) {
        this.id_manzana = id_manzana;
    }

    public String getNombre_titular_suministro() {
        return nombre_titular_suministro;
    }

    public void setNombre_titular_suministro(String nombre_titular_suministro) {
        this.nombre_titular_suministro = nombre_titular_suministro;
    }

    public BigInteger getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(BigInteger num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public int getSublote() {
        return sublote;
    }

    public void setSublote(int sublote) {
        this.sublote = sublote;
    }

    public String getId_tipo_suministro_t() {
        return id_tipo_suministro_t;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public void setId_tipo_suministro_t(String id_tipo_suministro_t) {
        this.id_tipo_suministro_t = id_tipo_suministro_t;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public String getId_tipo_servicio_t() {
        return id_tipo_servicio_t;
    }

    public void setId_tipo_servicio_t(String id_tipo_servicio_t) {
        this.id_tipo_servicio_t = id_tipo_servicio_t;
    }
}
