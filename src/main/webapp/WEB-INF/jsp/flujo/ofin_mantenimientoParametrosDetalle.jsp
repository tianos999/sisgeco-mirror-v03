<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla_Parametros">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMP_OFIN">Mantenimiento de P&aacute;rametros</p>
            <hr />
            <div id="mensaParameMantDetaParametros" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr /><br />
            <table class="w60">                
                <tr>
                    <td >(*)ID <input type="hidden" id="hddIdCicloMantDetaParametros" name="hddIdCicloMantDetaParametros" /></td>
                    <td ><input type="text" id="txtIdParameMantDetaParametro" name="txtIdParameMantDetaParametro" disabled class="textUpper w65"  onkeydown="return permiteOnkeyDown(event,'num_car_guion');" maxlength="20"/></td>
                </tr>
                <tr>
                    <td  >(*)DESCRIPCI&Oacute;N </td>
                    <td ><textarea id="txtDescMantDetaParametros" name="txtDescMantDetaParametros" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car')"/></td>
                </tr>
                <tr>
                    <td  >(*)VALOR </td>
                    <td ><input type="text" id="txtValorMantDetaParametros" name="txtValorMantDetaParametros" class="textUpper w65"   maxlength="100" /></td>
                </tr>
                <tr><td>
                        <input type='checkbox' id="chk_vigenteParametros" name="chk_vigenteParametros"  ><label for="chk_vigenteParametros"> VIGENTE</label>
                    </td>                    
                </tr>
                <tr></tr>
                <tr></tr>
                <tr></tr>
                <tr></tr>
                <tr>
                    <td colspan="2" class="tdCent">
                        <button  type="button" id="btnNuevoParametros" name="btnNuevoParametros" >NUEVO</button>
                        <button  type="button" id="btnGuardaParametros" name="btnGuardaParametros" >GUARDAR</button>
<!--                        <button  type="button" id="btnEliminarParametros" name="btnEliminarParametros">ELIMINAR </button>-->
                        <button type="button" id="btnCancelarParametros" name="btnCancelarParametros" >REGRESAR</button>
                        <input type="hidden" name="id_flujo_AdmParametros" id="id_flujo_AdmParametros" value="${flowExecutionUrl}" />
                        <input type="hidden" name="id_area_ofinmantenimientoParaDetalle" id="id_area_ofinmantenimientoParaDetalle" value="${idArea}" />
                    </td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-eliminarParametros">
</div>
<div id="dialog-guardarParametros">
</div>
<div id="dialog-ConfirmaNuevoParametro" >
    <p class="tdCent" id="msjConfirmaNuevoParametro"></p>
</div>
<script type="text/javascript">
    inicializar_ofin_mantenimientoParametroDetalle();
//    saltoSiguiente("#txtIdParameMantDetaParametro","#txtDescMantDetaParametros");
//    saltoSiguiente("#txtDescMantDetaParametros","#txtValorMantDetaParametros");
//    saltoSiguiente("#txtValorMantDetaParametros","#chk_vigenteParametros",'num',2);
//    saltoSiguiente("#chk_vigenteParametros","#btnGuardaParametros");
    
    $(document).ready(function() {
          after_ready_ofin_mantenimientoParametroDetalle('${idParametro}','${descri}','${valor}','${vigente}')
//        $("#btnEliminarParametros").button(); $("#btnGuardaParametros").button();  $("#btnCancelarParametros").button(); $("#btnNuevoParametros").button();
//        estilizaBoton("#btnGuardaParametros", 2);estilizaBoton("#btnEliminarParametros", 4);
//        estilizaBoton("#btnCancelarParametros", 9);estilizaBoton("#btnNuevoParametros",5);
//        $("#txtIdParameMantDetaParametro").val('${idParametro}');
//        $("#hddIdCicloMantDetaParametros").val('${idParametro}');        
//        $("#txtDescMantDetaParametros").val('${descri}');
//        $("#txtValorMantDetaParametros").val('${valor}');
//        var isVigente='${vigente}';
//        if(isVigente=='true'){
//            $("#chk_vigenteParametros").attr("checked",true);
//        }
//        if($("#txtIdParameMantDetaParametro").val()==''){
//            $("#tituloMP_OFIN").html("NUEVO PAR&Aacute;METRO");
//            $("#btnEliminarParametros").button('option','disabled',true);
//            $("#txtIdParameMantDetaParametro").attr('disabled',false);            
//            $("#txtIdParameMantDetaParametro").focus();
//        }else{
//            $("#btnNuevoParametros").hide();
//        }
//        crearDialogMensajeConfirmacion("#dialog-eliminarParametros", null,
//        function(){  funcion_ajax_eliminar_Parametros($("#id_flujo_AdmParametros").val());  $("#dialog-eliminarParametros").dialog("close"); },
//        null,
//        "&#191; Seguro que desea eliminar el par&aacute;metro ?");
//        
//        crearDialogMensajeConfirmacion("#dialog-guardarParametros", null,
//        function(){   actualizar_ParametrosAjax($("#id_flujo_AdmParametros").val());  $("#dialog-guardarParametros").dialog("close"); },
//        null,
//        "&#191;Seguro que desea guardar el Parametro?");        
//        crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoParametro" ,null,
//        function(){  
//            var data = new Object();
//            data.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
//            cargaDinamicoComercial($("#id_flujo_AdmParametros").val(),"accionNuevoMantParametros","#div_Det_Tabla_Parametros",data);
//        }, 
//        null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO PAR&Aacute;METRO ?");
    });

//    $("#btnGuardaParametros").click(function(){
//        var prueba = [
//            {id:"#txtIdParameMantDetaParametro",descripcion:"ID"},            
//            {id:"#txtDescMantDetaParametros",descripcion:"DESCRIPCI&Oacute;N"},
//            {id:"#txtValorMantDetaParametros",descripcion:"VALOR"}
//        ];
//        var mensaje = evaluarCamposVacios(prueba);
//        if($.trim(mensaje).length!=0){
//            $("#mensaParameMantDetaParametros").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
//            $("#txtIdParameMantDetaParametro").focus();
//        }else{
//            $("#dialog-guardarParametros").dialog("open");
//        }
//    });
//    
//    $("#btnEliminarParametros").click(function(){      
//        if($("#txtIdParameMantDetaParametro").val() !='')
//            $("#dialog-eliminarParametros").dialog("open");
//        else
//            $("#mensaParameMantDetaParametros").html("<span class='lbFracaso'>Campo Faltante : ID</span>")
//    });
//    
//    $("#btnCancelarParametros").click(function (){
//        var data=new Object();
//        data.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
//        cargaDinamicoComercial($("#id_flujo_AdmParametros").val(),"accionAtrasMantParametros","#div_Det_Tabla_Parametros",data);        
//    });
//    function funcion_ajax_eliminar_Parametros(urlflow){
//        var data=new Object();
//        data.idParametro = $.trim($("#txtIdParameMantDetaParametro").val()).toUpperCase();
//        ajaxGeneral("eliminarParametro.htm", data, function(){
//            $("#mensaParameMantDetaParametros").html("<span class='lbinfo2'>Eliminando ... </span>");
//            $("#btnGuardaParametros").button('option','disabled',true);
//            $("#btnEliminarParametros").button('option','disabled',true);
//        }, function(datar){            
//            ejecutarSuccessDefault(datar, function(msg,data){
//                $("#mensaParameMantDetaParametros").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");                
//                setTimeout(function(){
//                    $("#btnGuardaParametros").button('option','disabled',false);
//                    $("#btnEliminarParametros").button('option','disabled',false);
//                    var miData = new Object();
//                    miData.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
//                    cargaDinamicoComercial(urlflow,"accionAtrasMantParametros","#div_Det_Tabla_Parametros",miData);
//                },T_NORMAL);
//            }, function(msg){
//                $("#mensaParameMantDetaParametros").html(msg);
//                $("#btnEliminarParametros").button('option','disabled',false);
//            }, function(msg){
//                $("#mensaParameMantDetaParametros").html(msg);
//                $("#btnEliminarParametros").button('option','disabled',false);
//            });            
//        }, function(){
//        
//        }, function(){
//            
//        });
//    }
//    function actualizar_ParametrosAjax(urlflow){
//        var data=new Object();
//        data.idParametro = $.trim($("#txtIdParameMantDetaParametro").val()).toUpperCase();        
//        data.desc= $.trim($("#txtDescMantDetaParametros").val()).toUpperCase();
//        data.valor= $("#txtValorMantDetaParametros").val();
//        data.vigente= $("#chk_vigenteParametros").is(":checked")?true:false;
//        var isUpdate = $.trim($("#hddIdCicloMantDetaParametros").val()).length>0?true:false;
//        data.isUpdate = isUpdate;
//        data.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
//        ajaxGeneral("guardarParametros.htm", data,function(){
//            $("#mensaParameMantDetaParametros").html("<span class='lbinfo2'>Guardando...</span>");
//            $("#btnGuardaParametros").button('option','disabled',true);
//            $("#btnEliminarParametros").button('option','disabled',true);          
//            adcoui("#btnCancelarParametros", false);
//        }, function(datar){            
//            ejecutarSuccessDefault(datar, function(msg,data){
//                
//                if(isUpdate){
//                    $("#mensaParameMantDetaParametros").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
//                    setTimeout(function(){
//                        $("#btnGuardaParametros").button('option','disabled',false);
//                        $("#btnEliminarParametros").button('option','disabled',false);
//                        var miData = new Object();
//                        miData.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
//                        cargaDinamicoComercial(urlflow,"accionAtrasMantParametros","#div_Det_Tabla_Parametros",miData);                    
//                    },T_NORMAL);
//                }else{
//                    $("#mensaParameMantDetaParametros").html(msg);
//                }
//            }, function(msg){
//                $("#mensaParameMantDetaParametros").html(msg);
//                $("#btnGuardaParametros").button("option","disabled",false);
//            }, function(msg){
//                $("#mensaParameMantDetaParametros").html(msg);
//                $("#btnGuardaParametros").button("option","disabled",false);
//            });            
//        }, function(){
//            
//        }, function(){
//            
//        });
//    }
//    $("#btnEliminarParametros").click(function(){ 
//        if($("#txtIdParameMantDetaParametro").val() != ''){
//            $("#dialog-eliminarParametros").dialog("open");
//        }else
//            $("#mensaParameMantDetaParametros").html("<span class='lbFracaso'>Campo Faltante : ID</span>")
//    });
//    $("#btnNuevoParametros").click(function(){  $( "#dialog-ConfirmaNuevoParametro" ).dialog("open");   });
</script>
