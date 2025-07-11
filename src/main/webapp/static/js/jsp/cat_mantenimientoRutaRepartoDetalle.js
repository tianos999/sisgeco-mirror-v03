function inicializar_cat_mantenimientoRutaReparto_detalle(){
    
    obtenerGrupos("#txtId_Grupo_MRRD", "#txtDesc_Grupo_MRRD", "#txtId_Ruta_MRRD", false);     
    
    $("#btn_Regresar_MRRD").click(function(){
        cargaDinamicoComercial($("#id_flujoMRRD").val(), "accionAtrasAdminRutaReparto", "#cat_Mant_Tabla_ruta_reparto_detalle", {});
    });
    
    $("#btn_Guardar_MRRD").click(function(){        
        var  compMRRD_Cat = [
        {
            id:"#txtId_Provincia_MRRD" , 
            descripcion : "PROVINCIA"
        },
        {
            id:"#txtId_Distrito_MRRD" , 
            descripcion : "DISTRITO"
        },        
        {
            id:"#txtId_Sector_MRRD" , 
            descripcion : "SECTOR"
        },        
//        {
//            id:"#txtId_Grupo_MRRD" , 
//            descripcion : "GRUPO"
//        } ,
{
            id:"#txtId_Ruta_MRRD" , 
            descripcion : "RUTA"
        },
        {
            id:"#txtDescripcion_MRRD" , 
            descripcion : "DESCRIPCI&Oacute;N"
        },

        {
            id:"#txtNombreAnt_MRRD" , 
            descripcion : "RUTA_ANTERIOR"
        }
          
        ]
        if($("#txtId_Corr_Ruta_MRRD").val != -1){
            
        }
        ;
        
        var mensaje = evaluarCamposVacios(compMRRD_Cat);

        if($.trim(mensaje).length!=0){
            $("#mensaje_MRRD").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            $("#dialog-divRutaReparto_MRRD").dialog("open");   
            
        }
    });
    $("#btn_darBaja_MRRD").click(function(){
        if($("#txtCantSec_MRRD").val()==0){
            $("#dialog-darBajaRutaReparto_MRRD").dialog("open");   
        }
        else{
            $("#mensaje_MRRD").html("<span class='lbFracaso'>LA RUTA CUENTA CON SECUENCIAS ASIGNADAS</span>");
        }
    });
}
function guardarRutaReparto_MRRD(){
    var data={
        idProvincia:$("#txtId_Provincia_MRRD").val(),
        idDistrito:$("#txtId_Distrito_MRRD").val(),
        idCorrelRuta:$("#txtId_Corr_Ruta_MRRD").val(),
        idRuta:$("#txtId_Ruta_MRRD").val(),
        idSector:$("#txtId_Sector_MRRD").val(),
        idGrupo:$("#txtId_Grupo_MRRD").val(),
        descripcion:esn($("#txtDescripcion_MRRD").val()),
        nombreAnt:$("#txtNombreAnt_MRRD").val(),
        fechaAlta:$("#txtFechaAlta_MRRD").val(),
        fechaBaja:$("#txtFechaBaja_MRRD").val()
    };
    ajaxGeneral("guardarRutasReparto.htm", data, function(){
        bloquearBotones_MRRD(true);
    }, function(datar){
        ejecutarSuccessDefault(datar,function(msg,data){
            $("#mensaje_MRRD").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
            setTimeout(function(){
                $("#btn_Guardar_MRRD").button('option','disabled',false);
                $("#btn_darBaja_MRRD").button('option','disabled',false);
                $("#btn_Regresar_MRRD").button('option','disabled',true);
                cargaDinamicoComercial($("#id_flujoMRRD").val(), "accionAtrasAdminRutaReparto", "#cat_Mant_Tabla_ruta_reparto_detalle", {});
            },T_NORMAL);
        },function(msg,data){
            var clave = JSON.parse(data);
            if(clave==1)$("#txtId_Ruta_MRRD").focus();
            $("#btn_Guardar_MRRD").button('option','disabled',false);
            $("#btn_Regresar_MRRD").button("option","disabled",false);
            $("#mensaje_MRRD").html(msg);
        }, function(msg){
            $("#btn_Guardar_MRRD").button('option','disabled',false);
            $("#mensaje_MRRD").html(msg);
        })
    },function(){},function(){
        
    },false);
}

function darBajaRutaReparto_MRRD(){
    ajaxGeneral("darBajaRutasReparto.htm",{
        idCorrelRuta:$("#txtId_Corr_Ruta_MRRD").val()
    }, function(){
        bloquearBotones_MRRD(true);
    },
    function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaje_MRRD").html(msg);
        },function(msg){
            $("#mensaje_MRRD").html(msg);
        },function(msg){
            $("#mensaje_MRRD").html(msg);
        });
    }, function(){},function(){
        $("#btn_Regresar_MRRD").button("option","disabled",false);
    });
}

function bloquearBotones_MRRD(boo){
    $("#btn_Guardar_MRRD").button("option","disabled",boo);
    $("#btn_darBaja_MRRD").button("option","disabled",boo);
    $("#btn_Regresar_MRRD").button("option","disabled",boo);
}
function after_ready_cat_mantenimientoRutaReparto_detalle(listaProvincias,usuarioProvincia,usuarioDistrito,usuarioZonal,idCorrelRutaParametro, idProvinciaRuta, idDistritoRuta){

    $("#btn_Guardar_MRRD").button();
    estilizaBoton("#btn_Guardar_MRRD", BTN.GUARDAR);
    $("#btn_darBaja_MRRD").button();
    estilizaBoton("#btn_darBaja_MRRD", BTN.ELIMINAR);
    $("#btn_Regresar_MRRD").button();
    estilizaBoton("#btn_Regresar_MRRD", BTN.ATRAS_REGRESAR);
    
    
    
    /*
    $("#txtFechaAlta_MRRD").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy'
    });
    $("#txtFechaBaja_MRRD").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy'
    });*/

    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:idCorrelRutaParametro=='-1'?usuarioProvincia:idProvinciaRuta,
        usuarioDistrito: idCorrelRutaParametro=='-1'?usuarioDistrito:idDistritoRuta,
        idCompProvincia : "#txtId_Provincia_MRRD",
        descCompProvincia : "#txtDesc_Provincia_MRRD",
        idCompDistrito : "#txtId_Distrito_MRRD",
        descCompDistrito : "#txtDesc_Distrito_MRRD",
        idCompSiguiente: "#txtId_Ruta_MRRD",
        funcionDistrito : funcionDistritoAutoCompCat_MRRD
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito); 
    
    saltoSiguiente("#txtId_Ruta_MRRD","#txtDescripcion_MRRD",'num');
    saltoSiguiente("#txtDescripcion_MRRD","#txtNombreAnt_MRRD",'car');
    saltoSiguiente("#txtNombreAnt_MRRD","#btn_Guardar_MRRD",'num');
    saltoSiguiente("#txtFechaAlta_MRRD","#txtFechaBaja_MRRD",'num');
    saltoSiguiente("#txtFechaBaja_MRRD","#btn_Guardar_MRRD",'num');

    if(idCorrelRutaParametro!='-1'){

        ajaxGeneral("buscarAdminRutaReparto.htm",{
            idCorrelRuta:$("#txtId_Corr_Ruta_MRRD").val()
        }, 
        function(){
            bloqueaContenedor("#cat_Mant_Tabla_ruta_reparto_detalle");            
            setMensaje("#mensaje_MRRD","BUSCANDO...",1);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar,function(msg,data){
                $("#mensaje_MRRD").html(msg);
                var datat=JSON.parse(data);
                $("#txtId_Ruta_MRRD").val(datat.idRuta);
        
                if(!(datat.idSector==''||datat.idSector==null||datat.idSector==undefined)){                    
                    asignarValorAC("#txtId_Sector_MRRD","#txtDesc_Sector_MRRD",datat.idSector);
                }

                if(!(datat.idGrupo==''||datat.idGrupo==null||datat.idGrupo==undefined)){                    
                    asignarValorAC("#txtId_Grupo_MRRD", "#txtDesc_Grupo_MRRD", datat.idGrupo);
                }
                asignarValorAC("#txtId_Distrito_MRRD", "#txtDesc_Distrito_MRRD", idDistritoRuta);
                //$("#txtId_Grupo_MRRD").val(datat.idGrupo);
                $("#txtDescripcion_MRRD").val(datat.descripcion);
                $("#txtNombreAnt_MRRD").val(datat.idRutaAntes);
                $("#txtFechaAlta_MRRD").val(datat.fechaAlta);
                $("#txtFechaBaja_MRRD").val(datat.fechaBaja);
                $("#txtCantSec_MRRD").val(datat.cantSec);
                if(!eval(datat.flagHabilitado)){
                    bloquearBotones_MRRD(true);
                    $("#btn_Regresar_MRRD").button("option","disabled",false);
                }

            },function(msg){
                $("#mensaje_MRRD").html(msg);
            },function(msg){
                $("#mensaje_MRRD").html(msg);

            });

        }, function(){},function(){
            desbloqueaContenedor("#cat_Mant_Tabla_ruta_reparto_detalle");
        },false);
    }else{
        $("#tituloDatSumRUF_Mac").html("NUEVA RUTA DE REPARTO");
        $("#btn_darBaja_MRRD").button("option","disabled",true);
        $("#txtId_Corr_Ruta_MRRD").val("Por Generar");

    }
    crearDialogMensajeConfirmacion("#dialog-divRutaReparto_MRRD", null,function(){
        guardarRutaReparto_MRRD()
    },null,"DESEA GUARDAR LA RUTA DE LECTURA?");
    crearDialogMensajeConfirmacion("#dialog-darBajaRutaReparto_MRRD", null,function(){
        darBajaRutaReparto_MRRD();
    },null,"DESEA DAR DE BAJA A LA RUTA DE LECTURA?");
}
function funcionDistritoAutoCompCat_MRRD(idProvincia){
    return function(idDistrito){
        obtenerSectorComercial(idProvincia, idDistrito,"#txtId_Sector_MRRD", "#txtDesc_Sector_MRRD", "#txtId_Grupo_MRRD");                         
    }
}

