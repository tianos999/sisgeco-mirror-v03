function inicializar_cat_adminServSuministro(){
    $("#btnBuscarASS_Cat").button();
    $("#chkIndependizacionDASS_Cat").hide();
    estilizaBoton("#btnBuscarASS_Cat", BTN.BUSCAR);
    
    saltoSiguiente("#txtNumFactASS_Cat", "#btnBuscarASS_Cat", 'num');
    
    $("#btnBuscarASS_Cat").click(function(){  
        var numFactibilidad = $("#txtNumFactASS_Cat").val();
        var exito = false;
        if(!isNumeric(numFactibilidad)){
            setMensaje("#mensajeASS_Cat","COMPLETE EL CAMPO N&Uacute;MERO DE FACTIBILIDAD",3);
            $("#txtNumFactASS_Cat").focus();
            return;
        }
        ajaxGeneral("obtenerInfoDocumentosInvolucradosFactibilidad.htm", {numFactibilidad:numFactibilidad}, 
            function(){
                $(".rstAdminASS_Cat").each(function(){$(this).val("");});
                $("#btnBuscarASS_Cat").button("option","disabled",true);                
                $("#divServSolASS_Cat").html(ajaxloading);
                mdch("#chkIndependizacionDASS_Cat",false);
                setMensaje("#mensajeASS_Cat", "OBTENER INFORMACI&Oacute;N DE FACTIBILIDAD...", 1);
            }, function(datar){
                ejecutarSuccessDefault(datar, 
                function(mensaje, data){                
                    var datar = JSON.parse(data);              
                    var header = datar.SuministroHeader; 
                    var factibilidad=JSON.stringify(datar.Factibilidad);
                    var faltante = header.servicioFaltante.toLowerCase();                    
                    cargaDinamicoComercial($("#txtHFlujoASS_Cat").val(),faltante, "#divServSolASS_Cat", 
                        {idProvincia:header.provincia,idDistrito:header.distrito,factibilidad:factibilidad});
                    $("#txtNumInscripcionASS_Cat").val(header.numInscripcion);
                    $("#txtNombreASS_Cat").val(header.nombreCliente);
                    $("#txtDirASS_Cat").val(header.direccionPredio);
                    $("#txtCodCatASS_Cat").val(header.codCatastral); 
                    $("#txtIdProvASS_Cat").val(header.provincia);
                    $("#txtIdDistASS_Cat").val(header.distrito);                    
                    $("#txtServSolASS_Cat").val(header.servicioFaltante);    
                    mdch("#chkIndependizacionDASS_Cat",header.independizacion);
                    setMensaje("#mensajeASS_Cat", mensaje, 0);
                    $("#divServSolASS_Cat").hide();
                    $("#divServSolASS_Cat").css("height", "500px");
                    $("#divServSolASS_Cat").show(300); var exito = true;
                }, 
                function(mensaje){
                    setMensaje("#mensajeASS_Cat", mensaje, 0);$("#divServSolASS_Cat").html("");                    
                },
                function(mensaje){
                    setMensaje("#mensajeASS_Cat", mensaje, 0);$("#divServSolASS_Cat").html("");
                });                
            }, function(a,b,errorThrow){
                setMensaje("#mensajeASS_Cat", errorThrow,0);$("#divServSolASS_Cat").html("");
            }, function(){  
                $("#btnBuscarASS_Cat").button("option","disabled",false); if(!exito){$("#txtNumFactASS_Cat").focus();}
            });
    });
}
function after_ready_cat_adminServSuministro(){
    $("#txtNumFactASS_Cat").focus();
}
