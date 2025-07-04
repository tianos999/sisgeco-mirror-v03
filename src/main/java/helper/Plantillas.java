/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

/**
 *
 * @author christian
 */
public class Plantillas {
    
    public static String obtenerPlantillaOficioRemision(String usuario,Long numResolucion,Integer anioResolucion,String inicialZonal,String fechaReclamo, String descReclamo,Long numNegociacion){
        return "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Tengo a bien de dirigirme a usted, a fin de hacerle llegar mis saludos y as&iacute; mismo hacerle llegar el expediente presentado por el Usuario: "
                +usuario+", Cliente Titular del Servicio, contra la Resoluci&oacute;n No "+String.format("%08d", numResolucion)+"-"+anioResolucion+"-EPS GRAU SA-Z"
                +inicialZonal+"-CC, que declara infundado el Reclamo presentado el "+fechaReclamo+" por "+descReclamo+"<br/><br/>"
                +"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;De acuerdo al procedimiento de Reclamos aprobado con Resoluci&oacute;n del Consejo Directivo Nro 066-2006-SUNASS-CD, se realizá la Negociaci&oacute;n Nro "
                +String.format("%08d", numNegociacion)+" la misma que se levant&oacute; en controversia.<br/><br/>"
                +"<div id=\"txtDescipcionOficRemiRRA_Mac\" contenteditable=\"true\" style=\"line-height: 1.5; font-size: 8pt; text-align: justify;\" tabindex=\"1\">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
                + "<span style=\"color: red; font-size: 8pt;\">INGRESE DESCRIPCI&Oacute;N SOBRE LA APELACI&Oacute;N</span></div><br/>"
                + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Sin otro particular es propicia la ocasión para expresarle mi consideraci&oacute;n y estima.<br/><br/>"
                + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Atentamente,";
    }
    
    public static String obtenerPlantillaCuerpoCartaMunicipalidadRoturaPavimento(String usuario,String direccion,Long numInscripcion){
        return "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Que al amparo de la Ley Nro 26338(Ley General de Saneamiento), la EPS GRAU S.A. se encuentra exonerada del trámite de autorización establecido el TUPA de la "
                + "Municipalidad y del derecho correspondiente , debido a que el artículo 3 de la antes mencionada, establece que los servicio de saneamiento constituyen servicios "
                + "de necesidad y utilidad pública y de preferente interés nacional. Así mismo el articulo 49 de la mencionada ley, establece que las entidades prestadoras "
                + "sujetándose a las disposiciones específicas que establecen el reglamento de esta ley, están facultadas para usar el titulo gratuito el suelo, "
                + "subsuelo, y los aires de aminos, calles, plazas y demás bienes de uso público así como cruzar ríos, puentes y vías férreas. Y por su parte el artículo 3 "
                + "del Decreto Supremo Nro 09-95-PRES (Reglamento de la Ley General de Servivioc de Saneamiento) establece que, las autoridades, bajo responsabilidad, "
                + "estan obligadas a cumplir y hacer cumplir las normas relativas a la prestación de servicios de saneamineto, esablecidas en la ley general "
                + "y en el presente reglamento.<br><br> El Decreto Supremo Nro 013-98-PRES, norma que modifica y precisa las disposiciones del D.S. 09-95-PRES, "
                + "de fecha 19 de septiembre de 1998, establece en su artículo 3 que la EPS "
                + "<u>previa notificación o ante el juez de paz, de ser el caso, a la Municipalidad, Distrital o Entidad correspondiente</u>, tendrán  derecho a ocupar "
                + "y usar gratuitamente cualesquiera de los bienes a que se refiere el artículo 49 de la Ley General, que fueran requeridos para la reubicacion y ejecucion "
                + "de las obras e instalaciones necesarias para la prestacion del servicio, sin el requisito de licencia de construcción.<br><br> Ello no significa, que por cierto "
                + "la EPS GRAU S.A. no deba asumir los gastos que impliquen la reparacion de los daños causados (gastos que no deben equipararse con el pago de derecho alguno "
                + "por rotura de pavimento y/o cualquier otra obra que la EPS GRAU S.A. realice en el cumplimiento de sus actividades), puesto que la misma norma establece que constituye "
                + "obligacion de GRAU S.A., asumir el costo de las reparaciones el monto del resarcimiento.<br><br> Las normas anteriormente mencionadas, regulan pues, el tratamiento legal "
                + "que deben seguir la EPS, para la ubicación y ejecución de las obras e instalaciones necesarias para la prestación de servicio de saneamiento."
                + "<br><br> Por lo expuesto y sujetos a la normatividad vigente, hacemos se su conocimiento que con nuestro personal técnico se realizará los siguientes trabajos:"
                + "<br><br> LIMPIEZA CORPORATION-CORTES-FUGAS-MANTENIMIENTO EN RED MATRIZ, CONEXIONES NUEVAS DE AGUA Y DESAGUE EN PISTA-VEREDA DE CONCRETO-BLOQUETAS Y/O ASFALTO.<br><br>NOMBRE : "
                +usuario+"<br>DIRECCION : "+direccion+"<br>CODIGO : "
                +(numInscripcion!=null?numInscripcion:"");
    }
    public static String obtenerPlantillaCuerpoCartaGeneral(){
        return "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Es grato dirigirme a usted, para participarle el saludo institucional de EPS GRAU S.A. y al mismo tiempo manifestarle que, *** (Agregar descripción sobre la carta).<br><br>"
                + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Sin otro particular es propicia la ocasión para expresarle mi consideración y estima.<br><br>"
                + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Atentamente,";
    }
    
    public static String obtenerPlantillaCuerpoCartaCambioCategoria(Long numInscripcion){
        return "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Es grato dirigirme a usted, para hacer de su conocimiento que, en el proceso "
                + "de actualización catastral que viene desarrollando nuestra Entidad, se ha observado que el predio a cargo de vuestra representada cuenta "
                + "con una conexión de agua potable asignada con código "+(numInscripcion!=null?numInscripcion:"")+" que corresponde al uso de vivienda."
                + "<br>Teniendo en cuenta que el predio funciona( <input type='text' class='place_color_red' placeholder='INGRESE NEGOCIO'/>) a partir del siguiente mes se "
                + "procederá a cambiar la tarifa que corresponde a su categoría, la misma que es Comercial, De la R.C.D No 044-2012-SUNASS-CD.<br><br>"
                + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Sin otro particular, quedo de usted.<br><br>"
                + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Atentamente,";
    }
    
}
