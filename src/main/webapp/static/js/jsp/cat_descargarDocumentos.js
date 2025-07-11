function inicializar_cat_descargarDocumentos(){
    $("#btnGetDocDownDoc_Cat").button();
    estilizaBoton("#btnGetDocDownDoc_Cat", BTN.DESCARGAR_ARCHIVO);
    $("#btnGoToAdjDocDownDoc_Cat").button();
    estilizaBoton("#btnGoToAdjDocDownDoc_Cat", BTN.SUBIR_ARCHIVO);
    $("#btnGoToAdjDocDownDoc_Cat").click(function(){
        crearTabNuevo('accionDocAdjuntos','ADJUNTAR DOCUMENTOS');
        return false;
    });
    
    buscaEscogeSuministro({
        input:'#txtNumInscripcionDownDoc_Cat',
        btn:'#btnGetDocDownDoc_Cat'
    });
    
    buscaEscogeDocumento({
        input:"#txtNumSolicitudDownDoc_Cat",
        btn:"#btnGetDocDownDoc_Cat",
        tipo:TIPO_DOC_BED.SOLICITUD
    }); 
    
    saltoSiguiente("#txtNumInscripcionDownDoc_Cat", "#btnGetDocDownDoc_Cat", 'num');
    saltoSiguiente("#txtNumSolicitudDownDoc_Cat", "#btnGetDocDownDoc_Cat", 'num');
    
    $("#opt1DownDoc_Cat").click(function(){
        $("#txtNumInscripcionDownDoc_Cat").attr("disabled",false);
        $("#txtNumSolicitudDownDoc_Cat").attr("disabled",true);
        $("#txtNumInscripcionDownDoc_Cat").focus();
        $("#txtNumInscripcionDownDoc_Cat").val("");
        $("#txtNumSolicitudDownDoc_Cat").val("");
    });
    $("#opt2DownDoc_Cat").click(function(){
        $("#txtNumInscripcionDownDoc_Cat").attr("disabled",true);
        $("#txtNumSolicitudDownDoc_Cat").attr("disabled",false);
        $("#txtNumSolicitudDownDoc_Cat").focus();
        $("#txtNumInscripcionDownDoc_Cat").val("");
        $("#txtNumSolicitudDownDoc_Cat").val("");
    });
    
    $("#btnGetDocDownDoc_Cat").click(function(){
        var num_inscripcion  = $("#opt1DownDoc_Cat").is(':checked')? $.trim($("#txtNumInscripcionDownDoc_Cat").val()):"";
        var num_solicitud = $("#opt2DownDoc_Cat").is(':checked')? $.trim($("#txtNumSolicitudDownDoc_Cat").val()):"";
        var evaluar = "";
        if($("#opt1DownDoc_Cat").is(':checked')){
            evaluar = evaluarCamposVacios([{
                id:"#txtNumInscripcionDownDoc_Cat",
                descripcion:"N\xB0_INSCRIPCI\xD3N"
            }]);
        }else{
            evaluar = evaluarCamposVacios([{
                id:"#txtNumSolicitudDownDoc_Cat",
                descripcion:"N\xB0_SOLICITUD"
            }]);
        }
        if(evaluar.length!==0){
            setMensaje("#mensaje_DownDoc_Cat", "CAMPO FALTANTE: "+evaluar, 3);
            return;
        }
        ajaxGeneral("obtenerDocumentosEscaneados.htm", {
            num_inscripcion:num_inscripcion,
            num_solicitud:num_solicitud
        },
        function(){
            setMensaje("#mensaje_Tabla_DownDoc_Cat", "OBTENIENDO DOCUMENTOS...", 1);
            $("#tabla_DocumentoDownDoc_Cat").html(ajaxloadingTabla);
            $("#btnGetDocDownDoc_Cat").button("option","disabled",true);
            adcoui("#btnGoToAdjDocDownDoc_Cat",false);
        }, function(datare){
            ejecutarSuccessDefault(datare,
                function(mensaje,dat){
                    var datar = JSON.parse(dat);
                    var num_solins  = $("#opt1DownDoc_Cat").is(':checked')? num_inscripcion:num_solicitud;
                    for(var i in datar){
                        datar[i].descarga="<input type='button' class='btnTr' onclick='descargarArchivo_Doc_Cat(\u0022"+datar[i].direccion+"\u0022,\u0022"+datar[i].idTipoDocumento+"\u0022,\u0022"+num_solins+"\u0022,\u0022btn_"+datar[i].numDocumento+"\u0022)'  id='btn_"+datar[i].numDocumento+"' value='Descargar' />";
                        //datar[i].descarga="<a href='seguridadComercial/downloadDocumentoEsc.htm?id="+datar[i].direccion+"&tipo="+datar[i].idTipoDocumento+"&numero="+num_solins+"' class='btnTr'>Descargar</a>";                        
                    }
                    llenaTablaDocumentosDownDoc_Cat(datar);
                    $("#mensaje_Tabla_DownDoc_Cat").html(mensaje);
                }, function (mensaje){
                    $("#mensaje_Tabla_DownDoc_Cat").html(mensaje);
                    $("#tabla_DocumentoDownDoc_Cat").html("<p align='center'></p>");
                    llenaTablaDocumentosDownDoc_Cat("");
                }, function (mensaje){
                    $("#mensaje_Tabla_DownDoc_Cat").html(mensaje);
                    $("#tabla_DocumentoDownDoc_Cat").html("<p align='center'></p>");
                    llenaTablaDocumentosDownDoc_Cat("");
                });
        },
        function(a,b,errorThrow){
            setMensaje("#mensaje_DownDoc_Cat", errorThrow, 0);
        }, function(){
            $("#btnGetDocDownDoc_Cat").button("option","disabled",false);
            adcoui("#btnGoToAdjDocDownDoc_Cat",true);
        }
        );
    });
}
function descargarArchivo_Doc_Cat(direccion,idTipoDocumento,num_solins,nomBoton){
    $.download('downloadDocumentoEsc.htm','id='+direccion+'&tipo='+idTipoDocumento+'&numero='+num_solins,nomBoton,"mensaje_DownDoc_Cat","DESCARGANDO ARCHIVO...(ESPERE POR FAVOR)","ARCHIVO DESCARGADO SATISFACTORIAMENTE","ERROR AL DESCARGAR ARCHIVO");
}
function after_ready_cat_descargarDocumentos(){
    llenaTablaDocumentosDownDoc_Cat("");
    $("#opt1DownDoc_Cat").click();
}