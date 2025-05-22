<%-- 
    Document   : cas_registrarOcurrencia
    Created on : 16/06/2011, 09:00:11 AM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div id="divRegNot">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR NOTIFICACI&Oacute;N</p>
            <div style="height: 10px"><label id="msjGuardaRegNot_CAS"></label></div>
            <form name="formRegNot" id="formRegNot" >
                <table border="0" width="100%" cellspacing="5" align="center">
                    <thead>
                        <tr>
                            <th width="100%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>
                                <table border="0" width="75%" align="center">
                                    <caption style="width:75%;"> <div align="left"> <B>DATOS DE ACCI&Oacute;N</B></div><hr></caption>
                                    <thead>
                                        <tr>
                                            <th width="20%"></th>
                                            <th width="80%"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td> <label for="txtIdAreaRegNot_CAS">&Aacute;REA</label></td>
                                            <td> 
                                                <input type="text" name="txtIdAreaRegNot_CAS" value="" id="txtIdAreaRegNot_CAS" size="5" maxlength="5" class="textUpper"/>
                                                <input type="text" name="txtDescAreaRegNot_CAS" value="" id="txtDescAreaRegNot_CAS" size="20" readonly="true"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtIdAccionRegNot_CAS">ACCI&Oacute;N</label></td>
                                            <td> 
                                                <input type="text" name="txtIdAccionRegNot_CAS" id="txtIdAccionRegNot_CAS" value="" size="5" maxlength="5" class="textUpper"/>
                                                <input type="text" name="txtDescAccionRegNot_CAS" id="txtDescAccionRegNot_CAS" value="" size="60" readonly="true"/>
                                            </td>                                      
                                        </tr>
                                        <tr>
                                            <td> <label for="txtFechaRegNot_CAS">FECHA</label></td>
                                            <td>
                                                <input type="text" name="txtFechaRegNot_CAS"  id="txtFechaRegNot_CAS" value="" size="12" maxlength="10" readonly="true"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtObsRegNot_CAS">OBSERVACI&Oacute;N</label></td>
                                            <td>
                                                <textarea name="txtObsRegNot_CAS" id="txtObsRegNot_CAS" rows="2" cols="65" class="textUpper" onkeydown="return permiteOnkeyDown(event,'num_car');" ></textarea>                                            
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                        </tr>                        
                        <tr>
                            <td  align="center">
                                <div id="tabs_RegNot_CAS" style="width: 80%">
                                    <ul>
                                        <li><a id="tab_RegNot_1" href="#tab_RegNot-1">Individual</a></li>
                                        <li><a id="tab_RegNot_2" href="#tab_RegNot-2">Masivo</a></li>
                                    </ul>
                                    <div id="tab_RegNot-1" style="height: 170px">
                                        <table border="0" width="95%" align="center">
                                            <caption style="width:95%;"> <div align="left"> <B>INDIVIDUAL-DATOS DEL CLIENTE</B></div><hr></caption>
                                            <thead>
                                                <tr>
                                                    <th width="20%"></th>
                                                    <th width="80%"></th>
                                                </tr>
                                            </thead>
                                            <tbody>                                   
                                                <tr >
                                                    <td> <label for="txtNumInsRegNot_CAS">SUMINISTRO</label></td>
                                                    <td style="height: 30px">
                                                        <input type="text" name="txtNumInsRegNot_CAS" id="txtNumInsRegNot_CAS" value="" size="15" maxlength="8" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                                        <label for="txtNumInsRegNot_CAS" id="msjBuscaRegNot_CAS"></label>
                                                        <input type="button" id="btnReloadNumInsRegNot_CAS" value="Buscar Otro"/>
                                                    </td>
                                                </tr>
                                                <tr>
                                                    <td> <label for="txtNombreRegNot_CAS">NOMBRE</label></td>
                                                    <td><input type="text" name="txtNombreRegNot_CAS" id="txtNombreRegNot_CAS" value="" size="65" readonly="true"/></td>
                                                </tr>
                                                <tr>
                                                    <td> <label for="txtDirRegNot_CAS">DIRECCI&Oacute;N</label></td>
                                                    <td><input type="text" name="txtDirRegNot_CAS" id="txtDirRegNot_CAS" value="" size="65" readonly="true" /></td>
                                                </tr>
                                                <tr>
                                                    <td> <label for="txtCodCatRegNot_CAS">COD. CATASTRAL</label></td>
                                                    <td><input type="text" name="txtCodCatRegNot_CAS" id="txtCodCatRegNot_CAS" value="" size="15" readonly="true"/></td>
                                                </tr>
                                                <tr>
                                                    <td> <label for="txtNumSolRegNot_CAS">N&deg; SOLICITUD</label></td>
                                                    <td><input type="text" name="txtNumSolRegNot_CAS" id="txtNumSolRegNot_CAS" value="" size="15" maxlength="10" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                                                </tr>
                                            </tbody>
                                        </table> 
                                    </div>
                                    <div id="tab_RegNot-2" style="height: 190px">
                                        <table border="0" width="95%" align="center">                                            
                                            <thead>
                                                <tr>
                                                    <th width="100%"></th>                                                    
                                                </tr>
                                            </thead>
                                            <tbody>                                   
                                                <tr>
                                                    <td>
                                                        <div id="mensaje_TablaSumRegNot_CAS" style="width:90%; height: 25px; "></div>
                                                        <div id="tabla_SumRegNot_CAS"></div>                                                        
                                                    </td>                                                                                                    
                                                </tr>                                                
                                            </tbody>
                                        </table>
                                    </div>
                                </div>               
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div style="height: 5px"></div>
                            </td> 
                        </tr>
                        <tr>
                            <td align="center">
                                <input type="button" value="GUARDAR" id="btnGuardarRegNot_CAS" name="btnGuardarRegNot_CAS" />
                                <input type="button" value="LIMPIAR" id="btnLimpiarRegNot_CAS" name="btnLimpiarRegNot_CAS" />
                                <input type="reset" value="LIMPIAR"  id="btnLimpiarRegNot" name="btnLimpiarRegNot_CAS" />
                                <input type="button" value="CANCELAR" id="btnCancelarRegNot_CAS" name="btnCancelarRegNot_CAS" />                                                           

                            </td> 
                        </tr>  
                    </tbody>
                </table>
            </form>
        </div>
    </div>


    <div id="dialog-ConfirmaCancelarRegNot" title="MENSAJE DE CONFIRMACI&Oacute;N">
        <p align="center" id="msjConfirmaCancelarRegNot"></p>
    </div>

    <div id="dialog-SubeArchivoRegNot" title="IMPORTAR SUMINISTROS">    
        <div style="height: 20px" align="center"><label id="msjSubeArchivoRegNot_CAS"></label></div>
        <div><input type="text" id="flujoreg_not_mas_cas" value="${flowExecutionUrl}" /></div>
            <form:form modelAttribute="subirFicheroSum" method="post" enctype="multipart/form-data">
            <table width="95%" align="center">
                <thead>
                    <tr>
                        <th width="80%"></th>
                        <th width="20%"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td colspan="2" align="center">
                            <form:input id="archivoSubirFicheroSum" path="archivoSubirFicheroSum" type="file" value="Elegir Archivo"/>                        
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2" align="center">
                            &nbsp;
                        </td>
                    </tr> 
                    <tr>
                        <td colspan="2" align="center">
                            <input type="button" id="btnImportarMasRegNot_CAS" name="" value="IMPORTAR" />
                            <input type="button" id="btnCancelarMasRegNot_CAS" name="" value="CANCELAR" />
                        </td>
                    </tr> 
                </tbody>
            </table>
        </form:form>

    </div>

    <div id="dialog-AddSumRegNot" title="AGREGAR SUMINISTRO">
        <div style="height: 20px" align="center"><label id="msjAddSumMasRegNot_CAS"></label></div>
        <form name="formMasRegNot" id="formMasRegNot" >        
            <table border="0" width="95%" align="center">
                <caption style="width:95%;"> <div align="left"> <B>INDIVIDUAL-DATOS DEL CLIENTE</B></div><hr></caption>
                <thead>
                    <tr>
                        <th width="20%"></th>
                        <th width="80%"></th>
                    </tr>
                </thead>
                <tbody>                                   
                    <tr >
                        <td> <label for="txtNumInsMasRegNot_CAS">SUMINISTRO</label></td>
                        <td style="height: 30px">
                            <input type="text" name="txtNumInsMasRegNot_CAS" id="txtNumInsMasRegNot_CAS" value="" size="15" maxlength="8" onkeydown="return permiteOnkeyDown(event,'num');"/>
                            <label for="txtNumInsMasRegNot_CAS" id="msjBuscaMasRegNot_CAS"></label>
                            <input type="button" id="btnReloadNumInsMasRegNot_CAS" value="Buscar Otro"/>
                        </td>
                    </tr>
                    <tr>
                        <td> <label for="txtNombreMasRegNot_CAS">NOMBRE</label></td>
                        <td><input type="text" name="txtNombreMasRegNot_CAS" id="txtNombreMasRegNot_CAS" value="" size="65" readonly="true"/></td>
                    </tr>
                    <tr>
                        <td> <label for="txtDirMasRegNot_CAS">DIRECCI&Oacute;N</label></td>
                        <td><input type="text" name="txtDirMasRegNot_CAS" id="txtDirMasRegNot_CAS" value="" size="65" readonly="true" /></td>
                    </tr>
                    <tr>
                        <td> <label for="txtCodCatMasRegNot_CAS">COD. CATASTRAL</label></td>
                        <td><input type="text" name="txtCodCatMasRegNot_CAS" id="txtCodCatMasRegNot_CAS" value="" size="15" readonly="true"/></td>
                    </tr>
                    <tr>
                        <td> <label for="txtNumSolMasRegNot_CAS">N&deg; SOLICITUD</label></td>
                        <td><input type="text" name="txtNumSolMasRegNot_CAS" id="txtNumSolMasRegNot_CAS" value="" size="15" maxlength="10" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                    </tr>
                </tbody>
            </table>        
        </form>
    </div>
</div>

<script>
    
    $("#btnGuardarRegNot_CAS").button();
    $("#btnLimpiarRegNot_CAS").button();    
    $("#btnCancelarRegNot_CAS").button();  
    $("#btnReloadNumInsRegNot_CAS").button();  
    $("#btnReloadNumInsMasRegNot_CAS").button();  
    $("#btnImportarMasRegNot_CAS").button();  
    $("#btnCancelarMasRegNot_CAS").button();  
    
    $("#btnImportarMasRegNot_CAS").click(function(){
        $("#msjSubeArchivoRegNot_CAS").html("");                    
        var file = $("#archivoSubirFicheroSum").val();
        var isXls=file.lastIndexOf(".xls");
        var isXlsx=file.lastIndexOf(".xlsx"); 
        if(file.length>0){
            if(isXls>-1 ||isXlsx>-1)
                subidmeFicheroSum();
            else
                $("#msjSubeArchivoRegNot_CAS").html("<span class='lbFracaso'> NO ES UN FORMATO ACEPTADO (XLS, XLSX). </span>");
        }else{
            $("#msjSubeArchivoRegNot_CAS").html("<span class='lbFracaso'> ELIJA UN ARCHIVO </span>");
        }                
    });
    
    $("#btnCancelarMasRegNot_CAS").click(function(){
        $( "#dialog-SubeArchivoRegNot").dialog( "close" );
    });
    
    $("#btnLimpiarRegNot_CAS").click(function(){    
        $("#btnLimpiarRegNot").click();
        $("#btnReloadNumInsRegNot_CAS").click();
        $("#btnReloadNumInsMasRegNot_CAS").click();  
        $("#msjGuardaRegNot_CAS").html("");
        $("#msjBuscaRegNot_CAS").html("");
        $("#txtIdAreaRegNot_CAS").focus();
        var fecha=new Date();
        $("#txtFechaRegNot_CAS").val(fecha.getDate()+"/"+(fecha.getMonth()+1)+"/"+fecha.getFullYear());        
    });
    
    $("#btnCancelarRegNot_CAS").click(function(){
        $( "#dialog-ConfirmaCancelarRegNot" ).dialog('open');        
    });
    
    $("#btnReloadNumInsRegNot_CAS").click(function(){

        $("#txtNumInsRegNot_CAS" ).val("");
        $("#txtNombreRegNot_CAS" ).val("");
        $("#txtDirRegNot_CAS" ).val("");
        $("#txtCodCatRegNot_CAS" ).val("");
        $("#btnReloadNumInsRegNot_CAS").hide(250);
        $("#txtNumInsRegNot_CAS").attr("readonly",false);
        $("#txtNumInsRegNot_CAS").unbind();
        eventotxtNumInsRegNot_CAS();
        $("#txtNumInsRegNot_CAS" ).focus();
    });
    
    $("#btnReloadNumInsMasRegNot_CAS").click(function(){
        $("#txtNumInsMasRegNot_CAS" ).val("");
        $("#txtNombreMasRegNot_CAS" ).val("");
        $("#txtDirMasRegNot_CAS" ).val("");
        $("#msjBuscaMasRegNot_CAS" ).html("");
        
        $("#txtCodCatMasRegNot_CAS" ).val("");        
        $("#btnReloadNumInsMasRegNot_CAS").hide(250);
        $("#txtNumInsMasRegNot_CAS").attr("readonly",false);
        $("#txtNumInsMasRegNot_CAS").unbind();
        eventotxtNumInsMasRegNot_CAS();
        $("#txtNumInsMasRegNot_CAS" ).focus();
    });     

    $("#btnGuardarRegNot_CAS").click(function(){

        var prueba = [
            {id:"#txtIdAreaRegNot_CAS",descripcion:"AREA"},
            {id:"#txtIdAccionRegNot_CAS",descripcion:"ACCI&Oacute;N"},
            {id:"#txtFechaRegNot_CAS",descripcion:"FECHA"},            
            {id:"#txtNombreRegNot_CAS",descripcion:"DATOS_CLIENTE"}
        ];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#msjGuardaRegNot_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>")//"CAMPOS FALTANTES: "+);
        }else{
            prueba = [{id:"#txtNumInsRegNot_CAS",descripcion:"SUMINISTRO"}];
            mensaje = evaluarCamposVacios(prueba);
            if($.trim(mensaje).length!=0){
                $("#msjGuardaRegNot_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES EN DATOS DE CLIENTE : "+mensaje+"</span>")//"CAMPOS FALTANTES: "+);
            }else{
                $("#msjGuardaRegNot_CAS").html("");
                registrarOcurrencia();
            }            
        } 

    });
    
    function subidmeFicheroSum(){
        $("#msjSubeArchivoRegNot_CAS").html('');
        if($.trim($("#archivoSubirFicheroSum").val()).length>0){
            $("#btnImportarMasRegNot_CAS").button('option','disabled',true);
            subidmeFicheroCAS();
        }else{
            $("#msjSubeArchivoRegNot_CAS").html('<span class="lbinfo2">Complete datos y seleccione archivo</span>');            
        }
    }

    function registrarOcurrencia(){

        var numInscripcion = $("#txtNumInsRegNot_CAS").val();
        var codSistema = $("#txtIdAreaRegNot_CAS").val();
        var codTipoAccion = $("#txtIdAccionRegNot_CAS").val();
        var direccion = $("#txtDirRegNot_CAS").val();
        var nombreCliente = $("#txtNombreRegNot_CAS").val();
        var codCatastral = $("#txtCodCatRegNot_CAS").val();
        var nroSolicitud = $("#txtNumSolRegNot_CAS").val();
        var observacion = $("#txtObsRegNot_CAS").val();

        registrarOcurrencia_CAS(numInscripcion, codSistema, codTipoAccion, direccion, nombreCliente, codCatastral, nroSolicitud, observacion,
        function(){
            $("#btnGuardarRegNot_CAS").button('option','disabled',true);
        },
        function(datare){
            var rpta = datare.split("***ERROR:");
            if(rpta.length>1){                        
                $("#msjGuardaRegNot_CAS").html("<span class='lbFracaso'> "+rpta[1]+"</span>");                    
            }                    
            else{
                $("#msjGuardaRegNot_CAS").html("<span class='lbinfo2'> "+datare+", LIMPIE PARA REGISTRAR MAS OCURRENCIAS</span>");
            }
        },
        function(){

        },
        function(){
            $("#btnGuardarRegNot_CAS").button('option','disabled',false);
        }
    );
    }

    function eventotxtNumInsRegNot_CAS(){
        ejecutarAccionEnterComponente("#txtNumInsRegNot_CAS", function(){                       
            var numInscripcion = $("#txtNumInsRegNot_CAS").val();
            if(isNumeric(numInscripcion)){                
                obtenerInfoSuministroRegNot_CAS(numInscripcion);
            }else{
                $("#msjBuscaRegNot_CAS").html("<span class='lbFracaso'> SOLO N&Uacute;MEROS</span>");
            }

        });        
    }

    function eventotxtNumInsMasRegNot_CAS(){
        ejecutarAccionEnterComponente("#txtNumInsMasRegNot_CAS", function(){                       
            var numInscripcion = $("#txtNumInsMasRegNot_CAS").val();
            if(isNumeric(numInscripcion)){                
                obtenerInfoSuministroMasRegNot_CAS(numInscripcion);
            }else{
                $("#msjBuscaMasRegNot_CAS").html("<span class='lbFracaso'> SOLO N&Uacute;MEROS</span>");
            }

        });        
    }

    verificarCambiosAC("#txtIdAreaRegNot_CAS", ["#txtDescAreaRegNot_CAS","#txtIdAccionRegNot_CAS","#txtDescAccionRegNot_CAS"]);

    cargaDataAutoComp(${listaSistemasCAS}, "#txtIdAreaRegNot_CAS",  "#txtDescAreaRegNot_CAS", "#txtIdAccionRegNot_CAS", 
    function(area){
        var idArea = $("#txtIdAreaRegNot_CAS").val();        
        var listaAccionesTmp = JSON.parse('${listaAccionesOcurrenciasCAS}');
        var listaAcciones= new Array();
        for(var i in listaAccionesTmp){
            listaAccionesTmp[i].descripcion=decodificaHtml(listaAccionesTmp[i].descripcion);
            if(listaAccionesTmp[i].idSis==idArea){
                var ob = new Object();
                ob.id=listaAccionesTmp[i].id;
                ob.descripcion=listaAccionesTmp[i].descripcion;
                listaAcciones.push(ob);
            }
        }
        $("#txtIdAccionRegNot_CAS").autocomplete( "destroy" );
        $("#txtIdAccionRegNot_CAS").val(""); 
        $("#txtDescAccionRegNot_CAS").val("");
        cargaDataAutoComp(listaAcciones, "#txtIdAccionRegNot_CAS", "#txtDescAccionRegNot_CAS", "#txtFechaRegNot_CAS");
    }, 
    1);

    saltoSiguiente("#txtFechaRegNot_CAS", "#txtObsRegNot_CAS");
    saltoSiguiente("#txtObsRegNot_CAS", "#txtNumInsRegNot_CAS");
    saltoSiguiente("#txtNumSolRegNot_CAS", "#btnGuardarRegNot_CAS");


    function obtenerInfoSuministroRegNot_CAS(numInscripcion){
        obtenerInfoSuministro(numInscripcion, 
        function(){
            $("#txtNumInsRegNot_CAS").attr("readonly",true);
            $("#txtNumInsRegNot_CAS").unbind();
            $("#msjBuscaRegNot_CAS").html("<span class='lbinfo2'> OBTENIENDO INFORMACI&Oacute;N...</span>");
            $("#txtNombreRegNot_CAS").val("");
            $("#txtDirRegNot_CAS").val("");
            $("#txtCodCatRegNot_CAS").val("");
            $("#txtNumSolRegNot_CAS").val("");                 
        }, 
        function(datare){
            ejecutarSuccessDefault(datare, function(msj,data){
                var datar = JSON.parse(data);
                $("#msjBuscaRegOcu_CAS").html("");
                $("#txtNombreRegOcu_CAS").val(datar.nombre);
                $("#txtDirRegOcu_CAS").val(datar.direccion);
                $("#txtCodCatRegOcu_CAS").val(datar.cod_cat);
                $("#txtNumSolRegOcu_CAS").val("");
                $("#btnReloadNumInsRegOcu_CAS").show(250);  
            }, function(msj){
                $("#txtNumInsRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaRegOcu_CAS").html(msj);
                eventotxtNumInsRegOcu_CAS();
            }, function(msj){
                $("#txtNumInsRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaRegOcu_CAS").html(msj);
                eventotxtNumInsRegOcu_CAS();
            })  
        }, 
        function(jqXHR, textStatus, errorThrown){            
            $("#msjBuscaRegNot_CAS").html("<span class='lbFracaso'> "+textStatus+"</span>");   
        }, 
        function(){

            if($("#txtNombreRegNot_CAS").val().length==0)
                $("#txtNumInsRegNot_CAS").focus();
            else
                $("#txtNumSolRegNot_CAS").focus();
        }
    );
    }

    function obtenerInfoSuministroMasRegNot_CAS(numInscripcion){
        obtenerInfoSuministro(numInscripcion, 
        function(){
            $("#txtNumInsMasRegNot_CAS").attr("readonly",true);
            $("#txtNumInsMasRegNot_CAS").unbind();
            $("#msjBuscaMasRegNot_CAS").html("<span class='lbinfo2'> OBTENIENDO INFORMACI&Oacute;N...</span>");
            $("#txtNombreMasRegNot_CAS").val("");
            $("#txtDirMasRegNot_CAS").val("");
            $("#txtCodCatMasRegNot_CAS").val("");
            $("#txtNumSolMasRegNot_CAS").val("");                 
        }, 
        function(datare){
            ejecutarSuccessDefault(datare, function(msj,data){
                var datar = JSON.parse(data);
                $("#msjBuscaRegOcu_CAS").html("");
                $("#txtNombreRegOcu_CAS").val(datar.nombre);
                $("#txtDirRegOcu_CAS").val(datar.direccion);
                $("#txtCodCatRegOcu_CAS").val(datar.cod_cat);
                $("#txtNumSolRegOcu_CAS").val("");
                $("#btnReloadNumInsRegOcu_CAS").show(250);  
            }, function(msj){
                $("#txtNumInsRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaRegOcu_CAS").html(msj);
                eventotxtNumInsRegOcu_CAS();
            }, function(msj){
                $("#txtNumInsRegOcu_CAS").attr("readonly",false);
                $("#msjBuscaRegOcu_CAS").html(msj);
                eventotxtNumInsRegOcu_CAS();
            }) 
        }, 
        function(jqXHR, textStatus, errorThrown){            
            $("#msjBuscaMasRegNot_CAS").html("<span class='lbFracaso'> "+textStatus+"</span>");   
        }, 
        function(){

            if($("#txtNombreMasRegNot_CAS").val().length==0)
                $("#txtNumInsMasRegNot_CAS").focus();
            else
                $("#txtNumSolMasRegNot_CAS").focus();
        }
    );
    }

    function crearVentanasRegNot_CAS(){
        $("#dialog-ConfirmaCancelarRegNot" ).dialog("destroy");
        $("#dialog-AddSumRegNot" ).dialog("destroy");
        $("#dialog-SubeArchivoRegNot" ).dialog("destroy");
        
        
        $("#dialog-ConfirmaCancelarRegNot" ).dialog({
            autoOpen: false, height: '125', width: 'auto', resizable: false, modal: true, closeOnEscape : false,
            open: function (){    
                $(".ui-dialog-titlebar-close").hide();
                $("#msjConfirmaCancelarRegNot").html("&#191; DESEA SALIR DEL REGISTRO DE OCURRENCIAS");
            },
            buttons: {
                Si: function(){ 
                    $( this ).dialog( "close" );
                    cerrarPestania();                    
                },
                No: function() { $( this ).dialog( "close" ); }
            }
        });
        
        $("#dialog-SubeArchivoRegNot" ).dialog({
            autoOpen: false, height: '160', width: '350', resizable: false, modal: true, closeOnEscape : false,
            open: function (){    
                $(".ui-dialog-titlebar-close").hide();                 
                $("#msjSubeArchivoRegNot_CAS").html("<span class='lbinfo2'>SELECCIONE UN ARCHIVO PARA ADJUNTAR SUMINISTROS</span>");
            }
        });
        
        $("#dialog-AddSumRegNot" ).dialog({
            autoOpen: false, height: 'auto', width: '550', resizable: false, modal: false, closeOnEscape : false,
            open: function (){    
                $(".ui-dialog-titlebar-close").hide();
                $("#btnReloadNumInsMasRegNot_CAS").click();
                $("#msjAddSumMasRegNot_CAS").html("");                
            },
            buttons: {
                Agregar: function(){
                    $("#msjAddSumMasRegNot_CAS").html("");
                    if($("#txtNombreMasRegNot_CAS").val().length>0){
                        var ni=$("#txtNumInsMasRegNot_CAS").val();
                        var no=$("#txtNombreMasRegNot_CAS").val();
                        var di=$("#txtDirMasRegNot_CAS").val();
                        var cc=$("#txtCodCatMasRegNot_CAS").val();
                        var ns=$("#txtNumSolMasRegNot_CAS").val();
                        var dataTmp = new Array();                        
                        dataTmp= eval($("#list_SumRegNot_CAS").getGridParam('data'));                       
                        var contiene=false;
                        for(var i in dataTmp){
                            if(dataTmp[i].numInscripcion==ni){
                                $("#msjAddSumMasRegNot_CAS").html("<span class='lbFracaso'> SUMINISTRO YA ESTA EN LISTA</span>");
                                contiene=true;
                                break;
                            }
                        }
                        if(!contiene){
                            var datarow= {numInscripcion:ni,nombre:no,direccion:di,cod_cat:cc,numSol:ns};
                            $("#list_SumRegNot_CAS").addRowData($("#list_SumRegNot_CAS").getGridParam('records'),datarow,"last");
                            $("#list_SumRegNot_CAS").trigger('reloadGrid');
                            $("#btnReloadNumInsMasRegNot_CAS").click();
                            $("#msjAddSumMasRegNot_CAS").html("<span class='lbinfo2'> SE AGREG&Oacute; EL SUMINISTRO A LA LISTA</span>");
                        }                        
                    }else{
                        $("#msjAddSumMasRegNot_CAS").html("<span class='lbFracaso'> INGRESE SUMINISTRO Y VALIDE</span>");
                    }                      
                },
                Cancelar: function() { $( this ).dialog( "close" ); }
            }
        });
        
    }
    
    function setEnabledTab(tab, modo){
        if(modo){
            $(tab).parent().removeClass("ui-state-disabled");
            $(tab).parent().addClass("ui-tabs-selected");
            $(tab).parent().addClass("ui-state-active");
        }else{
            $(tab).parent().addClass("ui-state-disabled");
            $(tab).parent().removeClass("ui-tabs-selected");
            $(tab).parent().removeClass("ui-state-active");
        }
    }

    function llenaTablaSumRegNot_CAS(datar){
        $("#tabla_SumRegNot_CAS").html("<table id='list_SumRegNot_CAS'></table><div id='plist_SumRegNot_CAS'></div>");
        jQuery("#list_SumRegNot_CAS").jqGrid({            
            datatype: "local",
            height: "auto",            
            width:550,                
            rowNum: 5,
            rowList: [5],
            colNames:['SUMINISTRO','NOMBRE','DIRECCI&Oacute;N','COD CATASTRAL','NUM SOL'],
            colModel:[
                {
                    name:'numInscripcion',
                    index:'numInscripcion',
                    width:1,
                    align:'center',
                    key:true
                },
                {
                    name:'nombre',
                    index:'nombre',
                    width:4,
                    align:'left'
                },{
                    name:'direccion',
                    index:'direccion',
                    width:4,
                    align:'left',
                    hidden:true
                },
                {
                    name:'cod_cat',
                    index:'cod_cat',
                    width:4,
                    align:'left',
                    hidden:true
                },
                {
                    name:'numSol',
                    index:'numSol',
                    width:4,sorttype:"int",
                    align:'left',
                    hidden:true
                }
            ],
            pager: "#plist_SumRegNot_CAS",
            viewrecords: true
        }).navGrid("#plist_SumRegNot_CAS",{ add: false, edit: false, view: false, del: false, refresh: false, search: false })        
        .navButtonAdd ('#plist_SumRegNot_CAS',
        {
            caption: "",
            title: "Importar",
            buttonicon: "ui-icon-print",                            
            onClickButton: function () {
                $( "#dialog-SubeArchivoRegNot" ).dialog('open');
            },
            position: "first"
        }).navSeparatorAdd("#plist_SumRegNot_CAS",{})
        .navButtonAdd ('#plist_SumRegNot_CAS',
        {
            caption: "",
            title: "Agregar",
            buttonicon: "ui-icon-plus",                            
            onClickButton: function () {
                $( "#dialog-AddSumRegNot" ).dialog('open');
            }
        }).navSeparatorAdd("#plist_SumRegNot_CAS",{})
        .navButtonAdd ('#plist_SumRegNot_CAS',
        {
            caption: "",
            title: "Eliminar",
            buttonicon: "ui-icon-trash",
            onClickButton: function () {
                $("#mensaje_TablaSumRegNot_CAS").html("");
                var rowsel= $(this).jqGrid('getGridParam','selrow');
                if(rowsel==null){
                    $("#mensaje_TablaSumRegNot_CAS").html("<span class='lbFracaso'> NO SE HA SELECCIONADO SUMINISTRO</span>");                   
                }else{
                    $("#mensaje_TablaSumRegNot_CAS").html("<span class='lbinfo'> SE ELIMIN&Oacute; EL SUMINISTRO</span>");                   
                }
            },
            position: "last"
        });
    }
    
    $(document).ready(function() {
        estilizaFileInput($("#archivoSubirFicheroSum"));
        $("#tabs_RegNot_CAS").crearTabs();    
        crearVentanasRegNot_CAS();
        eventotxtNumInsRegNot_CAS();
        eventotxtNumInsMasRegNot_CAS();
        llenaTablaSumRegNot_CAS([{}]);
        $("#btnLimpiarRegNot").hide();
        $("#btnReloadNumInsRegNot_CAS").hide();        
        $("#btnReloadNumInsMasRegNot_CAS").hide();        
        $("#txtIdAreaRegNot_CAS").focus();        
        $("#txtFechaRegNot_CAS").val(getFecha());//datepicker({showWeek: false,firstDay: 1,dateFormat: 'dd/mm/yy',minDate: new Date()});      
    });    
</script>