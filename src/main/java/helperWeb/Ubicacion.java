package helperWeb;

/**
 *
 * 
 */
public class Ubicacion {//extends Option{

    private int codigo;
    private String nombre;
    private String codigoPais;
    private String codigoPostal;

	public Ubicacion(int codigo, String nombre, String codigoPais, String codigoPostal) {
	
	    this.codigo = codigo;
	    this.nombre = nombre;
	    this.codigoPais = codigoPais;
	    this.codigoPostal = codigoPostal;
	}
}