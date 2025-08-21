package helperWeb;

/**
 *
 * @author luico
 */
public class NombreConsultaSQL {
    public static String NombreCLiente="select coalesce(nombre_cliente,'')||' '|| coalesce(apellido_paterno,'')||' '||coalesce(apellido_materno,'') from tb_cliente where trim(id_tipo_documento_t)='XXX' and trim(id_cliente)='XXX' ";
}
