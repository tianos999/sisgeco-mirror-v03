<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%> 
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="cat_registrarUniFamiliarDatSum">    
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">
                    REGISTRAR SUMINISTRO <c:out value="${datosSuministro.descTipoSuministro}"></c:out>
            </p>
            <div  id="mensajeRS_Cat" class="lbinfo mensaje"> COMPLETAR DATOS OBLIGATORIOS </div>
            <div id="tabs_regsum" style="min-height: 500px">
                <ul>
                    <li><a id="t_regsum_tabs_1" href="#t_reg_sum_tabs_1">Datos b&aacute;sicos</a></li>
                    <li><a id="t_regsum_tabs_2" href="#t_reg_sum_tabs_2">Titular suministro</a></li>
                    <li><a id="t_regsum_tabs_3" href="#t_reg_sum_tabs_3">Conexiones</a></li>
                    <c:if test="${datosSuministro.tipoSuministro ne 3}">
                        <li><a id="t_regsum_tabs_4" href="#t_reg_sum_tabs_4">Lista unidad de uso</a></li>
                        <li><a id="t_regsum_tabs_5" href="#t_reg_sum_tabs_5">Unidades de uso</a></li>
                    </c:if>  
                    <li><a id="t_regsum_tabs_6" href="#t_reg_sum_tabs_6">Secuencia de Lectura</a></li>
                    <li><a id="t_regsum_tabs_7" href="#t_reg_sum_tabs_7">Secuencia de Reparto</a></li>
                </ul>
                <div id="t_reg_sum_tabs_1"> <c:import  url="cat_registrarSuministroDatBasicos.jsp" /> </div>
                <div id="t_reg_sum_tabs_2"> <c:import  url="cat_registrarSuministroTitular.jsp" /> </div> 
                <div id="t_reg_sum_tabs_3"> <c:import  url="cat_registrarSuministroDatComp.jsp"/> </div>
                <c:if test="${datosSuministro.tipoSuministro ne 3}">
                    <div id="t_reg_sum_tabs_4"><c:import url="cat_registrarSuministroListUnidUso.jsp"></c:import> </div> 
                    <div id="t_reg_sum_tabs_5"><c:import url="cat_registrarSuministroUnidUso.jsp"></c:import> </div> 
                </c:if> 
                <div id="t_reg_sum_tabs_6"><br/><c:import url="cat_registrarSuministroSecuenciaLectura.jsp"></c:import> </div> 
                <div id="t_reg_sum_tabs_7"><br/><c:import url="cat_registrarSuministroSecuenciaReparto.jsp"></c:import> </div> 
                </div>
                <div align="center">
                    <br/>
                    <button type="button" id="btnGuardarSuministroRS_Cat" name="btnGuardarSuministroRS_Cat" tabindex="100" >GUARDAR SUMINISTRO</button>
                    <button type="button" id="btnCancelarSuministroRS_Cat" name="btnCancelarSuministroRS_Cat" >REGRESAR</button>
                    <input type="hidden" id="hddIdUnidUsoRS_Cat" name="hddIdUnidUsoRS_Cat" />
                    <input type="hidden" id="hddOpcionTitularRS_Cat" name="hddOpcionTitularRS_Cat" />
                    <input type="hidden" id="hddOpcionClienteUURS_Cat" name="hddOpcionClienteUURS_Cat" />
                    <input type="hidden" id="idFlujoRS_Cat" name="idFlujoRS_Cat" value="${flowExecutionUrl}" />                
            </div>
            <p></p>
        </div>
    </div>
</div>

<datalist id="datalistManzanasMuniRS_Cat" ></datalist>
            
<!--AQUI COMIENZA EL CODIGO DE LAS VENTANAS EMERGENTES-->
<div id="dialog-ConfirmaCancelarRS_Cat">
    <p></p><div id="msjCancelarRS_Cat" align="center"></div>
</div>
<div id="dialog-GuardoSuminRS_Cat"></div>

<div id="dialog-ConfirmaGuardarRS_Cat" >
    <p></p><div id="msjGuardoSumRS_Cat" align="center"></div>
    <p></p><div id="msjGuardoSumRS_Cat2">
        <input type='checkbox' id='chkASolServRS_Cat_Cat' name='chkASolServRS_Cat_Cat' /> 
        <label for='chkASolServRS_Cat_Cat'>Agregar solicitud de servicio para ingreso de medidor</label>
    </div>
</div>
<script type="text/javascript">   
    $(document).ready(function(){
        decodicarHTMLDatosSuministro();
        var datosCamposSuministro = null;
        var datosCamposPredio = null;
    <c:if test="${datosSuministro  eq null}"> 
            $('#tabs_regsum').tabs({disabled:[0,1,2,3]});
            $("#mensajeRS_Cat").html("<span class='lbFracaso'>${mensaje}</span>")
    </c:if>                   
    <c:if test="${dataCamposSuministro ne null}" > 
            datosCamposSuministro = ${dataCamposSuministro};
    </c:if>
    <c:if test="${dataCamposPredio ne null}" >
            datosCamposPredio = ${dataCamposPredio};
    </c:if>    
    <c:if test="${datosSuministro ne null}">  
            var datosSuministro = JSON.parse('${objDatosSuministro}');            
            inicia_registrarSuministro_Cat(datosSuministro, '${fechaActual.getFecha()}', datosCamposSuministro,datosCamposPredio);      
            setTimeout(function(){                
                try{
                    cargarListasRS_Cat(${listaTipoResponsableDatSum}, ${listaTipoDocumentoDatSum}, ${listaProvincias}, ${listaTipoOrigenDatSum} , 
                        '${datosSuministro.origenConexionPadre}', ${listaTipoConsumoDatSum}, ${listaCategoriasDatSum}, ${listaRutasLectura}, 
                        ${listaRutasReparto},${listaTipoConsumoUU}, ${listaManzanaMunicipal});
                    cargarDatosSuministroRS_Cat();
                }catch(ex){
                    $("#mensajeRS_Cat").html(msjErrorJSONData);
                    return;
                }        
            } , T_SMALL );    
    </c:if>
 
        });                                        
</script>
