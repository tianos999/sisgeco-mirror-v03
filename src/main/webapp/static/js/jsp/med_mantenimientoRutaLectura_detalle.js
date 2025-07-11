function inicializar_med_mantenimientoRutaLectura_detalle(){
    
    obtenerGrupos("#txtId_Grupo_MRLD", "#txtDesc_Grupo_MRLD", "#txtId_Ruta_MRLD", false);
    
    $("#btn_Regresar_MRLD").click(function(){
        cargaDinamicoComercial($("#id_flujoMRLD").val(), "accionAtrasAdminRutaLect", "#cat_Mant_Tabla_RUTAS_LECTURASD", {});
    });
    
    $("#btn_Guardar_MRLD").click(function(){
        var compMRLD_Cat = [
         {
            id:"#txtId_Sector_MRLD" , 
            descripcion : "SECTOR_COMERCIAL"
        },
        {
            id:"#txtId_Ruta_MRLD" , 
            descripcion : "RUTA"
        },
        {
            id:"#txtDescripcion_MRLD" , 
            descripcion : "DESCRIPCI&Oacute;N"
        },
        {
            id:"#txtNombreAnt_MRLD" , 
            descripcion : "RUTA_ANTERIOR"
        }
        ];
        
        var mensaje = evaluarCamposVacios(compMRLD_Cat);

        if($.trim(mensaje).length!=0){
            $("#mensaje_MRLD").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            $("#dialog-divRutaLectura_MRLD").dialog("open");   
        }
    });
    $("#btn_darBaja_MRLD").click(function(){
        if($("#txtCantSec_MRLD").val()==0){
            $("#dialog-darBajaRutaLectura_MRLD").dialog("open");   
        }
        else{
            $("#mensaje_MRLD").html("<span class='lbFracaso'>LA RUTA CUENTA CON SECUENCIAS ASIGNADAS</span>");
        }
    });
}
function guardarRutaLectura_MRLD(){
    var data={
        idProvincia:$("#txtId_Provincia_MRLD").val(),
        idDistrito:$("#txtId_Distrito_MRLD").val(),
        idCorrelRuta:$("#txtId_Corr_Ruta_MRLD").val(),
        idRuta:$("#txtId_Ruta_MRLD").val(),
        idSector:$("#txtId_Sector_MRLD").val(),
        idGrupo:$("#txtId_Grupo_MRLD").val(),
        descripcion:esn($("#txtDescripcion_MRLD").val()),
        nombreAnt:$("#txtNombreAnt_MRLD").val(),
        fechaAlta:$("#txtFechaAlta_MRLD").val(),
        fechaBaja:$("#txtFechaBaja_MRLD").val()
    };
    ajaxGeneral("guardarRutasLectura.htm", data, function(){
        bloquearBotones_MRLD(true);
    }, function(datar){
        ejecutarSuccessDefault(datar,function(msg,data){
            $("#mensaje_MRLD").html(msg);
        },function(msg){
            $("#btn_Guardar_MRLD").button("option","disabled",false);
            $("#mensaje_MRLD").html(msg)
        }, function(msg){
            $("#btn_Guardar_MRLD").button("option","disabled",false);
            $("#mensaje_MRLD").html(msg)
        })
    },function(){},function(){
        $("#btn_Regresar_MRLD").button("option","disabled",false);
    },false);
}

function darBajaRutaLectura_MRLD(){
    ajaxGeneral("darBajaRutasLectura.htm",{
        idCorrelRuta:$("#txtId_Corr_Ruta_MRLD").val()
    }, function(){
        bloquearBotones_MRLD(true);
    },
    function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaje_MRLD").html(msg);
        },function(msg){
            $("#btn_darBaja_MRLD").button("option","disabled",false);
            $("#mensaje_MRLD").html(msg);
        },function(msg){
            $("#btn_darBaja_MRLD").button("option","disabled",false);
            $("#mensaje_MRLD").html(msg);
        });
    }, function(){},function(){
        $("#btn_Regresar_MRLD").button("option","disabled",false);
    });
}

function bloquearBotones_MRLD(boo){
    $("#btn_Guardar_MRLD").button("option","disabled",boo);
    $("#btn_darBaja_MRLD").button("option","disabled",boo);
    $("#btn_Regresar_MRLD").button("option","disabled",boo);
}
function after_ready_med_mantenimientoRutaLectura_detalle(listaProvincias,usuarioProvincia,usuarioDistrito,usuarioZonal,idCorrelRutaParametro){

    $("#btn_Guardar_MRLD").button();
    estilizaBoton("#btn_Guardar_MRLD", BTN.GUARDAR);
    $("#btn_darBaja_MRLD").button();
    estilizaBoton("#btn_darBaja_MRLD", BTN.ELIMINAR);
    $("#btn_Regresar_MRLD").button();
    estilizaBoton("#btn_Regresar_MRLD", BTN.ATRAS_REGRESAR);   
    $("#txtFechaAlta_MRLD").attr("disabled",true);
    $("#txtFechaBaja_MRLD").attr("disabled",true);
    $("#txtFechaAlta_MRLD").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy'
    });
    $("#txtFechaBaja_MRLD").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy'
    });

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias, 
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtId_Provincia_MRLD",
        descCompProvincia : "#txtDesc_Provincia_MRLD",
        idCompDistrito : "#txtId_Distrito_MRLD",
        descCompDistrito : "#txtDesc_Distrito_MRLD",
        idCompSiguiente: "#txtId_Sector_MRLD",
        funcionDistrito : funcionDistritoAutoCompMed_MRLD
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito); 
   
    saltoSiguiente("#txtId_Ruta_MRLD","#txtDescripcion_MRLD",'num');
    saltoSiguiente("#txtDescripcion_MRLD","#txtNombreAnt_MRLD",'car');
    saltoSiguiente("#txtNombreAnt_MRLD","#btn_Guardar_MRLD",'num');

    if(idCorrelRutaParametro!='-1'){

        ajaxGeneral("buscarRutaLectura_MRLD.htm",{
            idCorrelRuta:$("#txtId_Corr_Ruta_MRLD").val()
        }, 
        function(){
            bloqueaContenedor("#cat_Mant_Tabla_RUTAS_LECTURASD");            
            setMensaje("#mensaje_MRLD","BUSCANDO...",1);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar,function(msg,data){
                $("#mensaje_MRLD").html(msg);
                var datat=JSON.parse(data);
                $("#txtId_Ruta_MRLD").val(datat.idRuta);
                asignarValorAC("#txtId_Provincia_MRLD","#txtDesc_Provincia_MRLD",datat.idProvincia);
                obtenerDistritos(datat.idProvincia, datat.idDistrito, "#txtId_Distrito_MRLD", "#txtDesc_Distrito_MRLD",null, 
                    null, true, false);  
                asignarValorAC("#txtId_Distrito_MRLD","#txtDesc_Distrito_MRLD",datat.idDistrito);

                if(!(datat.idSector==''||datat.idSector==null||datat.idSector==undefined)){
                    obtenerSectorComercial(datat.idProvincia, datat.idDistrito,"#txtId_Sector_MRLD", "#txtDesc_Sector_MRLD", "#txtId_Grupo_MRLD", null, false, false);
                    asignarValorAC("#txtId_Sector_MRLD","#txtDesc_Sector_MRLD",datat.idSector);
                }   
                if(!(datat.idGrupo==''||datat.idGrupo==null||datat.idGrupo==undefined)){
                    asignarValorAC("#txtId_Grupo_MRLD", "#txtDesc_Grupo_MRLD", datat.idGrupo);
                }
                $("#txtDescripcion_MRLD").val(datat.descripcion);
                $("#txtNombreAnt_MRLD").val(datat.idRutaAntes);
                $("#txtFechaAlta_MRLD").val(datat.fechaAlta);
                $("#txtFechaBaja_MRLD").val(datat.fechaBaja);
                $("#txtCantSec_MRLD").val(datat.cantSec);
                $("#txtId_Ruta_MRLD").focus();
                if(!eval(datat.flagHabilitado)){
                    bloquearBotones_MRLD(true);
                    $("#btn_Regresar_MRLD").button("option","disabled",false);
                }
            },function(msg){
                $("#mensaje_MRLD").html(msg);
            },function(msg){
                $("#mensaje_MRLD").html(msg);

            });

        }, function(){},function(){
            desbloqueaContenedor("#cat_Mant_Tabla_RUTAS_LECTURASD");
        },false);
    }else{
        $("#btn_darBaja_MRLD").button("option","disabled",true);
        $("#txtId_Corr_Ruta_MRLD").val("Por Generar");

    }
    crearDialogMensajeConfirmacion("#dialog-divRutaLectura_MRLD", null,function(){
        guardarRutaLectura_MRLD();
    },null,"DESEA GUARDAR LA RUTA DE LECTURA?");
    crearDialogMensajeConfirmacion("#dialog-darBajaRutaLectura_MRLD", null,function(){
        darBajaRutaLectura_MRLD();
    },null,"DESEA DAR DE BAJA A LA RUTA DE LECTURA?");
}

function funcionDistritoAutoCompMed_MRLD(idProvincia){
    return function(idDistrito){       
        obtenerSectorComercial(idProvincia, idDistrito,"#txtId_Sector_MRLD", "#txtDesc_Sector_MRLD", "#txtId_Grupo_MRLD");
             
    }
}
