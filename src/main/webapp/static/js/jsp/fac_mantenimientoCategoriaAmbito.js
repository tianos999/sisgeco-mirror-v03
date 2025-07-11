function inicializar_fac_mantenimientoCategoriaAmbito(){
    $("#btnGuardarAmbitoMCA_Cat").click(function(){            
        var comCategoria = [
            {id:"#txtCargoFijoMCA_Cat", descripcion:"CARGO_FIJO"},
        ];
        var mensaje = evaluarCamposVacios(comCategoria);
        if($.trim(mensaje).length!=0){  
            $("#mensajeMCA_Cat").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        }
        else if(!isNumeric($("#txtCargoFijoMCA_Cat").val())){                
            $("#mensajeMCA_Cat").html("<span class='lbFracaso'> CARGO FIJO DEBE SER N&Uacute;MERO</span>");
        }       
        else{
            $("#dialog-ConfirmaGuardarAmbitoMCA_Cat").dialog("open");     
        }
    });
    
    $("#btnCancelarAmbitoMCA_Cat").click(function(){
        cargaDinamicoComercial($("#idFlujoMCA_Cat").val(), "accionCancelarCategoria", "#div_Mant_Tabla_Categoria", {ambito:$('#txtIDAmbitoMCA_Cat').val()});                  
    });
}
function modificaAmbito_Cat(){
    var data = {};
    var exito=false;
    data.idCategoria = $("#txtIDDescMCA_Cat").val();
    data.idAmbito = $("#txtIDAmbitoMCA_Cat").val();
    data.cargoFijo =  $("#txtCargoFijoMCA_Cat").val();
    data.descCategoria = $("#txtDescMCA_Cat").val();
    ajaxGeneral("modificaCategoriaAmbito.htm", data,function(){
        $("#mensajeMCA_Cat").html("<span class='lbinfo2'>Modificando...</span>");
        $("#btnGuardarAmbitoMCA_Cat").button('option','disabled',true);
        $("#btnCancelarAmbitoMCA_Cat").button('option','disabled',true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeMCA_Cat").html(msg);exito=true;
            setTimeout(function(){
                cargaDinamicoComercial($("#idFlujoMCA_Cat").val(), "accionCancelarCategoria", "#div_Mant_Tabla_Categoria", {ambito:$('#txtIDAmbitoMCA_Cat').val()}); 
            }, T_NORMAL);                
        }, function(msg){
            $("#mensajeMCA_Cat").html(msg);
        }, function(msg){
            $("#mensajeMCA_Cat").html(msg);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeMCA_Cat").html(errorThrown);            
    }, function(){
        $("#txtCargoFijoMCA_Cat").focus();
        $("#btnGuardarAmbitoMCA_Cat").button('option','disabled',exito);
        $("#btnCancelarAmbitoMCA_Cat").button('option','disabled',exito);
    });
}
function after_ready_fac_mantenimientoCategoriaAmbito(){
    var data = new Object();
    data.idCategoria = $("#txtIDDescMCA_Cat").val();
    data.idAmbito = $("#txtIDAmbitoMCA_Cat").val();
    buscarPorCategoriaYAmbito(data,
    function(){
        bloqueaContenedor("#divTablaCategoriaMCA_Cat");                    
    },function(datare){
        ejecutarSuccessDefault(datare,
        function(msg,data){
            $("#mensajeMCA_Cat").html(msg);    
            var datar = JSON.parse(data);
             $("#txtDescMCA_Cat").val(datar[0].descripcion);
             $("#txtCargoFijoMCA_Cat").val(datar[0].cargoFijo);                
        }, function(msg){$("#mensajeMCA_Cat").html(msg);}, function(msg){$("#mensajeMCA_Cat").html(msg);});           
    },function(a,b,c){
        $("#mensajeMCA_Cat").html("<span class='lbFracaso'>"+ a+"</span>");

    }, function(){
        desbloqueaContenedor("#divTablaCategoriaMCA_Cat");
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarAmbitoMCA_Cat", null,
    function(){ modificaAmbito_Cat(); },null,"&#191; ESTA SEGURO QUE DESEA MODIFICAR ?");
    $("#txtCargoFijoMCA_Cat").focus();
    $("#btnGuardarAmbitoMCA_Cat").button();
    $("#btnCancelarAmbitoMCA_Cat").button();
}