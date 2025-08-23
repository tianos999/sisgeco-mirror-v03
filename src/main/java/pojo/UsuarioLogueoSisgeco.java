package pojo;

import java.io.Serializable;

public class UsuarioLogueoSisgeco implements Serializable {

  private String id;
  private String contrasena;

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getContrasena() {
    return contrasena;
  }

  public void setContrasena(String contrasena) {
    this.contrasena = contrasena;
  }

  @Override
  public String toString() {
    return "UsuarioLogueoSisgeco{" + "id=" + id + ", contrasena=" + contrasena + '}';
  }

}
