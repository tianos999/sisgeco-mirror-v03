var tablaRRS_Med = "#listSecuenciasRRS_Med";
var rutasLecturaRRS_Med = [];
function inicializar_cat_rutaRepartoSuministros(){
    $("#btnBuscarRRS_Cat").click(function(){
        var numInscripcion = trim($("#txtSuminitroRRS_Cat").val());
        isNotVacio(numInscripcion)? muestraSuministroRRS_Cat(numInscripcion):$("#txtSuminitroRRS_Cat").focus();
    });

    $("#btnSecuenciarSuministroRRS_Cat").click(function(){
        $("#btnSecuenciarSuministroRRS_Cat").blur();
        var comSecuenciar = [
        {
            id:"#txtNumInscripRRS_Cat", 
            descripcion:"NUMERO_SUMINISTRO"
        },

        {
            id:"#txtRutaRepartoRRS_Cat", 
            descripcion:"RUTA_LECTURA"
        },

        {
            id:"#txtNumSecuenciaRRS_Cat", 
            descripcion:"SECUENCIA_LECTURA"
        }
        ];
        var mensaje = evaluarCamposVacios(comSecuenciar);
        if($.trim(mensaje).length!=0){  
            $("#mensajeRRS_Cat").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        }
        else if(!isNumeric($("#txtNumInscripRRS_Cat").val())){                
            $("#mensajeRRS_Cat").html("<span class='lbFracaso'> N&Uacute;MERO DE SUMINISTRO DEBE SER N&Uacute;MERO</span>");
        }
        else if(!isNumeric($("#txtRutaRepartoRRS_Cat").val())){                
            $("#mensajeRRS_Cat").html("<span class='lbFracaso'> RUTA DE LECTURA DEBE SER N&Uacute;MERO</span>");
        }
        else if(!isNumeric($("#txtNumSecuenciaRRS_Cat").val())){                
            $("#mensajeRRS_Cat").html("<span class='lbFracaso'>SECUENCIA DE LECTURA DEBE SER N&Uacute;MERO</span>");
        }
        else{
            $("#dialog-ConfirmaSecuenciarSuministroRRS_Cat").dialog("open");
        }
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaSecuenciarSuministroRRS_Cat", null,
        function(){
            secuencia_reparto();
        },null,"&#191;ESTA SEGURO QUE DESEA SECUENCIAR EL SUMINISTRO?");
    $("#btnVerSecuenciaRRS_Cat").click(function(){
        verificarDatosVerRRS_Med();
    });
}
function after_ready_cat_rutaRepartoSuministros(){
    $("#txtSuminitroRRS_Cat").focus();
    $("#btnSecuenciarSuministroRRS_Cat").button();
    $("#btnBuscarRRS_Cat").button();
    $("#btnVerSecuenciaRRS_Cat").button(); 
    estilizaBoton("#btnSecuenciarSuministroRRS_Cat", BTN.GUARDAR);
    estilizaBoton("#btnBuscarRRS_Cat", BTN.BUSCAR);
    estilizaBoton("#btnVerSecuenciaRRS_Cat", BTN.BUSCAR);
    $("#btnSecuenciarSuministroRRS_Cat").button('option','disabled',true);
    $("#txtRutaLecturaRRS_Cat").attr('disabled',true);
    $("#txtNumSecuenciaRRS_Cat").attr('disabled',true);
    $("#txtObvRRSS_Cat").attr('disabled',true);
    $("#btnVerSecuenciaRRS_Cat").button('option','disabled',true);
    saltoSiguiente("#txtSuminitroRRS_Cat","#btnBuscarRRS_Cat","num");
    saltoSiguiente("#txtRutaLecturaRRS_Cat","#txtNumSecuenciaRRS_Cat");
    saltoSiguiente("#txtNumSecuenciaRRS_Cat","#txtObvRRSS_Cat","num");
    saltoSiguiente("#txtObvRRSS_Cat","#btnSecuenciarSuministroRRS_Cat");
    buscaEscogeSuministro({
        input:'#txtSuminitroRRS_Cat',
        btn:'#btnBuscarRRS_Cat'
    });
    crearTablaRRS_Med();
}
function secuencia_reparto(){
    var data = new Object();
    data.idRuta = obtenerNumCorrRutaRRS_Med($("#txtRutaRepartoRRS_Cat").val());
    data.numInscripcion = $("#txtNumInscripRRS_Cat").val();
    data.numSecuencia = $("#txtNumSecuenciaRRS_Cat").val();
    data.obvs = $("#txtObvRRSS_Cat").val();
    data.idProv = $("#txtIdProvinciaRRS_Cat").val();
    data.idDist = $("#txtIdDistritoRRS_Cat").val();
    ajaxGeneral("guardarSecuenciaReparto.htm", data,function(){
        $("#mensajeRRS_Cat").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnSecuenciarSuministroRRS_Cat").button('option','disabled',true);
        adcoui("#btnBuscarRRS_Cat", false);
        bloqueaContenedor("#divPadreLC_Cat");   
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeRRS_Cat").html(msg);         
            verSecuenciasRRS_Med();
        }, function(msg){            
            $("#mensajeRRS_Cat").html(msg); 
            $("#txtSuminitroRRS_Cat").focus(); 
            $("#btnSecuenciarSuministroRRS_Cat").button('option','disabled',true);
            $("#txtRutaLecturaRRS_Cat").attr('disabled',true);
            $("#txtNumSecuenciaRRS_Cat").attr('disabled',true);
            $("#txtObvRRSS_Cat").attr('disabled',true);
            $("#btnSecuenciarSuministroRRS_Cat").button("option","disabled",false);
//            reiniciarTablaRRS_Med();            
        }, function(msg){
            $("#mensajeRRS_Cat").html(msg);                
            $("#btnSecuenciarSuministroRRS_Cat").button("option","disabled",false);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeRRS_Cat").html(errorThrown);            
        $("#btnSecuenciarSuministroRRS_Cat").button('option','disabled',false);
    }, function(){
        desbloqueaContenedor("#divPadreLC_Cat"); 
        $("#txtSuminitroRRS_Cat").val('');
        $("#btnSecuenciarSuministroRRS_Cat").button('option','disabled',true);
        adcoui("#btnBuscarRRS_Cat", true);
    });
}
    
function muestraSuministroRRS_Cat(numInscripcion){
    ajaxGeneral("buscarSuministroSecuenciarReparto.htm", {
        numInscripcion:numInscripcion
    }, 
    function(){
        $("#btnBuscarRRS_Cat").blur();
        bloqueaContenedor("#divAdminAguaDesague");
        $("#mensajeRRS_Cat").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");  
        $("#txtNombreRRS_Cat").val('');
        $("#txtDirRRS_Cat").val('');
        $("#txtCodCatRRS_Cat").val('');
        $("#txtNumInscripRRS_Cat").val('');
        $("#txtSectorComercialSuministroRRS_Cat").val("");
        $("#formRRS_Cat").get(0).reset();
        $("#btnBuscarRRS_Cat").button("option","disabled",true);
        $("#btnSecuenciarSuministroRRS_Cat").button("option","disabled",true);        
        $("#txtRutaLecturaRRS_Cat").attr('disabled',true);
        $("#txtRutaRepartoRRS_Cat").attr("readonly",true);
        $("#txtNumSecuenciaRRS_Cat").attr('disabled',true);
        $("#txtObvRRSS_Cat").attr('disabled',true);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(msg,dat){
                $("#mensajeRRS_Cat").html("<span class='lbinfo2'>SUMINISTRO ENCONTRADO</span>");
                var datar=JSON.parse(dat);
                var data = datar.suministroHeader;
                $("#txtNumInscripRRS_Cat").val(data.numInscripcion);
                $("#txtNombreRRS_Cat").val(data.nombreCliente);
                $("#txtDirRRS_Cat").val(data.direccionPredio);
                $("#txtCodCatRRS_Cat").val(data.codCatastral);
                if($("#txtIdProvinciaRRS_Cat").val() == 0){
                    $("#txtIdProvinciaRRS_Cat").val(data.provincia);
                }
                if($("#txtIdDistritoRRS_Cat").val() == 0){
                    $("#txtIdDistritoRRS_Cat").val(data.distrito);
                }
                $("#btnSecuenciarSuministroRRS_Cat").button('option','disabled',true);
                $("#txtRutaLecturaRRS_Cat").attr('disabled',false);
                $("#txtNumSecuenciaRRS_Cat").attr('disabled',false);               
                $("#txtObvRRSS_Cat").attr('disabled',false);
                $("#txtRutaRepartoRRS_Cat").attr("readonly",false);
                llenarDatosCuerpoRRS_Med(datar.listaRutas);
                cargaDataAutoComp(datar.listaRutas,
                    "#txtRutaRepartoRRS_Cat", "#txtDescRutaRepartoRRS_Cat","#txtNumSecuenciaRRS_Cat",
                    function(){
                        var numCorrRuta= obtenerNumCorrRutaRRS_Med($("#txtRutaRepartoRRS_Cat").val());
                        reiniciarTablaRRS_Med();
                        buscarSecuenciaReparto(numInscripcion, numCorrRuta);
                    }, 1, null, function(){
                    });
                if(datar.listaRutas.length==0){
                    $(".datosRutaReparto_cat").attr("disabled", true);
                    $("#mensajeRRS_Cat").html("<span class='lbFracaso'>NO SE ENCONTRARON RUTAS DE REPARTO EN EL SECTOR DEL SUMINISTRO</span>");
                    reiniciarTablaRRS_Med();
                }else{
                    $(".datosRutaReparto_cat").attr("disabled", false);
                }
                $("#txtSectorComercialSuministroRRS_Cat").val(datar.sectorComercialSuministro);
                $("#txtRutaRepartoRRS_Cat").focus();  
                if(datar.numRutaLectura != 0){
                    buscarSecuenciaReparto(numInscripcion, datar.numCorrRutaLectura); 
                    asignarValorAC( "#txtRutaRepartoRRS_Cat", "#txtDescRutaRepartoRRS_Cat", datar.numRutaLectura);
                }
            },                    
            function(msg){
                $("#mensajeRRS_Cat").html(msg);
            }, function(msg){
                $("#mensajeRRS_Cat").html(msg);
            });
    }, 
    function(){}, 
        function(){            
            $("#btnBuscarRRS_Cat").button("option","disabled",false);
            $("#btnBuscarRRS_Cat").blur();
        }
        );    
}

function mensajeInconsistenciaRRS_Cat(){
    var sectorComercialSuministro = $("#txtSectorComercialSuministroRRS_Cat").val();
    var sectorComercialRuta = $("#txtSectorComercialDeRutaRRS_Cat").val();
    if(sectorComercialSuministro !== sectorComercialRuta){
        $("#mensajeRRS_Cat").html("<span class='lbFracaso'>SECTOR DE RUTA DE REPARTO ("+ sectorComercialRuta +") ES DIFERENTE AL SECTOR DEL SUMINISTRO ("+ sectorComercialSuministro +")</span>");
    }
}
function buscarSecuenciaReparto(numInscripcion, idRuta){
    $("#txtNumSecuenciaRRS_Cat").val('');
    $("#txtObvRRSS_Cat").val('');
    ajaxGeneral("buscarSecuenciaReparto.htm", {
        numInscripcion:numInscripcion,
        idRuta: idRuta
    }, 
    function(){
        $("#btnBuscarRRS_Cat").blur();
        $("#mensajeRRS_Cat").html("<span class='lbinfo2'>BUSCANDO SI SUMINISTRO TIENE SECUENCIA...</span>");  
        $("#btnBuscarRRS_Cat").button("option","disabled",true);
        $("#btnSecuenciarSuministroRRS_Cat").button("option","disabled",true);        
        $("#txtNumSecuenciaRRS_Cat").attr('disabled',true);
        $("#txtObvRRSS_Cat").attr('disabled',true);         
        $("#btnVerSecuenciaRRS_Cat").button('option','disabled',true);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(msg,dat){                
                var datar=JSON.parse(dat);
                if(datar.tipoRpta == '1'){
                    $("#mensajeRRS_Cat").html("<span class='lbinfo2'>SUMINISTRO YA HA SIDO SECUENCIADO EN "+datar.descRutaReparto+", PUEDE MODIFICAR</span>");
                    $("#txtSectorComercialDeRutaRRS_Cat").val(datar.sectorComercialDeRuta);
                    $("#txtNumSecuenciaRRS_Cat").val(datar.numerosecuencia);
                    $("#txtObvRRSS_Cat").val(datar.observacion);
                    $("#btnSecuenciarSuministroRRS_Cat").button('option','disabled',false);
                    $("#txtNumSecuenciaRRS_Cat").attr('disabled',false);
                    $("#txtObvRRSS_Cat").attr('disabled',false);   
                    $("#txtNumSecuenciaRRS_Cat").focus(); 
                    
                }else{
                    $("#mensajeRRS_Cat").html("<span class='lbinfo2'>SUMINISTRO NO TIENE SECUENCIA EN "+datar.descRutaReparto+", COMPLETE LOS CAMPOS</span>");
                    $("#txtSectorComercialDeRutaRRS_Cat").val(datar.sectorComercialDeRuta);
                    $("#btnSecuenciarSuministroRRS_Cat").button('option','disabled',false);
                    $("#txtNumSecuenciaRRS_Cat").attr('disabled',false);
                    $("#txtObvRRSS_Cat").attr('disabled',false);    
                    $("#txtNumSecuenciaRRS_Cat").focus();
                }  
                $("#btnVerSecuenciaRRS_Cat").button('option','disabled',false);
                mensajeInconsistenciaRRS_Cat();
            },                    
            function(msg){                
                $("#mensajeRRS_Cat").html(msg);
            }, function(msg){
                $("#mensajeRRS_Cat").html(msg);
            });
    }, 
    function(){}, 
        function(){            
            $("#btnBuscarRRS_Cat").button("option","disabled",false);
            $("#btnBuscarRRS_Cat").blur();
        }
        );    
}
function crearTablaRRS_Med(){      
    var c = ['Secuencia','Suministro','Cod. Catastral'];
    var cm = [
    {
        name:'pkTableBeanBindingSecuencia_reparto.numSecReparto',
        index:'pkTableBeanBindingSecuencia_reparto.numSecReparto', 
        width:'1', 
        align:'center', 
        sorttype:"int", 
        sortable:false,       
        key:true
    },{
        name:'pkTableBeanBindingSecuencia_reparto.numInscripcion',
        index:'pkTableBeanBindingSecuencia_reparto.numInscripcion', 
        width:'1', 
        align:'center', 
        sorttype:"int",
        sortable:false
    },{
        name:'codCatastral',
        index:'codCatastral', 
        width:1, 
        align:'center', 
        sortable:false
    }];
    jQuery(tablaRRS_Med).jqGrid({
        data: [],
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '250px',
        width:250,
        rowNum:10,
        rowList:[10,15],
        colNames:c,        
        colModel:cm,
        viewrecords: true,
        sortname: 'pkTableBeanBindingSecuencia_reparto.numSecLectura',
        caption:"SECUENCIAS DE RUTA REPARTO N&deg:",
        groupingView : {
            groupField : ['pkTableBeanBindingSecuencia_reparto.numSecuencia']
        },
        pager:"#plistSecuenciasRRS_Med"
    });         
}
function verificarDatosVerRRS_Med(){
    var numRuta = $("#txtRutaRepartoRRS_Cat").val();
    reiniciarTablaRRS_Med();
    if(numRuta.length==0){
        setMensaje("#mensajeSS_Med","CAMPO FALTANTE: RUTA DE REPARTO",3);
        $("#txtRutaRepartoRRS_Cat").focus();
        return;
    }    
    verSecuenciasRRS_Med();
}
function verSecuenciasRRS_Med(){
    var numRuta = $("#txtRutaRepartoRRS_Cat").val();
    var numCorrRuta = obtenerNumCorrRutaRRS_Med(numRuta);
    var dataToSend = {
        numCorrRuta:numCorrRuta
    };
    ajaxGeneral("obtenerSecuenciasReparto.htm", dataToSend, function(){
        adcoui("#btnVerSecuenciaRRS_Cat", false);
        setMensaje("#mensajeRRS_Cat","OBTENIENDO SECUENCIAS",1);    
        reiniciarTablaRRS_Med();
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, datare){
                var listaSecuencia = JSON.parse(datare);
                setMensaje("#mensajeRRS_Cat",mensaje,0);         
                $(tablaRRS_Med).setGridParam({
                    data: listaSecuencia
                });
                $(tablaRRS_Med).setCaption("SECUENCIAS DE RUTA REPARTO N&deg: "+numRuta);
                $(tablaRRS_Med).trigger('reloadGrid');           
            }, function(mensaje){
                setMensaje("#mensajeRRS_Cat",mensaje,0);    
            }, function(mensaje){
                setMensaje("#mensajeRRS_Cat",mensaje,0);    
            }, true);
    }, function(a,b,errorThrow){
        setMensaje("#mensajeRRS_Cat",errorThrow,0);    
    }, function(){
        adcoui("#btnVerSecuenciaRRS_Cat", true);
    });    
}
function llenarDatosCuerpoRRS_Med(listaRutas){ 
    rutasLecturaRRS_Med = [];
    $.each(listaRutas,function(){
        this.numCorrRutaLectura = this.tipo;
        rutasLecturaRRS_Med.push(this);
    });
}
function obtenerNumCorrRutaRRS_Med(numRuta){    

    for(var i in rutasLecturaRRS_Med){
        if(rutasLecturaRRS_Med[i].id == numRuta ){
            return rutasLecturaRRS_Med[i].numCorrRutaLectura;
        }   
    }
    return null;
}
function reiniciarTablaRRS_Med(){
    $(tablaRRS_Med).clearGridData();
    $(tablaRRS_Med).trigger('reloadGrid'); 
    $(tablaRRS_Med).setCaption("SECUENCIAS DE RUTA REPARTO N&deg: ");
}
function actualizarListaRutasRepartoRRS_Cat(idProvincia, idDistrito, idSectorComercial){
    ajaxGeneral("obtenerRutasRepartoTO.htm", {
        idProvincia:idProvincia, 
        idDistrito:idDistrito, 
        idSectorComercial:idSectorComercial
    }, 
    function(){
        estilosInicioBusquedaAC("#txtRutaRepartoRRS_Cat", "#txtDescRutaRepartoRRS_Cat");
    }, 
    function(datare){
        var datarjson = JSON.parse(datare);
        llenarDatosCuerpoRRS_Med(datarjson);
        cargaDataAutoComp(datarjson, 
            "#txtRutaRepartoRRS_Cat", "#txtDescRutaRepartoRRS_Cat","#txtNumSecuenciaRRS_Cat",
            function(id, data){
                reiniciarTablaRRS_Med();            
            }, 1, null, function(){
                actualizarListaRutasRepartoRRS_Cat(idProvincia, idDistrito, idSectorComercial);
            });
        estilosFinBusquedaAC("#txtRutaRepartoRRS_Cat", "#txtDescRutaRepartoRRS_Cat");        
        if(datare!='[]'){            
        }else{            
            $("#txtDescRutaRepartoRRS_Cat").addClass("lbFracaso");
            $("#txtDescRutaRepartoRRS_Cat").val(".:.ERROR.:.");
        }
    }, 
    function(){}, 
    function(){            
            $("#txtRutaRepartoRRS_Cat").focus();
    });
 
}
