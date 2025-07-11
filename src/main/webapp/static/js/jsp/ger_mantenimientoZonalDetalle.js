function inicializar_ger_mantenimiento_zonalDetalle(){
    crearComponentesZonalDetalle();
    eventosZonalDetalle();
}

function after_ready_ger_mantenimiento_zonalDetalle(objTbZonal){
    if(objTbZonal!=null){        
        setMensaje("#mensajeManZD_Ger", "ACTUALIZAR ZONAL N\xb0 "+objTbZonal.idCorrTbZonal,1)
        $("#txtIdZonalManZD_Ger").val(objTbZonal.idCorrTbZonal);
        $("#txtHidIdZonalManZD_Ger").val(objTbZonal.idCorrTbZonal);
        $("#txtDesZonalManZD_Ger").val(objTbZonal.descripcionZonal);
        $("#txtAbreviaturaManZD_Ger").val(objTbZonal.abreviatura);
    }else{
        setMensaje("#mensajeManZD_Ger", "REGISTRAR NUEVA ZONAL",1)
        $("#txtHidIdZonalManZD_Ger").val("-1");
        $("#txtIdZonalManZD_Ger").val("POR GENERAR")
    }
    $("#txtDesZonalManZD_Ger").focus();
}

function crearComponentesZonalDetalle(){
    $("#btnGuardarZonal").button();
    $("#btnEliminarZonal").button();
    $("#btnCancelarZonal").button();
    estilizaBoton("#btnGuardarZonal",BTN.GUARDAR);
    estilizaBoton("#btnEliminarZonal",BTN.ELIMINAR);
    estilizaBoton("#btnCancelarZonal",BTN.ATRAS_REGRESAR);    
    
    crearDialogMensajeConfirmacion("#dialog-guardarZonal", null,
        function(){
            guardarZonal_Ger();
        },null,"&#191; DESEA GUARDAR EL JEFE ZONAL?");
        
    crearDialogMensajeConfirmacion("#dialog-eliminarZonal", null,
        function(){
            eliminarZonal_Ger();
            $("#dialog-eliminarZonal").dialog("close");
        },null,"&#191; Seguro que desea eliminar el Jefe Zonal?");
}
function eventosZonalDetalle(){
    saltoSiguiente("#txtIdZonalManZD_Ger", "#txtDesZonalManZD_Ger");
    saltoSiguiente("#txtDesZonalManZD_Ger", "#txtAbreviaturaManZD_Ger");
    saltoSiguiente("#txtAbreviaturaManZD_Ger", "#btnGuardarZonal");

    $("#btnCancelarZonal").click(function(){
        cargaDinamicoComercial($("#id_flujo_Mant_Zonal_Detalle").val(),"accionMantenimientoZonal","#div_Mant_Tabla_Zonal",{});
    });
    
    $("#btnGuardarZonal").click(function(){
        var prueba = [        
        {
            id:"#txtDesZonalManZD_Ger",
            descripcion:"DESCRIPCION_ZONAL"
        },
        {
            id:"#txtAbreviaturaManZD_Ger",
            descripcion:"ABREVIATURA_ZONAL"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeManZD_Ger").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $("#dialog-guardarZonal").dialog("open");
        }
    });
    
    $("#btnEliminarZonal").click(function(){
        if($("#txtIdZonalManZD_Ger").val() != ''){
            $("#dialog-eliminarZonal").dialog("open");
        }else
            $("#mensajeManZD_Ger").html("<span class='lbFracaso'>Campo Faltante : ID ZONAL</span>")
    });
    
    
}

function eliminarZonal_Ger(){
    var data=new Object();
    data.idCorrTbZonal = $("#txtHidIdZonalManZD_Ger").val();
    ajaxGeneral("eliminarZonal.htm", data, function(){
        $("#mensajeManZD_Ger").html("<span class='lbinfo2'>Eliminando ... </span>");
        $("#btnGuardarZonal").button('option','disabled',true);
        $("#btnEliminarZonal").button('option','disabled',true);
        $("#btnCancelarZonal").button('option','disabled',true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeManZD_Ger").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");                
            setTimeout(function(){
                $("#btnGuardarZonal").button('option','disabled',false);
                $("#btnEliminarZonal").button('option','disabled',false);
                $("#btnCancelarZonal").button('option','disabled',false);
                cargaDinamicoComercial($("#id_flujo_Mant_Zonal_Detalle").val(),"accionMantenimientoZonal","#div_Mant_Tabla_Zonal",{});
            },T_NORMAL);
        }, function(msg){
            $("#mensajeManZD_Ger").html(msg);
            $("#btnGuardarZonal").button('option','disabled',false);
            $("#btnEliminarZonal").button('option','disabled',false);
            $("#btnCancelarZonal").button('option','disabled',false); 
        }, function(msg){
            $("#mensajeManZD_Ger").html(msg);
            $("#btnGuardarZonal").button('option','disabled',false);
            $("#btnEliminarZonal").button('option','disabled',false);
            $("#btnCancelarZonal").button('option','disabled',false); 
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeManZD_Ger").html(errorThrown);
        $("#btnGuardarZonal").button('option','disabled',false);
        $("#btnEliminarZonal").button('option','disabled',false);
        //$("#btnCancelarZonal").button('option','disabled',false);            
    }, function(){            
        });
}

function guardarZonal_Ger(){
    
    ajaxGeneral("registrarZonal.htm", {
        idCorrTbZonal : $("#txtHidIdZonalManZD_Ger").val(),
        descripcionZonal : $("#txtDesZonalManZD_Ger").val(),
        abreviatura : $("#txtAbreviaturaManZD_Ger").val().toUpperCase()
    }, function(){
        adcoui("#btnGuardarZonal", false);
        adcoui("#btnEliminarZonal", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#txtIdZonalManJZD_Ger").val(datat);
                $("#mensajeManZD_Ger").html(msg);
                setTimeout(function(){
                    $("#btnCancelarZonal").click();   
                },T_NORMAL);
            }, function(msg){
                $("#mensajeManZD_Ger").html(msg);
                adcoui("#btnGuardarZonal", true);
                adcoui("#btnEliminarZonal", true);
            },  function(msg){
                $("#mensajeManZD_Ger").html(msg);
                adcoui("#btnGuardarZonal", true);
                adcoui("#btnEliminarZonal", true);
            });        
    }, function(){
        adcoui("#btnGuardarZonal", true);
        adcoui("#btnEliminarZonal", true);
    }, function(){},false);
}
