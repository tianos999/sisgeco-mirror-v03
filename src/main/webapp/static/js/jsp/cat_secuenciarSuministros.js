/* 
 * @autor pk
 */
var tablaSS_Med = "#listSecuenciasSS_Med";
var rutasLecturaSS_Med = [];

function inicializar_cat_secuenciarSuministros(){
    crearComponentesSS_Med();
    asignarEventosSS_Med();
    iniciarSS_Med();
}

function iniciarSS_Med(){
    $("#txtSuminitroSS_Med").focus();
    adcoui("#btnSecuenciarSS_Med", false);
    adcoui("#btnVerSecuenciaSS_Med", false);
    habilitarDatosSS_Med(false);    
}

function asignarEventosSS_Med(){
    saltoSiguiente("#txtSuminitroSS_Med","#btnBuscarSS_Med","num");
    saltoSiguiente("#txtRutaLecturaSS_Med","#txtNumSecuenciaSS_Med");
    saltoSiguiente("#txtNumSecuenciaSS_Med","#txtObvsSS_Med","num");
    saltoSiguiente("#txtObvsSS_Med","#btnSecuenciarSS_Med");
    
    $("#btnBuscarSS_Med").click(function(){
        var numInscripcion = trim($("#txtSuminitroSS_Med").val());
        habilitarDatosSS_Med(false);
        limpiarDatosSS_Med();       
        isNotVacio(numInscripcion)? buscarSecuenciaSuministroSS_Med(numInscripcion):$("#txtSuminitroSS_Med").focus();
    });
    
    $("#btnVerSecuenciaSS_Med").click(function(){
        verificarDatosVerSS_Med();
    });

    $("#btnSecuenciarSS_Med").click(function(){
        $("#btnSecuenciarSS_Med").blur();
        var comSecuenciar = [
        {
            id:"#txtNumInscripSS_Med", 
            descripcion:"NUMERO_SUMINISTRO"
        },

        {
            id:"#txtRutaLecturaSS_Med", 
            descripcion:"RUTA_LECTURA"
        },

        {
            id:"#txtNumSecuenciaSS_Med", 
            descripcion:"NUMERO_SECUENCIA"
        }
        ];
        var mensaje = evaluarCamposVacios(comSecuenciar);
        if($.trim(mensaje).length!=0){  
            $("#mensajeSS_Med").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        }
        else if(!isNumeric($("#txtNumInscripSS_Med").val())){                
            $("#mensajeSS_Med").html("<span class='lbFracaso'> N&Uacute;MERO DE SUMINISTRO DEBE SER N&Uacute;MERO</span>");
        }
        else if(!isNumeric($("#txtRutaLecturaSS_Med").val())){                
            $("#mensajeSS_Med").html("<span class='lbFracaso'> RUTA DE LECTURA DEBE SER N&Uacute;MERO</span>");
        }
        else if(!isNumeric($("#txtNumSecuenciaSS_Med").val())){                
            $("#mensajeSS_Med").html("<span class='lbFracaso'>SECUENCIA DE LECTURA DEBE SER N&Uacute;MERO</span>");
        }
        else{
            $("#dialog-ConfirmaSecuenciarSuministroSS_Med").dialog("open");
        }
    });
}

function verificarDatosVerSS_Med(){
    var numRuta = $("#txtRutaLecturaSS_Med").val();
    reiniciarTablaSS_Med();
    if(numRuta.length==0){
        setMensaje("#mensajeSS_Med","CAMPO FALTANTE: RUTA DE LECTURA",3);
        $("#txtRutaLecturaSS_Med").focus();
        return;
    }    
    verSecuenciasSS_Med();
}

function verSecuenciasSS_Med(){
    var numRuta = $("#txtRutaLecturaSS_Med").val();
    var numCorrRuta = obtenerNumCorrRutaSS_Med(numRuta);
    var dataToSend = {
        numCorrRuta:numCorrRuta
    };
    ajaxGeneral("obtenerSecuenciasLectura.htm", dataToSend, function(){
        adcoui("#btnVerSecuenciaSS_Med", false);
        setMensaje("#mensajeSS_Med","OBTENIENDO SECUENCIAS",1);    
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, datare){
                var listaSecuencia = JSON.parse(datare);
                setMensaje("#mensajeSS_Med",mensaje,0);         
                $(tablaSS_Med).setGridParam({
                    data: listaSecuencia
                });
                $(tablaSS_Med).setCaption("SECUENCIAS DE RUTA LECTURA N&deg: "+numRuta);
                $(tablaSS_Med).trigger('reloadGrid');           
            }, function(mensaje){
                setMensaje("#mensajeSS_Med",mensaje,0);    
            }, function(mensaje){
                setMensaje("#mensajeSS_Med",mensaje,0);    
            }, true);
    }, function(a,b,errorThrow){
        setMensaje("#mensajeSS_Med",errorThrow,0);    
    }, function(){
        adcoui("#btnVerSecuenciaSS_Med", true);
    });    
}

function crearTablaSS_Med(){      
    var c = ['Secuencia','Suministro','Cod. Catastral'];
    var cm = [
    {
        name:'pkTableBeanBindingSecuencia_lectura.numSecLectura',
        index:'pkTableBeanBindingSecuencia_lectura.numSecLectura', 
        width:1, 
        align:'center', 
        sorttype:"int", 
        sortable:false,       
        key:true
    },{
        name:'pkTableBeanBindingSecuencia_lectura.numInscripcion',
        index:'pkTableBeanBindingSecuencia_lectura.numInscripcion', 
        sorttype:"int",
        width:1, 
        align:'center', 
        sortable:false
    },{
        name:'codCatastral',
        index:'codCatastral', 
        width:1, 
        align:'center', 
        sortable:false
    }];
    jQuery(tablaSS_Med).jqGrid({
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
        sortname: 'pkTableBeanBindingSecuencia_lectura.numSecLectura',
        caption:"SECUENCIAS DE RUTA LECTURA N&deg:",
        groupingView : {
            groupField : ['pkTableBeanBindingSecuencia_lectura.numSecuencia']
        },
        pager:"#plistSecuenciasSS_Med"
    });         
}

function crearComponentesSS_Med(){    
    $("#btnSecuenciarSS_Med").button();
    $("#btnVerSecuenciaSS_Med").button();    
    $("#btnBuscarSS_Med").button();
    estilizaBoton("#btnSecuenciarSS_Med", BTN.GUARDAR);
    estilizaBoton("#btnBuscarSS_Med", BTN.BUSCAR);
    estilizaBoton("#btnVerSecuenciaSS_Med", BTN.BUSCAR);
    buscaEscogeSuministro({
        input:'#txtSuminitroSS_Med',
        btn:'#btnBuscarSS_Med'
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaSecuenciarSuministroSS_Med", null,
        function(){
            secuenciarSuministroSS_Med();
        },null,"&#191;ESTA SEGURO QUE DESEA SECUENCIAR EL SUMINISTRO?");
    crearTablaSS_Med();
}

//function listSecuenciasSS_Med

function secuenciarSuministroSS_Med(){
    var  numRuta = $("#txtRutaLecturaSS_Med").val();
    var numCorrRuta = obtenerNumCorrRutaSS_Med(numRuta);    
    var dataToSend = {
        numCorrRuta : numCorrRuta,
        numInscripcion : $("#txtNumInscripSS_Med").val(),
        numSecuencia : $("#txtNumSecuenciaSS_Med").val(),
        obvs : $("#txtObvsSS_Med").val()
    };
    var exito = false;
    ajaxGeneral("guardarSecuenciaLectura.htm", dataToSend,function(){
        setMensaje("#mensajeSS_Med","Guardando...",1);
        adcoui("#btnSecuenciarSS_Med", false);
        adcoui("#btnBuscarSS_Med", false);
        adcoui("#btnVerSecuenciaSS_Med", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeSS_Med").html(msg);
            exito = true;
        }, function(msg){
            $("#mensajeSS_Med").html(msg);                         
        }, function(msg){
            $("#mensajeSS_Med").html(msg);                
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeSS_Med").html(errorThrown);         
    }, function(){  
        adcoui("#btnBuscarSS_Med", true);
        adcoui("#btnSecuenciarSS_Med", !exito);
        adcoui("#btnVerSecuenciaSS_Med", true);
        $("#txtSuminitroSS_Med").focus();
    });
}

function limpiarDatosSS_Med(){
    $("#txtNombreSS_Med").val('');
    $("#txtDirSS_Med").val('');
    $("#txtCodCatSS_Med").val('');
    $("#txtNumInscripSS_Med").val('');
    reiniciarTablaSS_Med();
    $("#formSS_Med").get(0).reset();
}

function habilitarDatosSS_Med(op){
    adco("#txtRutaLecturaSS_Med", op);
    adco("#txtNumSecuenciaSS_Med", op);
    adco("#txtObvsSS_Med", op);
}

function llenarDatosHeaderSS_Med(dataHeader){
    $("#txtNumInscripSS_Med").val(dataHeader.numInscripcion);
    $("#txtNombreSS_Med").val(dataHeader.nombreCliente);
    $("#txtDirSS_Med").val(dataHeader.direccionPredio);
    $("#txtCodCatSS_Med").val(dataHeader.codCatastral);
}

function obtenerNumCorrRutaSS_Med(numRuta){    
    for(var i in rutasLecturaSS_Med){
        if(rutasLecturaSS_Med[i].id == numRuta ){
            return rutasLecturaSS_Med[i].numCorrRutaLectura;
        }   
    }
    return null;
}
function llenaArregloRutaLecturaSS_Med(listaRutas){
    rutasLecturaSS_Med = [];
    $.each(listaRutas,function(){
        this.numCorrRutaLectura = this.tipo;
        rutasLecturaSS_Med.push(this);
    });
}
 function llenarDatosCuerpoSS_Med(datar,numInscripcion){
    $("#txtSectorComercialSuministroSS_Med").val(datar.sectorComercialSuministro);
    $("#txtSectorComercialDeRutaSS_Med").val(datar.sectorComercialRuta);
    cargaDataAutoComp(datar.listaRutas, "#txtRutaLecturaSS_Med", "#txtDescRutaLecturaSS_Med","#txtNumSecuenciaSS_Med",function(ruta){
        var numCorrRuta= obtenerNumCorrRutaSS_Med($("#txtRutaLecturaSS_Med").val());
        reiniciarTablaSS_Med();
        buscarSecuenciaLecturaSS_Med(numInscripcion, numCorrRuta);
//        if(datar.numRutaLectura == ruta){
//            $("#txtNumSecuenciaSS_Med").val(datar.secuenciaLectura);
//            $("#txtObvsSS_Med").val(datar.observacion);
//        }else{
//            $("#txtSectorComercialDeRutaSS_Med").val("");
//            $("#txtNumSecuenciaSS_Med").val("");
//            $("#txtObvsSS_Med").val("");
//        }        
    }, 1, null, function(){
    });
    if(datar.listaRutas.length==0){
        $(".datosRutaRLectura_cat").attr("disabled", true);
        $("#mensajeSS_Med").html("<span class='lbFracaso'>NO SE ENCONTRARON RUTAS DE LECTURA EN EL SECTOR DEL SUMINISTRO</span>");
        reiniciarTablaSS_Med();
    }else{        
        $(".datosRutaRLectura_cat").attr("disabled", false);
        adcoui("#btnVerSecuenciaSS_Med", true);
        adcoui("#btnSecuenciarSS_Med", true);
    }
    if(datar.numRutaLectura != 0){
        buscarSecuenciaLecturaSS_Med(numInscripcion, datar.numCorrRutaLectura); 
        asignarValorAC( "#txtRutaLecturaSS_Med", "#txtDescRutaLecturaSS_Med", datar.numRutaLectura);
    }
    
//    $("#txtNumCorrRutaLecturaSS_Med").val(datar.numCorrRutaLectura);
//    $("#txtNumSecuenciaSS_Med").val(datar.secuenciaLectura);
//    $("#txtObvsSS_Med").val(datar.observacion);
}
function mensajeInconsistenciaSS_Med(){
    var sectorComercialSuministro = $("#txtSectorComercialSuministroSS_Med").val();
    var sectorComercialRuta = $("#txtSectorComercialDeRutaSS_Med").val();
    if(sectorComercialSuministro !== sectorComercialRuta){
        $("#mensajeSS_Med").html("<span class='lbFracaso'>SECTOR DE RUTA DE LECTURA ES DIFERENTE AL SECTOR DEL SUMINISTRO</span>");
    }
}
function buscarSecuenciaLecturaSS_Med(numInscripcion, idRuta){
    $("#txtNumSecuenciaSS_Med").val('');
    $("#txtObvsSS_Med").val('');
    ajaxGeneral("buscarSecuenciaLectura.htm", {
        numInscripcion:numInscripcion,
        idRuta: idRuta
    }, 
    function(){
        $("#btnBuscarSS_Med").blur();
        $("#mensajeSS_Med").html("<span class='lbinfo2'>BUSCANDO SI SUMINISTRO TIENE SECUENCIA...</span>");  
        $("#btnBuscarSS_Med").button("option","disabled",true);
        $("#btnSecuenciarSS_Med").button("option","disabled",true);        
        $("#txtNumSecuenciaSS_Med").attr('disabled',true);
        $("#txtObvsSS_Med").attr('disabled',true);         
        $("#btnVerSecuenciaSS_Med").button('option','disabled',true);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(msg,dat){                
                var datar=JSON.parse(dat);
                if(datar.tipoRpta == '1'){
                    $("#mensajeSS_Med").html("<span class='lbinfo2'>SUMINISTRO YA HA SIDO SECUENCIADO EN "+datar.descRutaLectura+", PUEDE MODIFICAR</span>");
                    $("#txtSectorComercialDeRutaSS_Med").val(datar.sectorComercialDeRuta);
                    $("#txtNumSecuenciaSS_Med").val(datar.numerosecuencia);
                    $("#txtObvSS_Med").val(datar.observacion);
                    $("#btnSecuenciarSS_Med").button('option','disabled',false);
                    $("#txtNumSecuenciaSS_Med").attr('disabled',false);
                    $("#txtObvsSS_Med").attr('disabled',false);   
                    $("#txtNumSecuenciaSS_Med").focus(); 
                    
                }else{
                    $("#mensajeSS_Med").html("<span class='lbinfo2'>SUMINISTRO NO TIENE SECUENCIA EN "+datar.descRutaLectura+", COMPLETE LOS CAMPOS</span>");
                    $("#txtSectorComercialDeRutaSS_Med").val(datar.sectorComercialDeRuta);
                    $("#btnSecuenciarSS_Med").button('option','disabled',false);
                    $("#txtNumSecuenciaSS_Med").attr('disabled',false);
                    $("#txtObvsSS_Med").attr('disabled',false);    
                    $("#txtNumSecuenciaSS_Med").focus();
                }  
                $("#btnVerSecuenciaSS_Med").button('option','disabled',false);
                mensajeInconsistenciaSS_Med();
            },                    
            function(msg){                
                $("#mensajeSS_Med").html(msg);
            }, function(msg){
                $("#mensajeSS_Med").html(msg);
            });
    }, 
    function(){}, 
        function(){            
            $("#btnBuscarSS_Med").button("option","disabled",false);
            $("#btnBuscarSS_Med").blur();
        }
        );    
}
function buscarSecuenciaSuministroSS_Med(numInscripcion){        
    ajaxGeneral("buscarSuministroSecuenciar.htm", {
        numInscripcion:numInscripcion
    }, 
    function(){
        setMensaje("#mensajeSS_Med","BUSCANDO SUMINISTRO...",1);                 
        adcoui("#btnBuscarSS_Med", false);
        adcoui("#btnSecuenciarSS_Med", false);
        adcoui("#txtRutaLecturaSS_Med", false);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje,dat){                
                var datar=JSON.parse(dat);
                var dataHeader = datar.suministroHeader;
                llenarDatosHeaderSS_Med(dataHeader);
                habilitarDatosSS_Med(true);
                setMensaje("#mensajeSS_Med",mensaje,2);
                llenaArregloRutaLecturaSS_Med(datar.listaRutas);
                llenarDatosCuerpoSS_Med(datar, numInscripcion);
                $("#txtRutaLecturaSS_Med").focus();
            },                    
            function(msg){
                $("#mensajeSS_Med").html(msg);
            }, function(msg){
                $("#mensajeSS_Med").html(msg);
            });
    }, 
    function(a,b,erroThrow){
        setMensaje("#mensajeSS_Med",erroThrow,0);
    }, 
    function(){                        
        adcoui("#btnBuscarSS_Med", true);            
    });    
}

function reiniciarTablaSS_Med(){
    $(tablaSS_Med).clearGridData();
    $(tablaSS_Med).trigger('reloadGrid'); 
    $(tablaSS_Med).setCaption("SECUENCIAS DE RUTA LECTURA N&deg: ");
}
function actualizarListaRutasLecturaSS_Med(idProvincia, idDistrito, idSectorComercial){
    ajaxGeneral("obtenerRutasLecturaTO.htm", {
        idProvincia:idProvincia, 
        idDistrito:idDistrito, 
        idSectorComercial:idSectorComercial
    }, 
    function(){
        estilosInicioBusquedaAC("#txtRutaLecturaSS_Med", "#txtDescRutaLecturaSS_Med");
    }, 
    function(datare){
        var datarjson = JSON.parse(datare);
        llenaArregloRutaLecturaSS_Med(datarjson);
        cargaDataAutoComp(datarjson, 
            "#txtRutaLecturaSS_Med", "#txtDescRutaLecturaSS_Med","#txtNumSecuenciaSS_Med",
            function(id, data){
                reiniciarTablaSS_Med();            
            }, 1, null, function(){
                actualizarListaRutasLecturaSS_Med(idProvincia, idDistrito, idSectorComercial);
            });
        estilosFinBusquedaAC("#txtRutaLecturaSS_Med", "#txtDescRutaLecturaSS_Med");        
        if(datare!='[]'){            
        }else{            
            $("#txtDescRutaLecturaSS_Med").addClass("lbFracaso");
            $("#txtDescRutaLecturaSS_Med").val(".:.ERROR.:.");
        }
    }, 
    function(){}, 
    function(){            
            $("#txtRutaLecturaSS_Med").focus();
    });
 
}