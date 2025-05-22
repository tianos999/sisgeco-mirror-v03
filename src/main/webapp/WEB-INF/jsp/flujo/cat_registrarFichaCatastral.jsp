<%-- 
    Document   : cat_registrarFichaCatastral
    Created on : 14/11/2017, 10:05:54 AM
    Author     : root
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divFichaCatastralRFC_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR FICHA CATASTRAL</p>
            <hr><div id="mensajeRFC_Cat" class="mensaje "><span class="lbinfo">COMPLETE LOS DATOS DE LA FICHA CATASTRAL</span></div><hr><br/>
            <div id="tabsFichaCatastralRFC_Cat" style="min-height: 200px" class="w98">
                <ul>
                    <li><a id="tFichaCatastralTabs1" href="#tFichaCatastralTab1">Identificaci&oacute;n</a></li>
                    <li><a id="tFichaCatastralTabs2" href="#tFichaCatastralTab2">Cliente</a></li>
                    <li><a id="tFichaCatastralTabs3" href="#tFichaCatastralTab3">Direcci&oacute;n Pred.</a></li>
                    <li><a id="tFichaCatastralTabs4" href="#tFichaCatastralTab4">Datos Predio</a></li>
                    <li><a id="tFichaCatastralTabs5" href="#tFichaCatastralTab5">Unid. Uso</a></li>
                    <li><a id="tFichaCatastralTabs6" href="#tFichaCatastralTab6">Medidor</a></li>
                    <li><a id="tFichaCatastralTabs7" href="#tFichaCatastralTab7">VMA</a></li>
                    <li><a id="tFichaCatastralTabs8" href="#tFichaCatastralTab8">Con. Agua</a></li>
                    <li><a id="tFichaCatastralTabs9" href="#tFichaCatastralTab9">Con. Desag&uuml;e</a></li>
                    <li><a id="tFichaCatastralTabs10" href="#tFichaCatastralTab10">Datos Compl.</a></li>
                    <li><a id="tFichaCatastralTabs11" href="#tFichaCatastralTab11">Croquis</a></li>
                </ul>
                <div id="tFichaCatastralTab1"><br/><c:import url="cat_fichaCatastralIdentificacion.jsp"/></div>
                <div id="tFichaCatastralTab2"><c:import url="cat_fichaCatastralCliente.jsp"/></div>
                <div id="tFichaCatastralTab3"><br/><c:import url="cat_fichaCatastralDireccion.jsp"/></div> 
                <div id="tFichaCatastralTab4"><br/><c:import url="cat_fichaCatastralPredio.jsp"/></div> 
                <div id="tFichaCatastralTab5"><br/><c:import url="cat_fichaCatastralUU.jsp"/></div> 
                <div id="tFichaCatastralTab6"><br/><c:import url="cat_fichaCatastralMedidor.jsp"/></div> 
                <div id="tFichaCatastralTab7"><br/><c:import url="cat_fichaCatastralVMA.jsp"/></div> 
                <div id="tFichaCatastralTab8"><br/><c:import url="cat_fichaCatastralConAgua.jsp"/></div> 
                <div id="tFichaCatastralTab9"><br/><c:import url="cat_fichaCatastralConDesague.jsp"/></div> 
                <div id="tFichaCatastralTab10"><br/><c:import url="cat_fichaCatastralComplemento.jsp"/></div> 
                <div id="tFichaCatastralTab11"><br/><c:import url="cat_fichaCatastralCroquis.jsp"/></div> 

                <input type="hidden" id="hddURLD_FCC" name="hddURLD_FCC" align="left" />
            </div><br/>
            <div class="tdIzq w95 ui-widget-content ui-corner-all">
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w30"></th>
                            <th class="w15"></th>
                            <th class="w30"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td colspan="2"><label class="lblBold">ENCUESTADOR</label></td>
                            <td colspan="2"><label class="lblBold">SUPERVISOR</label></td>
                        </tr>
                        <tr>
                            <td><label for="txtDniEncuestadorRFC_Cat">(*)DNI</label></td>
                            <td><label for="txtFechaEncuestaRFC_Cat">(*)FECHA</label></td>
                            <td><label for="txtDniSupervisorRFC_Cat">(*)DNI</label></td>
                            <td><label for="txtFechaSupervisionRFC_Cat">(*)FECHA</label></td>
                        </tr>
                        <tr>
                            <td>
                                <input type="text" id="txtDniEncuestadorRFC_Cat" name="txtDniEncuestadorRFC_Cat" class="tdCent textUpper" maxlength="8" style="width: 24%;" tabindex="1"/>
                                <input type="text" id="txtNombresEncuestadorRFC_Cat" name="txtNombresEncuestadorRFC_Cat" readonly style="width: 66%;"/>
                            </td>
                            <td>
                                <input type="text" id="txtFechaEncuestaRFC_Cat" name="txtFechaEncuestaRFC_Cat" class="w70 tdCent" placeholder="dd/mm/yyyy"/>
                            </td>
                            <td>
                                <input type="text" id="txtDniSupervisorRFC_Cat" name="txtDniSupervisorRFC_Cat" class="w20 tdCent textUpper" maxlength="8" style="width: 24%;"/>
                                <input type="text" id="txtNombresSupervisorRFC_Cat" name="txtNombresSupervisorRFC_Cat" readonly style="width: 66%;"/>
                            </td>
                            <td>
                                <input type="text" id="txtFechaSupervisionRFC_Cat" name="txtFechaSupervisionRFC_Cat" class="w70 tdCent" placeholder="dd/mm/yyyy"/>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="4">&nbsp;</td>
                        </tr>
                        <tr>
                            <td colspan="4">
                                <label class="lblBold w15" for="txtDniDigitadorRFC_Cat">DIGITADOR</label>
                                <input type="text" id="txtDniDigitadorRFC_Cat" name="txtDniDigitadorRFC_Cat" class="w15 tdCent textUpper" maxlength="8" readonly value="${usuarioLogueadoDNI}"/>
                                <input type="text" id="txtNombresDigitadorRFC_Cat" name="txtNombresDigitadorRFC_Cat" class="w70" readonly value="${usuarioLogueado}"/>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="4">&nbsp;</td>
                        </tr>
                        <tr>
                            <td colspan="4">
                                <label for="txtObservacionesRFC_Cat" class="lblBold">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;OBSERVACIONES:</label>                                
                            </td>
                        </tr>
                        <tr>
                            <td colspan="4" class="tdCent">
                                <textarea id="txtObservacionesRFC_Cat" name="txtObservacionesRFC_Cat" rows="5" class="w95 textUpper"></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="4">&nbsp;</td>
                        </tr>
                    </tbody>
                </table>                
            </div><br/>
            <div>
                <button type="button" id="btnGuardarRFC_Cat" name="btnGuardarRFC_Cat" title="REGISTRAR FICHA CATASTRAL">GUARDAR FICHA</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnImprimirRFC_Cat" name="btnImprimirRFC_Cat" title="IMPRIMIR FICHA CATASTRAL">IMPRIMIR FICHA</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnRegresarRFC_Cat" name="btnRegresarRFC_Cat" title="REGRESAR FORMULARIO INICIAL">REGRESAR</button>
            </div>
        </div>                
        <div>
            <input type="hidden"  id="txtHIdFlujoRFC_Cat" name="txtHIdFlujoRFC_Cat" value="${flowExecutionUrl}"  />
            <input type="hidden"  id="txtHNumInscripcionRFC_Cat" name="txtHNumInscripcionRFC_Cat" value="${numInscripcion}" />
            <input type="hidden"  id="txtHIdCorrFichaRFC_Cat" name="txtHIdCorrFichaRFC_Cat" />
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarRFC_Cat" ></div> 
<div id="dialog-ConfirmaQuitarUURFC_Cat" ></div> 
<div id="dialog-AsignarCategoriaNuevaUURFC_Cat"></div> 
<script type="text/javascript">   
    var fichaConSuministroRFC_Cat = false;
    var numUnidadusoNuevaRFC_Cat = 9999990;
    var numUnidadusoSeleccionadaRFC_Cat = 0;
    var idCategoriaNuevaRFC_Cat = "";
    var descCategoriaNuevaRFC_Cat = "";
    var fechaActual = '${fechaActual.getFecha()}';
    var auxNumHabitantes = "";
    var auxTipoUso = "";
    var auxPiso = "";
    var auxPuntosAgua = "";
    var auxComplemento = "";
    var listasTORFC_Cat = {
        listaProvincias: ${listaProvincias},
        listaTipoDoc: ${listaTipoDoc},
        listaTipoResponsable: ${listaTipoResponsable},
        listaEstadoPredio: ${listaEstadoPredio},
        listaTipoConstruccionPredio: ${listaTipoConstruccionPredio},
        listaTipoMaterialConstruccionPredio: ${listaTipoMaterialConstruccionPredio},
        listaTipoReservorioPredio: ${listaTipoReservorioPredio},
        listaTipoPiscinaPredio: ${listaTipoPiscinaPredio},
        listaTipoSuministro: ${listaTipoSuministro},
        listaTipoServicio: ${listaTipoServicio},
        listaZonas: ${listaZonas},
        listaVias: ${listaVias},
        listaManzanaMunicipal: ${listaManzanaMunicipal},
        listaDiametroMedidor: ${listaDiametroMedidor},
        listaEstadoMedidor: ${listaEstadoMedidor},
        listaMarcaMedidor: ${listaMarcaMedidor},
        listaLlavesPasoMedidor: ${listaLlavesPasoMedidor},
        listaSeguridadMedidor: ${listaSeguridadMedidor},
        listaPrescintoSeguridadMedidor: ${listaPrescintoSeguridadMedidor},
        listaSituacionConAgua: ${listaSituacionConAgua},
        listaDiametroConAgua: ${listaDiametroConAgua},
        listaMaterialConagua: ${listaMaterialConagua},
        listaMarcoTapaConAgua: ${listaMarcoTapaConAgua},
        listaUbicacionConCajaAgua: ${listaUbicacionConCajaAgua},
        listaMaterialCajaConAgua: ${listaMaterialCajaConAgua},
        listaMaterialesMarcoTapaConAgua: ${listaMaterialesMarcoTapaConAgua},
        listaEstadoMarcoTapaConAgua: ${listaEstadoMarcoTapaConAgua},
        listaExistenFugasConAgua: ${listaExistenFugasConAgua},
        listaNivelPresionConAgua: ${listaNivelPresionConAgua},
        listaDiametroConDesa: ${listaDiametroConDesa},
        listaUbicacionCajaConDesa: ${listaUbicacionCajaConDesa},
        listaMaterialCajaConDesa: ${listaMaterialCajaConDesa},
        listaMaterialTapaConDesa: ${listaMaterialTapaConDesa},
        listaEstadoTapaConDesa: ${listaEstadoTapaConDesa},
        listaEncuestadores: ${listaEncuestadores},
        listaSupervisores: ${listaSupervisores},
        listaCategoriasAto: ${listaCategoriasAto} ,
        listaTipoPropiedad : ${listaTipoPropiedad},
        listaSituacionPredio : ${listaSituacionPredio},
        listaTipoAbastecimientoAgua : ${listaTipoAbastecimientoAgua},
        listaTipoAlcantarillado : ${listaTipoAlcantarillado},
        listaTipoHuertoJardin : ${listaTipoHuertoJardin},
        listaPosicionMedidor : ${listaPosicionMedidor},
        listaTipoLocalizacion : ${listaTipoLocalizacion},
        listaRespuestaBasica : ${listaRespuestaBasica},
        listaCIIUFact : ${listaCIIUFact},
        listaSituacionCajaAgua : ${listaSituacionCajaAgua},
        listaEstadoCajaAgua : ${listaEstadoCajaAgua},
        listaEstadoCajaDesague : ${listaEstadoCajaDesague},
        listaTipoMaterialPista : ${listaTipoMaterialPista},
        usuarioProvincia: ${usuarioProvincia}, 
        usuarioDistrito: '${usuarioDistrito}',
        listaTipoObservacion: ${listaTipoObservacion}
    };
    $(document).ready(function(){
        inicializarRegistrarFichaCatastral();
    });    
</script>