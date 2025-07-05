/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package herramientasdesarrollo;

/**
 *
 * @author Cmop
 */
import static herramientasdesarrollo.Constantes.ANOTACION_ENTITY;
import static herramientasdesarrollo.Constantes.ANOTACION_ENTITYRESULT;
import static herramientasdesarrollo.Constantes.ANOTACION_FIELDRESULT;
import static herramientasdesarrollo.Constantes.ANOTACION_ID;
import static herramientasdesarrollo.Constantes.ANOTACION_NAMEDNATIVEQUERY;
import static herramientasdesarrollo.Constantes.ANOTACION_SQLRESULSETMAPPING;
import static herramientasdesarrollo.Constantes.CLASE;
import static herramientasdesarrollo.Constantes.CLASS;
import static herramientasdesarrollo.Constantes.COLUMN;
import static herramientasdesarrollo.Constantes.COMA;
import static herramientasdesarrollo.Constantes.COMILLA;
import static herramientasdesarrollo.Constantes.ENTITIES;
import static herramientasdesarrollo.Constantes.ENTITYCLASS;
import static herramientasdesarrollo.Constantes.ESPACIO;
import static herramientasdesarrollo.Constantes.FIELDS;
import static herramientasdesarrollo.Constantes.GET;
import static herramientasdesarrollo.Constantes.IMPORTACION_ENTITY;
import static herramientasdesarrollo.Constantes.IMPORTACION_ENTITYRESULT;
import static herramientasdesarrollo.Constantes.IMPORTACION_FIELDRESULT;
import static herramientasdesarrollo.Constantes.IMPORTACION_ID;
import static herramientasdesarrollo.Constantes.IMPORTACION_NAMEDNATIVEQUERY;
import static herramientasdesarrollo.Constantes.IMPORTACION_SERIALIZABLE;
import static herramientasdesarrollo.Constantes.IMPORTACION_SQLRESULTSETMAPPING;
import static herramientasdesarrollo.Constantes.LLAVE_DERECHA;
import static herramientasdesarrollo.Constantes.LLAVE_IZQUIERDA;
import static herramientasdesarrollo.Constantes.NAME;
import static herramientasdesarrollo.Constantes.PARENTESIS;
import static herramientasdesarrollo.Constantes.PARENTESIS_DERECHA;
import static herramientasdesarrollo.Constantes.PARENTESIS_IZQUIERDA;
import static herramientasdesarrollo.Constantes.PRIVATE;
import static herramientasdesarrollo.Constantes.PUBLIC;
import static herramientasdesarrollo.Constantes.PUNTO;
import static herramientasdesarrollo.Constantes.PUNTO_COMA;
import static herramientasdesarrollo.Constantes.QUERY;
import static herramientasdesarrollo.Constantes.RESULSETMAPPING;
import static herramientasdesarrollo.Constantes.RETORNO_CARRO;
import static herramientasdesarrollo.Constantes.RETURN;
import static herramientasdesarrollo.Constantes.SERIALIZABLE;
import static herramientasdesarrollo.Constantes.SET;
import static herramientasdesarrollo.Constantes.SIGNO_IGUAL;
import static herramientasdesarrollo.Constantes.SUBGUION;
import static herramientasdesarrollo.Constantes.TABULADOR;
import static herramientasdesarrollo.Constantes.THIS;
import static herramientasdesarrollo.Constantes.VOID;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.StringTokenizer;
import org.postgresql.core.BaseConnection;
import org.postgresql.jdbc2.TypeInfoCache;

public class MapearSP {

    private static ArrayList<Metadata> listaCampos = new ArrayList<Metadata>();
    private static StringBuilder declaracion_variables = new StringBuilder();
    private static StringBuilder declaracion_getters = new StringBuilder();
    private static StringBuilder declaracion_setters = new StringBuilder();
    private static StringBuilder anotacion_named_01 = new StringBuilder();
    private static StringBuilder anotacion_named_02 = new StringBuilder();
    private static StringBuilder anotacion_named_03 = new StringBuilder();

    /*
     * 
     */
    public static void main(String[] args) throws SQLException {
        /* VARIABLES NECESARIAS*************************************************/
        String nombre_campo_id = "";
        String nombre_clase = "se_TableBeanBinding_UsuariosPorSistema";
        String nombre_metodo = "getSP";
        String nombre_mapping = "rsmapping_" + Calendar.getInstance().getTimeInMillis();
        Boolean named_query = Boolean.TRUE;
        /* ***********************************************VARIABLES NECESARIAS*/
        /*CONFIGURACION BD*************************************************************/
        String conexion = "jdbc:postgresql://162.248.53.49:1111/sisgeco_comercial";
        String consultaData = "select sq1.*,f_getdescripcion_provincia(id_provincia) provinciad,f_getdescripcion_distrito(id_provincia,id_distrito) distritod, sq1.recaudacion_directa+recaudacion_via_convenios as recaudacion_total,sq1.total_facturacion_neta-(sq1.recaudacion_directa+recaudacion_via_convenios) as facturacion_pendiente from ( select coalesce(fb.anio_facturacion,0) anio_facturacion,coalesce(fb.mes_facturacion,0) mes_facturacion,coalesce(fb.id_provincia,0) id_provincia,coalesce(fb.id_distrito,0) id_distrito, coalesce(fb.domestica_1_bruta,0) domestica_1_bruta, coalesce(fb.domestica_2_bruta,0) domestica_2_bruta, coalesce(fb.comercial_bruta,0) comercial_bruta, coalesce(fb.estatal_bruta,0) estatal_bruta, coalesce(fb.social_bruta,0) social_bruta, coalesce(fb.industrial_bruta,0) industrial_bruta, coalesce(fb.domestica_1_bruta,0)+coalesce(fb.domestica_2_bruta,0)+coalesce(fb.comercial_bruta,0)+coalesce(fb.estatal_bruta,0)+coalesce(fb.social_bruta,0)+coalesce(fb.industrial_bruta,0) as total_facturacion_bruta, coalesce(fab.domestica_1_abonos,0) abonos_domestica_1,coalesce(fab.domestica_2_abonos,0) abonos_domestica_2,coalesce(fab.comercial_abonos,0) abonos_comercial,coalesce(fab.estatal_abonos,0) abonos_estatal,coalesce(fab.social_abonos,0) abonos_social,coalesce(fab.industrial_abonos,0) as abonos_industrial, coalesce(fab.domestica_1_abonos,0)+coalesce(fab.domestica_2_abonos,0)+coalesce(fab.comercial_abonos,0)+coalesce(fab.estatal_abonos,0)+coalesce(fab.social_abonos,0)+coalesce(fab.industrial_abonos,0) as total_facturacion_abonos, coalesce(fca.domestica_1_cargos,0) cargos_domestica_1,coalesce(fca.domestica_2_cargos,0) cargos_domestica_2,coalesce(fca.comercial_cargos,0) cargos_comercial,coalesce(fca.estatal_cargos,0) cargos_estatal,coalesce(fca.social_cargos,0) cargos_social,coalesce(fca.industrial_cargos,0) as cargos_industrial, coalesce(fca.domestica_1_cargos,0)+coalesce(fca.domestica_2_cargos,0)+coalesce(fca.comercial_cargos,0)+coalesce(fca.estatal_cargos,0)+ coalesce(fca.social_cargos,0)+coalesce(fca.industrial_cargos,0) as total_facturacion_cargos,coalesce( fb.domestica_1_bruta,0)+coalesce(fb.domestica_2_bruta,0)+ coalesce(fb.comercial_bruta,0)+coalesce(fb.estatal_bruta,0)+coalesce(fb.social_bruta,0)+coalesce(fb.industrial_bruta,0)+coalesce( fca.domestica_1_cargos,0)+ coalesce(fca.domestica_2_cargos,0)+coalesce(fca.comercial_cargos,0)+coalesce(fca.estatal_cargos,0)+coalesce(fca.social_cargos,0)+coalesce(fca.industrial_cargos,0)+ coalesce(fab.domestica_1_abonos,0)+coalesce(fab.domestica_2_abonos,0)+coalesce(fab.comercial_abonos,0)+coalesce(fab.estatal_abonos,0)+coalesce(fab.social_abonos,0)+ coalesce(fab.industrial_abonos,0) as total_facturacion_neta, coalesce(fr.recaudacion_directa,0) recaudacion_directa, coalesce(frrc.monto_recaudado,0)+coalesce(frnc.monto_recaudado,0) recaudacion_via_convenios from fact_bruta_p2 fb left join fact_abonos_p2 fab using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) left join fact_cargos_p2 fca using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) left join fact_recaudada_p2 fr using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) left join fact_recaudada_recibos_via_convenios  frrc using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) left join fact_recaudada_notas_via_convenios frnc using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) ) sq1 order by anio_facturacion,mes_facturacion,id_provincia,id_distrito;";
        String consultaFinal = "select sq1.*,f_getdescripcion_provincia(id_provincia) provinciad,f_getdescripcion_distrito(id_provincia,id_distrito) distritod, sq1.recaudacion_directa+recaudacion_via_convenios as recaudacion_total,sq1.total_facturacion_neta-(sq1.recaudacion_directa+recaudacion_via_convenios) as facturacion_pendiente from ( select coalesce(fb.anio_facturacion,0) anio_facturacion,coalesce(fb.mes_facturacion,0) mes_facturacion,coalesce(fb.id_provincia,0) id_provincia,coalesce(fb.id_distrito,0) id_distrito, coalesce(fb.domestica_1_bruta,0) domestica_1_bruta, coalesce(fb.domestica_2_bruta,0) domestica_2_bruta, coalesce(fb.comercial_bruta,0) comercial_bruta, coalesce(fb.estatal_bruta,0) estatal_bruta, coalesce(fb.social_bruta,0) social_bruta, coalesce(fb.industrial_bruta,0) industrial_bruta, coalesce(fb.domestica_1_bruta,0)+coalesce(fb.domestica_2_bruta,0)+coalesce(fb.comercial_bruta,0)+coalesce(fb.estatal_bruta,0)+coalesce(fb.social_bruta,0)+coalesce(fb.industrial_bruta,0) as total_facturacion_bruta, coalesce(fab.domestica_1_abonos,0) abonos_domestica_1,coalesce(fab.domestica_2_abonos,0) abonos_domestica_2,coalesce(fab.comercial_abonos,0) abonos_comercial,coalesce(fab.estatal_abonos,0) abonos_estatal,coalesce(fab.social_abonos,0) abonos_social,coalesce(fab.industrial_abonos,0) as abonos_industrial, coalesce(fab.domestica_1_abonos,0)+coalesce(fab.domestica_2_abonos,0)+coalesce(fab.comercial_abonos,0)+coalesce(fab.estatal_abonos,0)+coalesce(fab.social_abonos,0)+coalesce(fab.industrial_abonos,0) as total_facturacion_abonos, coalesce(fca.domestica_1_cargos,0) cargos_domestica_1,coalesce(fca.domestica_2_cargos,0) cargos_domestica_2,coalesce(fca.comercial_cargos,0) cargos_comercial,coalesce(fca.estatal_cargos,0) cargos_estatal,coalesce(fca.social_cargos,0) cargos_social,coalesce(fca.industrial_cargos,0) as cargos_industrial, coalesce(fca.domestica_1_cargos,0)+coalesce(fca.domestica_2_cargos,0)+coalesce(fca.comercial_cargos,0)+coalesce(fca.estatal_cargos,0)+ coalesce(fca.social_cargos,0)+coalesce(fca.industrial_cargos,0) as total_facturacion_cargos,coalesce( fb.domestica_1_bruta,0)+coalesce(fb.domestica_2_bruta,0)+ coalesce(fb.comercial_bruta,0)+coalesce(fb.estatal_bruta,0)+coalesce(fb.social_bruta,0)+coalesce(fb.industrial_bruta,0)+coalesce( fca.domestica_1_cargos,0)+ coalesce(fca.domestica_2_cargos,0)+coalesce(fca.comercial_cargos,0)+coalesce(fca.estatal_cargos,0)+coalesce(fca.social_cargos,0)+coalesce(fca.industrial_cargos,0)+ coalesce(fab.domestica_1_abonos,0)+coalesce(fab.domestica_2_abonos,0)+coalesce(fab.comercial_abonos,0)+coalesce(fab.estatal_abonos,0)+coalesce(fab.social_abonos,0)+ coalesce(fab.industrial_abonos,0) as total_facturacion_neta, coalesce(fr.recaudacion_directa,0) recaudacion_directa, coalesce(frrc.monto_recaudado,0)+coalesce(frnc.monto_recaudado,0) recaudacion_via_convenios from fact_bruta_p2 fb left join fact_abonos_p2 fab using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) left join fact_cargos_p2 fca using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) left join fact_recaudada_p2 fr using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) left join fact_recaudada_recibos_via_convenios  frrc using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) left join fact_recaudada_notas_via_convenios frnc using(anio_facturacion,mes_facturacion,id_provincia,id_distrito) ) sq1 order by anio_facturacion,mes_facturacion,id_provincia,id_distrito;";
        Connection cn = DriverManager.getConnection(conexion, "sisgecobd", "06012011");
        /**
         * ***************************************************CONFIGURACION BD
         */
        /* CODIGO DE CONSULTA A LA BD **************************************************/
        CallableStatement cs = cn.prepareCall(consultaData);
        ResultSet rs = cs.executeQuery();
        ResultSetMetaData rsmd = rs.getMetaData();
        for (int i = 1; i <= rsmd.getColumnCount(); i++) {
            String columna_nombre = rsmd.getColumnName(i);
            String columna_tipo_nombre = rsmd.getColumnTypeName(i);
            int columna_tipo = rsmd.getColumnType(i);
            listaCampos.add(new Metadata(columna_nombre, columna_tipo, columna_tipo_nombre));
        }
        /* ************************************************* CODIGO DE CONSULTA A LA BD */
        /* CODIGO DE AUTOGENERACION DE ENTIDAD *********************************************/
        StringBuilder sb = new StringBuilder();
        sb.append(IMPORTACION_ENTITY).append(RETORNO_CARRO);
        sb.append(IMPORTACION_ID).append(RETORNO_CARRO);
        if (named_query) {
            sb.append(IMPORTACION_ENTITYRESULT).append(RETORNO_CARRO);
            sb.append(IMPORTACION_FIELDRESULT).append(RETORNO_CARRO);
            sb.append(IMPORTACION_SQLRESULTSETMAPPING).append(RETORNO_CARRO);
            sb.append(IMPORTACION_NAMEDNATIVEQUERY).append(RETORNO_CARRO);
        }
        sb.append(IMPORTACION_SERIALIZABLE).append(RETORNO_CARRO).append(RETORNO_CARRO);
        sb.append(ANOTACION_ENTITY).append(RETORNO_CARRO);
        if (named_query) {
            anotacion_named_01.append(ANOTACION_NAMEDNATIVEQUERY).append(PARENTESIS_IZQUIERDA).append(NAME).append(SIGNO_IGUAL);
            anotacion_named_01.append(COMILLA).append(nombre_clase).append(PUNTO).append(nombre_metodo).append(COMILLA).append(COMA).append(RETORNO_CARRO);
            anotacion_named_01.append(QUERY).append(SIGNO_IGUAL).append(COMILLA).append(consultaFinal).append(COMILLA).append(COMA);
            anotacion_named_01.append(RESULSETMAPPING).append(SIGNO_IGUAL).append(COMILLA).append(nombre_mapping).append(COMILLA).append(PARENTESIS_DERECHA);
            anotacion_named_01.append(RETORNO_CARRO);
            anotacion_named_01.append(ANOTACION_SQLRESULSETMAPPING).append(PARENTESIS_IZQUIERDA).append(NAME).append(SIGNO_IGUAL);
            anotacion_named_01.append(COMILLA).append(nombre_mapping).append(COMILLA).append(COMA);
            anotacion_named_01.append(ENTITIES).append(SIGNO_IGUAL).append(LLAVE_IZQUIERDA);
            anotacion_named_01.append(ANOTACION_ENTITYRESULT).append(PARENTESIS_IZQUIERDA).append(RETORNO_CARRO);
            anotacion_named_01.append(ENTITYCLASS).append(SIGNO_IGUAL).append(nombre_clase).append(PUNTO).append(CLASS).append(COMA);
            anotacion_named_01.append(FIELDS).append(SIGNO_IGUAL).append(LLAVE_IZQUIERDA).append(RETORNO_CARRO);
            anotacion_named_03.append(RETORNO_CARRO);
            anotacion_named_03.append(LLAVE_DERECHA);
            anotacion_named_03.append(PARENTESIS_DERECHA);
            anotacion_named_03.append(LLAVE_DERECHA);
            anotacion_named_03.append(PARENTESIS_DERECHA);
            anotacion_named_03.append(RETORNO_CARRO);
        }
        TypeInfoCache t = new TypeInfoCache((BaseConnection) cn, 0);
        for (Iterator<Metadata> it = listaCampos.iterator(); it.hasNext();) {
            Metadata metadata = it.next();
            if (nombre_campo_id.isEmpty()) {
                declaracion_variables.append(TABULADOR);
                declaracion_variables.append(ANOTACION_ID);
                declaracion_variables.append(RETORNO_CARRO);
                nombre_campo_id = "VACIO";
            } else {
                if (metadata.getNombre().trim().compareTo(nombre_campo_id) == 0) {
                    declaracion_variables.append(TABULADOR);
                    declaracion_variables.append(ANOTACION_ID);
                    declaracion_variables.append(RETORNO_CARRO);
                }
            }
            declaracion_variables.append(TABULADOR);
            declaracion_variables.append(PRIVATE).append(ESPACIO);
            declaracion_variables.append(t.getJavaClass(t.getPGType(metadata.getTipo_nombre())));
            declaracion_variables.append(ESPACIO);
            declaracion_variables.append(metadata.getNombre());
            declaracion_variables.append(PUNTO_COMA);
            declaracion_variables.append(RETORNO_CARRO);
            declaracion_getters.append(creaGetters(t.getJavaClass(t.getPGType(metadata.getTipo_nombre())), metadata.getNombre()));
            declaracion_setters.append(creaSetters(t.getJavaClass(t.getPGType(metadata.getTipo_nombre())), metadata.getNombre()));
            if (named_query) {
                anotacion_named_02.append(ANOTACION_FIELDRESULT).append(PARENTESIS_IZQUIERDA).append(NAME).append(SIGNO_IGUAL);
                anotacion_named_02.append(COMILLA).append(metadata.getNombre()).append(COMILLA).append(COMA);
                anotacion_named_02.append(COLUMN).append(SIGNO_IGUAL).append(COMILLA).append(metadata.getNombre()).append(COMILLA);
                anotacion_named_02.append(PARENTESIS_DERECHA);
                if (it.hasNext()) {
                    anotacion_named_02.append(COMA);
                }
            }
            anotacion_named_02.append(RETORNO_CARRO);
        }
        sb.append(anotacion_named_01).append(anotacion_named_02).append(anotacion_named_03);
        sb.append(CLASE).append(ESPACIO);
        sb.append(nombre_clase);
        sb.append(ESPACIO).append(SERIALIZABLE);
        sb.append(LLAVE_IZQUIERDA).append(RETORNO_CARRO);
        sb.append(declaracion_variables);
        sb.append(RETORNO_CARRO);
        sb.append(declaracion_getters);
        sb.append(declaracion_setters);
        sb.append(LLAVE_DERECHA);
//        System.out.println(sb.toString());
        /* *********************************************CODIGO DE AUTOGENERACION DE ENTIDAD */
    }

    private static String creaGetters(String tipo, String nombre_var) {
        StringBuilder sb = new StringBuilder();
        sb.append(TABULADOR).append(PUBLIC).append(ESPACIO);
        sb.append(tipo);
        sb.append(ESPACIO).append(GET);
        sb.append(nombre_var.substring(0, 1).toUpperCase());
        sb.append(nombre_var.substring(1));
        sb.append(PARENTESIS).append(LLAVE_IZQUIERDA).append(RETORNO_CARRO);
        sb.append(TABULADOR).append(TABULADOR).append(RETURN).append(ESPACIO);
        sb.append(nombre_var);
        sb.append(PUNTO_COMA).append(RETORNO_CARRO);
        sb.append(TABULADOR).append(LLAVE_DERECHA).append(RETORNO_CARRO);
        return sb.toString();
    }

    private static String creaSetters(String tipo, String nombre_var) {
        StringBuilder sb = new StringBuilder();
        sb.append(TABULADOR).append(PUBLIC).append(ESPACIO).append(VOID).append(ESPACIO);
        sb.append(SET);
        sb.append(nombre_var.substring(0, 1).toUpperCase());
        sb.append(nombre_var.substring(1));
        sb.append(PARENTESIS_IZQUIERDA);
        sb.append(tipo);
        sb.append(ESPACIO);
        sb.append(nombre_var);
        sb.append(PARENTESIS_DERECHA).append(LLAVE_IZQUIERDA).append(RETORNO_CARRO);
        sb.append(TABULADOR).append(TABULADOR);
        sb.append(THIS).append(PUNTO);
        sb.append(nombre_var);
        sb.append(SIGNO_IGUAL);
        sb.append(nombre_var);
        sb.append(PUNTO_COMA).append(RETORNO_CARRO);
        sb.append(TABULADOR).append(LLAVE_DERECHA).append(RETORNO_CARRO);
        return sb.toString();
    }
}

class Metadata {

    private String nombre;
    private String nombre_camel;
    private int tipo;
    private String tipo_nombre;

    public Metadata() {
    }

    public Metadata(String nombre, int tipo, String tipo_nombre) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.tipo_nombre = tipo_nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getTipo_nombre() {
        return tipo_nombre;
    }

    public void setTipo_nombre(String tipo_nombre) {
        this.tipo_nombre = tipo_nombre;
    }

    public void setNombre_camel(String nombre_camel) {
        this.nombre_camel = nombre_camel;
    }

    public String getNombre_camel() {
        return nombre_camel;
    }

    public String convierteNombreCamel(String variable) {
        StringTokenizer st = new StringTokenizer(variable, SUBGUION);
        StringBuilder sb = new StringBuilder();
        while (st.hasMoreTokens()) {
        }
        return "";
    }
}

class Constantes {

    public static final String SERIALIZABLE = "implements Serializable";
    public static final String CLASE = "public class";
    public static final String PRIVATE = "private";
    public static final String PUBLIC = "public";
    public static final String RETORNO_CARRO = "\n";
    public static final String TABULADOR = "\t";
    public static final String LLAVE_IZQUIERDA = "{";
    public static final String LLAVE_DERECHA = "}";
    public static final String PARENTESIS_IZQUIERDA = "(";
    public static final String PARENTESIS_DERECHA = ")";
    public static final String PARENTESIS = "()";
    public static final String SIGNO_IGUAL = " = ";
    public static final String ESPACIO = " ";
    public static final String PUNTO_COMA = ";";
    public static final String COMA = ",";
    public static final String PUNTO = ".";
    public static final String COMILLA = "\"";
    public static final String SUBGUION = "_";
    public static final String IMPORTACION_ID = "import jakarta.persistence.Id;";
    public static final String IMPORTACION_ENTITY = "import jakarta.persistence.Entity;";
    public static final String IMPORTACION_ENTITYRESULT = "import jakarta.persistence.EntityResult;";
    public static final String IMPORTACION_FIELDRESULT = "import jakarta.persistence.FieldResult;";
    public static final String IMPORTACION_SQLRESULTSETMAPPING = "import jakarta.persistence.SqlResultSetMapping;";
    public static final String IMPORTACION_NAMEDNATIVEQUERY = "import jakarta.persistence.NamedNativeQuery;";
    public static final String IMPORTACION_SERIALIZABLE = "import java.io.Serializable;";
    public static final String ANOTACION_ID = "@Id";
    public static final String ANOTACION_ENTITY = "@Entity";
    public static final String ANOTACION_SQLRESULSETMAPPING = "@SqlResultSetMapping";
    public static final String ANOTACION_ENTITYRESULT = "@EntityResult";
    public static final String ANOTACION_FIELDRESULT = "@FieldResult";
    public static final String ANOTACION_NAMEDNATIVEQUERY = "@NamedNativeQuery";
    public static final String NAME = "name";
    public static final String QUERY = "query";
    public static final String COLUMN = "column";
    public static final String ENTITIES = "entities";
    public static final String ENTITYCLASS = "entityClass";
    public static final String FIELDS = "fields";
    public static final String CLASS = "class";
    public static final String GET = "get";
    public static final String SET = "set";
    public static final String VOID = "void";
    public static final String RETURN = "return";
    public static final String THIS = "this";
    public static final String RESULSETMAPPING = "resultSetMapping";
}
