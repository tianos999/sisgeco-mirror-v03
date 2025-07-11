function eliminarPrecintoMP_Cmed(){
    eliminar_precinto($("#lblCodMedi").val(),$("#txtCodPrec_MP").val(),$("#txtFecha_MP").val(),$("#txaOpinion_MP").val(),$("#id_flujo_MP").val());
    $("#btnEliminar_MP").button("option","disabled",true);
}
    
function guardarPrecintoMP_Cmed(){
    if($.trim($("#txtCodPrec_MP").val())=="" || $.trim($("#txtFecha_MP").val())==""
        || $.trim($("#txaOpinion_MP").val())==""){
        $("#mensa").html("<span class='lbFracaso'>COMPLETAR TODOS LOS DATOS OBLIGATORIOS</span>");
        return;
    }
    $("#dialog-guardarPrecintoMP_Cmed").dialog("open");
}  
    
function guardar_precinto(codMed,codPreci,fec,motivo,urlFlow,operacion){        
    var dataPost ={
        idMedidor:codMed,
        idPreci:codPreci, 
        fecha:fec, 
        moti:motivo, 
        op:operacion
    };
    ajaxGeneral('guardaprecinto.htm', dataPost, 
        function(){
            $("#mensa").html("<span class='lbinfo'>Guardando ...</span>");
            $("#btnGuardar_MP").button("option","disabled",true);
            
        }, function(datar){
            
            ejecutarSuccessDefault(datar,
                function(mensaje, data){
                    $("#mensa").html(mensaje);
                    setTimeout(function(){
                        cargaDinamicoComercial(urlFlow,"accionAtras","#administrarMedidorPadre",{
                            id:$("#lblCodMedi").val(),
                            numTab:4
                        });
                    },T_NORMAL);               
                }, function(mensaje){
                    $("#mensa").html(mensaje);            
                }, function(mensaje){
                    $("#mensa").html(mensaje);
                });
    
        }, function(){
            $("#mensa").text("...Ocurrio algun error en la Transferencia !");
        }, function(){
            $("#btnGuardar_MP").button("option","disabled",false);
        });

}
function eliminar_precinto(codMed,codPreci,fec,motivo,urlFlow){
    
    var dataPost = {
        idMedidor:codMed, 
        idPreci:codPreci, 
        fecha:fec,  
        moti:motivo
    };
        
    ajaxGeneral("eliminarprecinto.htm", dataPost, function(){
        $("#btnEliminar_MP").button("option","disabled",true);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
            function(mensaje, data){
                $("#mensa").html(mensaje);
                setTimeout(function(){
                    cargaDinamicoComercial(urlFlow,"accionAtras","#administrarMedidorPadre",{
                        id:$("#lblCodMedi").val(),
                        numTab:4
                    });
                },100);
                
            },
            function(mensaje){
                $("#mensa").html(mensaje);
            },
            function(mensaje){
                $("#mensa").html(mensaje);
            }
            );
    },
    function(){
        $("#mensa").text("...Ocurrio algun error en la Transferencia !");
    },
    function(){
        $("#btnEliminar_MP").button("option","disabled",true);   
    });
}


function inicia_cmed_medidorPrecinto(fechaActual){
    $("#btnGuardar_MP").click(function(){
        guardarPrecintoMP_Cmed();
    });
    
    $("#btnEliminar_MP").click(function(){
        $("#dialog-eliminarPrecintoMP_Cmed").dialog("open");
    });
    
    $("#btnCancelar_MP").click(function(){
        cargaDinamicoComercial($("#id_flujo_MP").val(),"accionAtras","#administrarMedidorPadre",{
            id:$("#lblCodMedi").val(),
            numTab:4
        });
    });
    saltoSiguiente("#txtCodPrec_MP","#txtFecha_MP");
    saltoSiguiente("#txtFecha_MP","#txaOpinion_MP");
    saltoSiguiente("#txaOpinion_MP","#btnGuardar_MP"); 
    $( "#txtFecha_MP" ).datepicker({
        showWeek: false, 
        firstDay: 1,
        dateFormat: 'dd/mm/yy',  
        maxDate: fechaActual
    });
    
    ejecutarAccionChangeComponente("#txtFecha_MP", function(){
        $("#txaOpinion_MP").focus()
    });
    $("#btnGuardar_MP").button();
    $("#btnEliminar_MP").button();
    $("#btnCancelar_MP").button();
    estilizaBoton("#btnGuardar_MP",BTN.GUARDAR);
    estilizaBoton("#btnEliminar_MP",BTN.ELIMINAR);
    estilizaBoton("#btnCancelar_MP",BTN.ATRAS_REGRESAR);
    
    crearDialogMensajeConfirmacion("#dialog-guardarPrecintoMP_Cmed", null,
        function(){
            guardar_precinto($("#lblCodMedi").val(),$("#txtCodPrec_MP").val(),$("#txtFecha_MP").val(),$("#txaOpinion_MP").val(),$("#id_flujo_MP").val(),$("#op").val());
            $("#dialog-guardarPrecintoMP_Cmed").dialog('close');
        },
        function(){
            $("#dialog-guardarPrecintoMP_Cmed").dialog('close');
        },
        "\u00BF Seguro que desea guardar el precinto del medidor ?");
        
    crearDialogMensajeConfirmacion("#dialog-eliminarPrecintoMP_Cmed", null,
        function(){
            eliminarPrecintoMP_Cmed();
            $("#dialog-eliminarPrecintoMP_Cmed").dialog('close');
        },
        function(){
            $("#dialog-eliminarPrecintoMP_Cmed").dialog('close');
        },
        "\u00BF Seguro que desea eliminar el precinto del medidor ?");
}

function cargarMiPrecinto(precinto){
    if(precinto!=''){
        var objTO=JSON.parse(precinto);
        $("#txtCodPrec_MP").val(objTO.nro_precinto);
        $("#txtFecha_MP").val(objTO.fech_insta);
        $("#txaOpinion_MP").val(objTO.motivo);
        $("#txtCodPrec_MP").attr('disabled', true);
        $("#op").val("1");
    }else{
        $("#op").val("0");
        $("#btnEliminar_MP").button("option",'disabled', 'disabled');
    }    
}