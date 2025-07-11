function iniciar_cmed_mantenimientoAdminMarca(idMarca,desc){
    $("#btnEliminarMarca").button();
    $("#btnGuardaMarca").button();
    $("#btnCancelarMarca").button();
    estilizaBoton("#btnEliminarMarca",BTN.ELIMINAR);
    estilizaBoton("#btnGuardaMarca",BTN.GUARDAR);
    estilizaBoton("#btnCancelarMarca",BTN.ATRAS_REGRESAR);
    $("#txtIdMarca").val(idMarca);
    $("#H_IdMarca").val(idMarca);
    $("#txtDescMarca").val(desc);
    saltoSiguiente("#txtIdMarca","#txtDescMarca");
    if($("#txtIdMarca").val()==''){
        $("#btnEliminarMarca").button('option','disabled',true);
        $("#txtIdMarca").attr('disabled',false);
        $("#txtIdMarca").focus();
    } 
    $("#btnEliminarMarca").click(function(){ 
        if($("#txtIdMarca").val() != ''){
            $("#dialog-eliminarObjMarca").dialog("open");
        }else
            $("#mensaMarca").html("<span class='lbFracaso'>Campo Faltante : ID</span>")
    });
    $("#btnGuardaMarca").click(function(){
        var prueba = [
        {
            id:"#txtIdMarca",
            descripcion:"ID"
        },            

        {
            id:"#txtDescMarca",
            descripcion:"DESCRIPCI&Oacute;N"
        }            
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaMarca").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdMarca").focus();
        }else{
            $("#dialog-guardarObjMarca").dialog("open");
        }
    });
    
    $("#btnEliminarMarca").click(function(){      
        if($("#txtIdMarca").val() !='')
            $("#dialog-eliminarObjMarca").dialog("open");
        else
            $("#mensaMarca").html("<span class='lbFracaso'>Campo Faltante : ID</span>")
    });
    
    $("#btnCancelarMarca").click(function (){
        cargaDinamicoComercial($("#id_flujo_AMarc").val(),"accionAtrasMantMarca","#div_Det_Tabla_Marca");
    });
    crearDialogMensajeConfirmacion("#dialog-eliminarObjMarca", null,
        function(){
            funcion_ajax_eliminar_Marca($("#id_flujo_AMarc").val());
            $("#dialog-eliminarObjMarca").dialog("close");
        },
        null,
        "\u00BF Seguro que desea eliminar el objeto marca ?");
        
    crearDialogMensajeConfirmacion("#dialog-guardarObjMarca", null,
        function(){
            actualizar_MarcaAjax($("#id_flujo_AMarc").val());
            $("#dialog-guardarObjMarca").dialog("close");
        },
        null,
        "\u00BF Seguro que desea guardar el objeto marca ?");
}
function funcion_ajax_eliminar_Marca(urlflow){
    var data=new Object();
    data.idMarca=$("#txtIdMarca").val();
    ajaxGeneral("eliminarMarca.htm", data, function(){
        $("#mensaMarca").html("<span class='lbinfo2'>Eliminando ... </span>");
        $("#btnGuardaMarca").button('option','disabled',true);
        $("#btnEliminarMarca").button('option','disabled',true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaMarca").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");                
            setTimeout(function(){
                $("#btnGuardaMarca").button('option','disabled',false);
                $("#btnEliminarMarca").button('option','disabled',false);
                cargaDinamicoComercial(urlflow,"accionAtrasMantMarca","#div_Det_Tabla_Marca");
            },T_NORMAL);
        }, function(msg){
            $("#mensaMarca").html(msg);
            $("#btnEliminarMarca").button('option','disabled',false);
        }, function(msg){
            $("#mensaMarca").html(msg);
            $("#btnEliminarMarca").button('option','disabled',false);
        });            
    }, function(){
        
        }, function(){
            
        });
}
    
function actualizar_MarcaAjax(urlflow){
    var data=new Object();
    data.idMarca= esn($("#txtIdMarca").val());
    data.desc= esn($("#txtDescMarca").val());
    data.H_IdMarca= esn($("#H_IdMarca").val());
    ajaxGeneral("actualizaMarca.htm", data,function(){
        $("#mensaMarca").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnGuardaMarca").button('option','disabled',true);
        $("#btnEliminarMarca").button('option','disabled',true);          
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaMarca").html(msg);
        }, function(msg){
            $("#mensaMarca").html(msg);
            $("#btnGuardaMarca").button("option","disabled",false);
        }, function(msg){
            $("#mensaMarca").html(msg);
            $("#btnGuardaMarca").button("option","disabled",false);
        });            
    }, function(){
            
        }, function(){
            
        });
}
function funcion_ajax_cancelar_objeto_tipo(){
    cargaDinamicoComercial($("#id_flujo_AMarc").val(),"regresarDetalleTablaTipo","#div_Det_Tabla",{
        idTabla:$("#txtIdTabla").val()
    });
}