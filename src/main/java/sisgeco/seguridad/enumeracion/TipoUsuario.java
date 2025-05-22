/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.enumeracion;

import sisgeco.seguridad.to.TO_ObjetoTipo;

/**
 *
 * @author cristina
 */
public enum TipoUsuario {

    PERSONAL_EPS("1", "PERSONAL EPS"),
    PERSONAL_EXTERNO("2", "PERSONAL EXTERNO"),
    ENTIDAD_EXTERNA("3", "ENTIDAD EXTERNA"),
    PRACTICANTE("4", "PRACTICANTE");
    private String id;
    private String descripcion;
    private int idEntero;

    public TO_ObjetoTipo toTO_ObjetoTipo() {
        TO_ObjetoTipo ot = new TO_ObjetoTipo(id, descripcion);
        return ot;
    }

    private TipoUsuario(String id, String descripcion) {
        this.id = id;
        this.idEntero = Integer.parseInt(id);
        this.descripcion = descripcion;
    }

    public boolean compare(String string) {
        return id.trim().compareToIgnoreCase(string.trim()) == 0;
    }

    private static TipoUsuario getParametro(String id, TipoUsuario... postulantes) {
        TipoUsuario parametro = null;
        for (TipoUsuario postulante : postulantes) {
            if (postulante.compare(id)) {
                parametro = postulante;
                break;
            }
        }
        return parametro;
    }

    public static TipoUsuario getTipoUsuario(String id) {
        if (id != null && !id.isEmpty()) {
            return getParametro(id,
                    PERSONAL_EPS,
                    PERSONAL_EXTERNO,
                    ENTIDAD_EXTERNA,
                    PRACTICANTE);
        }
        return null;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getId() {
        return id;
    }

    public int getIdEntero() {
        return idEntero;
    }

    public void setId(String id) {
        this.id = id;
    }
}
