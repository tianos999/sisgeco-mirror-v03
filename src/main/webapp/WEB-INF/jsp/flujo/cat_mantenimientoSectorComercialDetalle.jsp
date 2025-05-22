<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div class="toggler" >
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p id="title_MSCD_Cat" class="titulo1 ui-widget-header ui-corner-all" id="tituloMSC_CAT">MANTENIMIENTO DE SECTOR COMERCIAL</p>
        <hr/>
        <div class="mensaje" id="mensajeMSCD_Cat" >
            <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
        </div> 
        <hr/>
        <p></p>
        <table  class="w50" cellspacing="3">
            <thead>
                <tr>
                    <th class="w25"></th><th class="w20"></th><th class="w60"></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td >(*)PROVINCIA</td>
                    <td>
                        <input type="text" id="txtIdProvinciaMSCD_Cat" name="txtIdProvinciaMSCD_Cat" class="w95 tdCent"
                               <c:if test="${sector ne null}">value="${sector.idProvincia}" disabled </c:if>>
                        </td>
                        <td>
                            <input type="text" id="txtDescProvinciaMSCD_Cat" name="txtDescProvinciaMSCD_Cat" class="w95 "
                            <c:if test="${sector ne null}"> value="${sector.provincia}" disabled </c:if>
                            <c:if test="${sector eq null}"> readonly </c:if> >
                        </td>
                    </tr>
                    <tr>
                        <td>(*)DISTRITO</td>
                        <td>
                            <input type="text" id="txtIdDistritoMSCD_Cat" name="txtIdDistritoMSCD_Cat" class="w95 tdCent"
                            <c:if test="${sector ne null}"> value="${sector.idDistrito}" disabled </c:if>>
                        </td>
                        <td>
                            <input type="text" id="txtDescDistritoMSCD_Cat" name="txtDescDistritoMSCD_Cat" class="w95"
                            <c:if test="${sector ne null}"> value="${sector.distrito}"disabled </c:if>
                            <c:if test="${sector eq null}"> readonly </c:if>>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)DESCRIPCI&Oacute;N</td>
                        <td colspan="2">
                            <input name="txtDescripcionMSCD_Cat" id="txtDescripcionMSCD_Cat" maxlength="50" class="w97 textUpper" value="<c:out value="${sector.descripcion}" default=""/>"> <!--onkeydown="return permiteOnkeyDown(event,'num_car');"-->
                    </td>
                </tr>
            </tbody>
        </table>
        <br/>
        <div>
            <button type="button" id="btnGuardarSectorMSCD_Cat" name="btnGuardarSectorMSCD_Cat" >GUARDAR</button>
            <button type="button"  id="btnEliminarSectorMSCD_Cat" name="btnEliminarSectorMSCD_Cat">ELIMINAR</button>                
            <button type="button"  id="btnCancelarSectorMSCD_Cat" name="btnCancelarSectorMSCD_Cat" >REGRESAR</button>
            <input type="hidden" name="idFlujoMSCD_Cat" id="idFlujoMSCD_Cat" value="${flowExecutionUrl}" />
        </div>
        <div id="dialog-ConfirmaGuardarSectorMSCD_Cat">
        </div>
        <div id="dialog-ConfirmaModificarSectorMSCD_Cat">
        </div>
        <div id="dialog-ConfirmaEliminarSectorMSCD_Cat">
        </div>
    </div>
</div>
<script type="text/javascript">
    //inicializar_cat_mantenimientoSectorComercialDetalle('${sector}',${usuarioProvincia},${usuarioDistrito},'${usuarioZonal}','${listaProvincias}');
    
    $("#btnGuardarSectorMSCD_Cat").button(); 
    $("#btnEliminarSectorMSCD_Cat").button();    
    $("#btnCancelarSectorMSCD_Cat").button();
    estilizaBoton("#btnGuardarSectorMSCD_Cat",BTN.GUARDAR);
    estilizaBoton("#btnCancelarSectorMSCD_Cat",BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnEliminarSectorMSCD_Cat",BTN.ELIMINAR);
    <c:if test="${sector eq null}">
        $("#tituloMSC_CAT").html("NUEVO SECTOR COMERCIAL");
        $("#btnEliminarSectorMSCD_Cat").button("option","disabled",true);
        cargaDataAutoComp(${listaProvincias}, "#txtIdProvinciaMSCD_Cat", "#txtDescProvinciaMSCD_Cat", "#txtIdDistritoMSCD_Cat",
        function(idProvincia){
            obtenerDistritos(idProvincia, "${usuarioDistrito}", "#txtIdDistritoMSCD_Cat", "#txtDescDistritoMSCD_Cat", "#txtDescripcionMSCD_Cat");
        }
    );
        var dataAutoSeleccionaProvinciaDistrito = {
            usuarioProvincia:${usuarioProvincia},
            usuarioDistrito: ${usuarioDistrito},
            usuarioZonal: "${usuarioZonal}",
            idCompProvincia : "#txtIdProvinciaMSCD_Cat",
            descCompProvincia : "#txtDescProvinciaMSCD_Cat",
            idCompDistrito : "#txtIdDistritoMSCD_Cat",
            descCompDistrito : "#txtDescDistritoMSCD_Cat",
            idCompSiguiente : "#txtDescripcionMSCD_Cat"
        }
        autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
        verificarCambiosAC("#txtIdProvinciaMSCD_Cat", ["#txtDescProvinciaMSCD_Cat", "#txtIdDistritoMSCD_Cat", "#txtDescDistritoMSCD_Cat"]);
        verificarCambiosAC("#txtIdDistritoMSCD_Cat", ["#txtDescDistritoMSCD_Cat"]);
    </c:if>
        saltoSiguiente("#txtDescripcionMSCD_Cat", "#btnGuardarSectorMSCD_Cat");
        $("#btnEliminarSectorMSCD_Cat").click(function(){<c:if test="${sector ne null}">$("#dialog-ConfirmaEliminarSectorMSCD_Cat").dialog("open");</c:if>});        
        $("#btnCancelarSectorMSCD_Cat").click(function(){cargaDinamicoComercial($("#idFlujoMSCD_Cat").val(), "accionAdministrarSectorComercial", "#divPadreSectorMSC_Cat");});    
        $("#btnGuardarSectorMSCD_Cat").click(function(){
            var data=[];
    <c:if test="${sector eq null}">data.push({id:"#txtIdProvinciaMSCD_Cat", descripcion:"PROVINCIA"});
                data.push({id:"#txtIdDistritoMSCD_Cat", descripcion:"DISTRITO"});
    </c:if>        
                data.push({id:"#txtDescripcionMSCD_Cat", descripcion:"DESCRIPCI&Oacute;N_SECTOR"});
                var mensaje = evaluarCamposVacios(data);
                if($.trim(mensaje).length!==0){$("#mensajeMSCD_Cat").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>"); $("#txtIdProvinciaMSCD_Cat").focus();}
                else{$("#dialog-ConfirmaGuardarSectorMSCD_Cat").dialog("open");}                           
            });
    
            function guardarSector_Cat(){
                var data = new Object();
                data.idProvincia=<c:if test="${sector ne null}">${sector.idProvincia}</c:if><c:if test="${sector eq null}">$("#txtIdProvinciaMSCD_Cat").val()</c:if>;
                data.idDistrito=<c:if test="${sector ne null}">${sector.idDistrito}</c:if><c:if test="${sector eq null}">$("#txtIdDistritoMSCD_Cat").val()</c:if>;        
                data.descripcion=$("#txtDescripcionMSCD_Cat").val();
                data.idSector=<c:if test="${sector ne null}">${sector.idSector}</c:if><c:if test="${sector eq null}">""</c:if>;        
                ajaxGeneral("guardarSectorComercial.htm", data,function(){
                    $("#mensajeMSCD_Cat").html("<span class='lbinfo2'>Guardando...</span>");
                    $("#btnGuardarSectorMSCD_Cat").button('option','disabled',true);
                    adcoui("#btnCancelarSectorMSCD_Cat",false);
                }, function(datar){
                    ejecutarSuccessDefault(datar, function(msg,data){
                        $("#mensajeMSCD_Cat").html(msg);
                        setTimeout(function(){                    
                            cargaDinamicoComercial($("#idFlujoMSCD_Cat").val(), "accionAdministrarSectorComercial", "#divPadreSectorMSC_Cat");
                        }, 1000);
                    }, function(msg){
                        $("#mensajeMSCD_Cat").html(msg); 
                        $("#txtDescripcionMSCD_Cat").focus();
                        $("#btnGuardarSectorMSCD_Cat").button('option','disabled',true);
                    }, function(msg){
                        $("#mensajeMSCD_Cat").html(msg);                
                        $("#btnGuardarSectorMSCD_Cat").button("option","disabled",false);
                    });            
                }, function(jqXHR, textStatus, errorThrown){
                    $("#mensajeMSCD_Cat").html(errorThrown);            
                    $("#btnGuardarSectorMSCD_Cat").button('option','disabled',false);
                }, function(){
                    $("#btnEliminarSectorMSCD_Cat").button('option','disabled',true);
                    $("#btnGuardarSectorMSCD_Cat").button('option','disabled',true);
                });
            }
            
    <c:if test="${sector ne null}">
        function eliminarSector_Cat(){
            var data = new Object();
            data.idProvincia = ${sector.idProvincia};
            data.idDistrito = ${sector.idDistrito};
            data.idSector=${sector.idSector};
            var exito = false;
            ajaxGeneral("eliminarSectorComercial.htm", data,
            function(){
                $("#mensajeMSCD_Cat").html("<span class='lbinfo'>Eliminando...</span>");
                $("#btnEliminarSectorMSCD_Cat").button('option','disabled',!exito);$("#btnGuardarSectorMSCD_Cat").button('option','disabled',!exito);$("#btnCancelarSectorMSCD_Cat").button('option','disabled',!exito);
            },function(datar){
                ejecutarSuccessDefault(datar, 
                function(mensaje,data){
                    $("#mensajeMSCD_Cat").html(mensaje);exito=true;
                    setTimeout(function(){cargaDinamicoComercial($("#idFlujoMSCD_Cat").val(), "accionAdministrarSectorComercial", "#divPadreSectorMSC_Cat");}, T_NORMAL);
                },function(mensaje){$("#mensajeMSCD_Cat").html(mensaje);
                },function(mensaje){$("#mensajeMSCD_Cat").html(mensaje);}
            );
            },function(jqXHR, textStatus, errorThrown){
                $("#mensajeMSCD_Cat").html(errorThrown);
            },function(){
                $("#btnEliminarSectorMSCD_Cat").button('option','disabled',exito);$("#btnGuardarSectorMSCD_Cat").button('option','disabled',exito);$("#btnCancelarSectorMSCD_Cat").button('option','disabled',exito);
                if(!exito){$("#txtDescripcionMSCD_Cat").focus();}
            }
        );
        }
    </c:if>
        
        function crearComponentesMSCD_Cat(){
            crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarSectorMSCD_Cat", null,
            function(){ guardarSector_Cat(); },null,"&#191; ESTA SEGURO QUE DESEA GUARDAR EL SECTOR COMERCIAL?");        
            crearDialogMensajeConfirmacion("#dialog-ConfirmaModificarSectorMSCD_Cat", null,
            function(){ modificarSector_Cat(); },null,"&#191; ESTA SEGURO QUE DESEA MODIFICAR EL SECTOR COMERCIAL?");
        <c:if test="${sector ne null}">crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarSectorMSCD_Cat", null,
                function(){ eliminarSector_Cat(); },null,"&#191; ESTA SEGURO QUE DESEA ELIMINAR EL SECTOR COMERCIAL?");</c:if>
            }
            
            $(document).ready(function() {
                //after_ready_cat_mantenimientoSectorComercialDetalle('${sector}','${sector.idProvincia}','${sector.idDistrito}','${sector.idSector}');
                after_ready_cat_mantenimientoSectorComercialDetalle();
                //crearComponentesMSCD_Cat();
                //        <c:if test="${sector ne null}">$("#txtDescripcionMSCD_Cat").focus();</c:if>
                //        <c:if test="${sector eq null}">$("#txtIdProvinciaMSCD_Cat").focus();</c:if>        
            });   
</script>
