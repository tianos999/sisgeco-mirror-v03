function inicializar_med_registrar_resultado_inspeccion(){
    crearComponentesRRI_Med();
    asignarEventosRRI_Med();
    iniciarRRI_Med();    
}

function verificarDatosGuardarRRI_Med(){
    var cant=0;        
    if($("#divInspEjecRRI_Med").html().length>0){
        cant++;
    }
    if($("#divHayFugasRRI_Med").html().length>0){
        cant++;
    }
    if($("#divEPSCulpableRRI_Med").html().length>0){
        cant++;
    }
    if(cant!=2){
        $("#mensaje_RN_Med").html("<span class='lbFracaso'>INGRESE TODOS RESULTADOS DE LA INSPECCION</span>");
    }else{        
        $("#dialog-guardarRRI_Med").dialog("open");
    } 
}

function verificarDatosBuscarRRI_Med(){
    
    $("#tbDatosRRI_Med").find(":input").each(function(){        
        $(this).val($(this).defaultValue);
    });
    $("#tbChksRRI_Med").find(":input").each(function(){      
        $(this).attr("checked", false);
    });
    $("#divInspEjecRRI_Med").empty();
    $("#divHayFugasRRI_Med").empty();
    $("#divEPSCulpableRRI_Med").empty();    
    var campos = [
    {
        id:"#txtNumNotficacionRRI_Med",
        descripcion:"NRO_INSPECCION"
    }            
    ];
    var mensaje = evaluarCamposVacios(campos);
    if($.trim(mensaje).length!=0){  
        $("#mensaje_RN_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }
    else{        
        buscarRRI_Med();
    }
}

function buscarRRI_Med(){
    var exito = false;
    var data={
        nro_notificacion:$("#txtNumNotficacionRRI_Med").val()
    }            
    ajaxGeneral("buscarNotificacionInspeccion.htm", data, function(){
        adcoui("#btnBuscarRRI_Med",false);
        adcoui("#btnGuardarRRI_Med",false);        
    },
    function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#hddNroNotficacion_RM_Med").val($("#txtNumNotficacionRRI_Med").val());
                var dat=JSON.parse(datat);
                exito = true;
                $("#mensaje_RN_Med").html(msg);
                $("#txtNumInscripcionRRI_Med").val(dat.num_inscripcion);
                $("#txtNombreRRI_Med").val(dat.nombre);
                $("#txtDireccionRRI_Med").val(dat.direccion);
                $("#txtFechaEmisionRRI_Med").val(dat.fecha_emision);
                $("#txtFechaInspeccionRRI_Med").val(dat.fecha_inspeccion);
                $("#txtHoraInspeccionRRI_Med").val(dat.hora_inspeccion);
                if(eval(dat.flag_inspeccion_ejecutada)!=null){
                    $("#divInspEjecRRI_Med").html("<span class='lbinfo2'>"+(eval(dat.flag_inspeccion_ejecutada)?"SI":"NO")+"</span>");
                    if(eval(dat.flag_eps_culpable)!=null){
                        $("#divEPSCulpableRRI_Med").html("<span class='lbinfo2'>"+(eval(dat.flag_eps_culpable)?"SI":"NO")+"</span>");
                    }else{
                        $("#chkEPSCulpableRRI_Med").attr("disabled",true);
                    }
                    if(eval(dat.flag_exiten_fugas)!=null){
                        $("#divHayFugasRRI_Med").html("<span class='lbinfo2'>"+(eval(dat.flag_exiten_fugas)?"SI":"NO")+"</span>");
                    }else{
                        $("#chkHayFugasRRI_Med").attr("disabled",true);
                    }
                        
                    $("#chkInspEjecRRI_Med").attr("checked",eval(dat.flag_inspeccion_ejecutada));    
                }else{
                    $("#chkHayFugasRRI_Med").attr("disabled",true);
                    $("#divInspEjecRRI_Med").html("<span class='lbinfo2'>NO</span>");
                    $("#divEPSCulpableRRI_Med").html("<span class='lbinfo2'>NO</span>");                        
                }                    
                $("#chkHayFugasRRI_Med").attr("checked",eval(dat.flag_exiten_fugas));
                $("#chkEPSCulpableRRI_Med").attr("checked",eval(dat.flag_eps_culpable));
                $("#chkInspEjecRRI_Med").focus();
                adcoui("#btnGuardarRRI_Med",true);
            }, function(msg){
                $("#mensaje_RN_Med").html(msg);
                    
            }, function(msg){
                $("#mensaje_RN_Med").html(msg);
            });
    },function(){}, function(){
        adcoui("#btnBuscarRRI_Med",true);
        if(exito!==true){
            $("#txtNumNotficacionRRI_Med").focus();
        }
    }, false) ;
}

function guardarRRI_Med(){
    var data={
        nro_notificacion:$("#hddNroNotficacion_RM_Med").val(),
        flag_inspeccion_ejecutada:$("#divInspEjecRRI_Med").html().length>0?$("#chkInspEjecRRI_Med").is(":checked"):null,
        flag_exiten_fugas:$("#divHayFugasRRI_Med").html().length>0?$("#chkHayFugasRRI_Med").is(":checked"):null,
        flag_eps_culpable:$("#divEPSCulpableRRI_Med").html().length>0?$("#chkEPSCulpableRRI_Med").is(":checked"):null
    };
    var exito = false;
    ajaxGeneral("registrarResultadoInspeccion.htm", data, function(){
        setMensaje("#mensaje_RN_Med", "GUARDANDO...",1);
        adcoui("#btnBuscarRRI_Med", false);
        adcoui("#btnGuardarRRI_Med", false);
    },
    function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                exito = true;
                $("#mensaje_RN_Med").html(msg);                        
            }, function(msg){
                $("#mensaje_RN_Med").html(msg);
            }, function(msg){
                $("#mensaje_RN_Med").html(msg);
            })
    },
    function(){}, function(){
        adcoui("#btnBuscarRRI_Med", true);        
        adcoui("#btnGuardarRRI_Med", !exito);
    }, false)
}

function crearComponentesRRI_Med(){
    $("#btnBuscarRRI_Med").button();
    estilizaBoton("#btnBuscarRRI_Med", BTN.BUSCAR);
    $("#btnGuardarRRI_Med").button();
    estilizaBoton("#btnGuardarRRI_Med",BTN.GUARDAR);     
    crearDialogMensajeConfirmacion("#dialog-guardarRRI_Med", null,function(){
        guardarRRI_Med();
    },null,"DESEA GUARDAR RESULTADO INSPECCION?");
}

function chgInspeccionEjecutadaRRI_Med(){
    if($("#chkInspEjecRRI_Med").is(":checked")){
        $("#divInspEjecRRI_Med").html("<span class='lbinfo2'>SI</span>");
        $("#chkHayFugasRRI_Med").attr("checked",false);
        $("#chkHayFugasRRI_Med").attr("disabled",false);
        $("#divHayFugasRRI_Med").html("<span class='lbinfo2'>NO</span>");
        $("#chkEPSCulpableRRI_Med").attr("disabled",true);
        $("#chkEPSCulpableRRI_Med").attr("checked",false);
        $("#divEPSCulpableRRI_Med").html("");
    }else{
        $("#divInspEjecRRI_Med").html("<span class='lbinfo2'>NO</span>");
        $("#chkHayFugasRRI_Med").attr("disabled",true);
        $("#chkHayFugasRRI_Med").attr("checked",false);
        $("#chkEPSCulpableRRI_Med").attr("checked",false);
        $("#chkEPSCulpableRRI_Med").attr("disabled",false);
        $("#divEPSCulpableRRI_Med").html("<span class='lbinfo2'>NO</span>");
        $("#divHayFugasRRI_Med").html("");
    }
}

function asignarEventosRRI_Med(){
    saltoSiguiente("#txtNumNotficacionRRI_Med", "#btnBuscarRRI_Med","num");    
    $("#chkHayFugasRRI_Med").change(function(){
        if($("#chkHayFugasRRI_Med").is(":checked")){
            $("#divHayFugasRRI_Med").html("<span class='lbinfo2'>SI</span>");
        }else{
            $("#divHayFugasRRI_Med").html("<span class='lbinfo2'>NO</span>");
        }
    });
    $("#chkEPSCulpableRRI_Med").change(function(){
        if($("#chkEPSCulpableRRI_Med").is(":checked")){
            $("#divEPSCulpableRRI_Med").html("<span class='lbinfo2'>SI</span>");
        }else{
            $("#divEPSCulpableRRI_Med").html("<span class='lbinfo2'>NO</span>");
        }
    });
    $("#chkInspEjecRRI_Med").change(function(){
        chgInspeccionEjecutadaRRI_Med();        
    });
    $("#btnGuardarRRI_Med").click(function(){
        verificarDatosGuardarRRI_Med();    
    });
    $("#btnBuscarRRI_Med").click(function(){
        verificarDatosBuscarRRI_Med();    
    });    
}

function iniciarRRI_Med(){
    adcoui("#btnGuardarRRI_Med",false);
    $("#txtNumNotficacionRRI_Med").focus();
}