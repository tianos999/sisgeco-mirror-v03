/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.pojo;


/**
 *
 * @author cristina
 */
import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "Rol.getSP",
query = "select * from sp_get_roles_administracion();", resultSetMapping = "rsmapping_1370886455076")
@SqlResultSetMapping(name = "rsmapping_1370886455076", entities = {
    @EntityResult(entityClass = Rol.class, fields = {
        @FieldResult(name = "numRol", column = "numrol"),
        @FieldResult(name = "descripcionRol", column = "descripcionrol"),
        @FieldResult(name = "numRolPadre", column = "numrolpadre"),
        @FieldResult(name = "nombreSpring", column = "nombrespring"),
        @FieldResult(name = "numStma", column = "numstma"),
        @FieldResult(name = "descripcionRolPadre", column = "descripcionrolpadre"),
        @FieldResult(name = "descripcionSistema", column = "descripcionsistema")
    })})
public class Rol implements Serializable {
    @Id
    private Long numRol;
    private String descripcionRol;
    private Long numRolPadre;
    private String descripcionRolPadre;
    private int numStma;
    private String descripcionSistema;
    private String nombreSpring;

    public String getDescripcionRol() {
        return descripcionRol;
    }

    public void setDescripcionRol(String descripcionRol) {
        this.descripcionRol = descripcionRol;
    }

    public String getDescripcionRolPadre() {
        return descripcionRolPadre;
    }

    public void setDescripcionRolPadre(String descripcionRolPadre) {
        this.descripcionRolPadre = descripcionRolPadre;
    }

    public Long getNumRol() {
        return numRol;
    }

    public void setNumRol(Long numRol) {
        this.numRol = numRol;
    }

    public Long getNumRolPadre() {
        return numRolPadre;
    }

    public void setNumRolPadre(Long numRolPadre) {
        this.numRolPadre = numRolPadre;
    }

    public String getDescripcionSistema() {
        return descripcionSistema;
    }

    public void setDescripcionSistema(String descripcionSistema) {
        this.descripcionSistema = descripcionSistema;
    }

    public int getNumStma() {
        return numStma;
    }

    public void setNumStma(int numStma) {
        this.numStma = numStma;
    }

    public String getNombreSpring() {
        return nombreSpring;
    }

    public void setNombreSpring(String nombreSpring) {
        this.nombreSpring = nombreSpring;
    }

    public Rol() {
    }

    @Override
    public String toString() {
        return "Rol{" + "numRol=" + numRol + ", descripcionRol=" + descripcionRol + ", numRolPadre=" + numRolPadre + ", descripcionRolPadre=" + descripcionRolPadre + ", numStma=" + numStma + ", descripcionSistema=" + descripcionSistema + '}';
    }
}
