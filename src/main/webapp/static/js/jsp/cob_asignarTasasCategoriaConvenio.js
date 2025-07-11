function inicializar_cob_asignarTasasCategoriaConvenio(){
    $("#btnGuardarATCC_Cob").click(function(){
        
        var data = [
        {
            id:"#idCategoriaATCC_Cob",
            descripcion:"CATEGORIA"
        },

        {
            id:"#idTipoConvenioATCC_Cob",
            descripcion:"TIPO_CONVENIO"
        },

        {
            id:"#nuevaTasaATCC_Cob",
            descripcion:"TASA"
        }
        ]                           
        
        var mensaje = evaluarCamposVacios(data);
        if($.trim(mensaje).length!=0){  
            $("#mensajeATCC_Cob").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }
        else{
            var idAmbitoTarifario =  trim($("#tasa_actual_ATCC_Cob").val());
            //if(idAmbitoTarifario.length == 0){
            $("#dialog-ConfirmaGuardarATCC_Cob").dialog("open");
        //}
                         
        }
    });
    
    
    $("#btnBuscarATCC_Cob").click(function(){
        buscaAmbitoTarifarioDistrito(true);   
    });
    
    $("#btnCancelarATCC_Cob").click(function(){
        cerrarPestania();
    });
}
function cargarComponentesDistritoATCC_Mac(listaCategorias,listaTipoConvenio){
    cargaDataAutoComp(listaCategorias, "#idCategoriaATCC_Cob", "#descCategoriaATCC_Cob", "#idTipoConvenioATCC_Cob", 
        function(id){
            var id_tip=trim($("#idTipoConvenioATCC_Cob").val());
            if(id_tip.length!=0){
                ajaxGeneral("buscarCategoriaTasasConvenios.htm", {
                    id_categoria:id,
                    id_tipo_convenio:id_tip
                }, 
                function(){}, function(datar){
                    ejecutarSuccessDefault(datar, function(msg,datat){
                        //var tasa=JSON.parse(datat)
                        $("#tasa_actual_ATCC_Cob").val(datat);
                        $("#mensajeATCC_Cob").html(msg);
                    }, function(msg){}, function(msg){})
                }, function(){}, function(){});
            }
        }, 1, '8010', null);
        
    cargaDataAutoComp(listaTipoConvenio , "#idTipoConvenioATCC_Cob", "#descTipoConvenioATCC_Cob", "#nuevaTasaATCC_Cob",
        function(id){
            var id_cat=trim($("#idCategoriaATCC_Cob").val());
            if(id_cat.length!=0){
                ajaxGeneral("buscarCategoriaTasasConvenios.htm", {
                    id_categoria:id_cat,
                    id_tipo_convenio:id
                }, 
                function(){}, function(datar){
                    ejecutarSuccessDefault(datar, function(msg,datat){
                        //var tasa=JSON.parse(datat)
                        $("#tasa_actual_ATCC_Cob").val(datat);
                        $("#mensajeATCC_Cob").html(msg);
                    }, function(msg){}, function(msg){})
                }, function(){}, function(){});
            }
        });
    
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarATCC_Cob", null,
        function(){
            guardarCategoriaTasaConvenio();
        },null,"&#191; ESTA SEGURO QUE DESEA GUARDAR LA TASA CONVENIO CATEGORIA ?");
        
    /*EN CASE SE KIERA HACER UN HISTORICO DE LA TABLA
     *crearDialogMensajeConfirmacion("#dialog-ConfirmaModificarATCC_Cob", null,
        function(){
            modificarDistritoAmbitoTarifario();
        },null,"&#191;  ESTA SEGURO QUE DESEA GUARDAR LA TASA CONVENIO CATEGORIA ?");
        */
    $("#btnGuardarATCC_Cob").button();       
    $("#btnCancelarATCC_Cob").button();
    $("#btnBuscarATCC_Cob").button(); 
    estilizaBoton("#btnGuardarATCC_Cob", BTN.GUARDAR);
    estilizaBoton("#btnCancelarATCC_Cob", BTN.CANCELAR);
    estilizaBoton("#btnBuscarATCC_Cob", BTN.BUSCAR);
    $("#idCategoriaATCC_Cob").focus();
    saltoSiguiente("#nuevaTasaATCC_Cob", "#btnGuardarATCC_Cob");
}
function guardarCategoriaTasaConvenio(){
    ajaxGeneral("guardarCategoriaTasasConvenios.htm", {
        id_categoria:$("#idCategoriaATCC_Cob").val(),
        id_tipo_convenio:$("#idTipoConvenioATCC_Cob").val(),
        nueva_tasa:$("#nuevaTasaATCC_Cob").val()
            
    },
    function(){
        $("#btnGuardarATCC_Cob").button("option","disabled",true);
    }, 
    function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datar){
                $("#mensajeATCC_Cob").html(msg);
            },  
            function(msg){
                $("#mensajeATCC_Cob").html(msg);
            }, function(msg){
                $("#mensajeATCC_Cob").html(msg);
            })
    }, function(){}, function(){
        $("#btnGuardarATCC_Cob").button("option","disabled",false);
    });
   
}


function after_ready_cob_asignarTasasCategoriaConvenio(listaCategorias,listaTipoConvenio){
    cargarComponentesDistritoATCC_Mac(listaCategorias,listaTipoConvenio);
                 
 
  
}