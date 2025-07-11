function inicia_cmed_historicoMedidorCliente(){   
    $("#buscarHM").button();
    estilizaBoton("#buscarHM", BTN.BUSCAR);
    saltoSiguiente("#txtNroInsBuscarHM", "#buscarHM","num");
    buscaEscogeSuministro({
        input:'#txtNroInsBuscarHM',
        btn:'#buscarHM'
    });
    $("#buscarHM").click(function(){
        isNotVacio($("#txtNroInsBuscarHM").val())?funcion_ajax_carga_Historio_Medidor($("#txtNroInsBuscarHM").val()):$("#txtNroInsBuscarHM").focus();
    });
    if($("#autobuscarHMC_Cmed").val()!=''){
        $("#txtNroInsBuscarHM").val($("#autobuscarHMC_Cmed").val());
        funcion_ajax_carga_Historio_Medidor($("#autobuscarHMC_Cmed").val());
    }
    //<security:authorize access="hasRole('PERFIL_CM_REGHISCLIMED')">
    $("#btn_NuevoHM").button();
    estilizaBoton("#btn_NuevoHM", BTN.NUEVO);
    $("#btn_NuevoHM").button("option","disabled",true);
//</security:authorize>
}
function cargarTablaHistoricoHMC_Cmed(data){
    jQuery("#listadotHM").jqGrid({
        data: data,
        datatype: "local",
        height: 'auto',
        rowNum: 10,
        rowList: [10,20,30],
        colNames:['N\u00B0','Medidor','Tipo Mov.','Fecha Inst','Motivo','Lct.Ini.','Ret Def','Rta Lct','Usuario','Fch. Proceso'],
        colModel:[
        {
            name:'numDetalle',
            index:'numDetalle',
            align:'center',
            sorttype:"int",
            width:50
        },
        {
            name:'idMedidor', 
            index:'idMedidor',
            width:90, 
            align:'center'
        },
        {
            name:'idTipoMovT',
            index:'idTipoMovT',
            width:90, 
            align:'center'
        },
        {
            name:'fechaInstalacion',
            index:'fechaInstalacion',
            align:'center', 
            width:80
        },
        {
            name:'idMotivoT',
            index:'idMotivoT', 
            width:80, 
            align:'center'
        },
        {
            name:'lecturaInicial', 
            index:'lecturaInicial', 
            width:50,
            align:'center'
        },
        {
            name:'flagDefinitivo',
            index:'flagDefinitivo', 
            width:50, 
            align:'center'
        },
        {
            name:'rutaLectura', 
            index:'rutaLectura',
            width:45,
            align:'center'
        } ,
{
            name:'usuario', 
            index:'usuario', 
            width:110, 
            align:'center'
        },
        {
            name:'fechaProceso', 
            index:'fechaProceso',
            width:80, 
            align:'center'
        }
        ],
        pager: "#listadoHMList",
        viewrecords: true,
        groupingView : {
            groupField : ['numDetalle']
        },
        caption: ""
    });
    $.addBtnImprimir("#listadotHM");
    
}
function cargaAdminHistMedidor(nro_det,idMedi,nro_inscr){
    cargaDinamicoComercial($('#idFlujoHMC_Cmed').val(), "adminHistMedidores", "#div_AdminHistMed", {
        id:idMedi,
        numInscri:nro_inscr,
        numDetalle:nro_det,
        nombreHC:$("#txtNombreHM").val(),
        direccionHC:$("#txtDirHM").val(),
        miTarea:"U"
    });
}
function funcion_ajax_carga_Historio_Medidor(numInscripcion){
    
    var exito = false;
    if(numInscripcion.length>=1){
        $("#listadoHistoricoHM").html("<table id='listadotHM'></table><div id='listadoHMList'></div>");             
        ajaxGeneral('CargaHistMed.htm', {
            txtNroInsHM:$.trim(numInscripcion)
        },
        function (){                   
            bloqueaContenedor($("#div_AdminHistMed"));
            setMensaje("#mensajesHM","BUSCANDO...",1);                        
            $("#numDetalleHMC_Cmed").val("");
            $("#idTipoMovTHMC_Cmed").val("");
            $("#txtNroInsHM").val("");
            $("#idMedidorHMC_Cmed").val("");
            $("#buscarHM").button("option","disabled",true);
            $("#btn_NuevoHM").button("option","disabled",true);
        },
        function(datare){
            ejecutarSuccessDefault(datare,
                function (mensaje, datare){
                    var da= JSON.parse(datare);
                    var datar = da.data;
                    var habilitar_nuevo=eval(da.habilitar_nuevo);
                    
                    exito = true;
                    $("#mensajesHM").html(mensaje);
                    $("#txtNroInsHM").val(numInscripcion);
                    $("#txtNombreHM").val(datar.nombre);
                    $("#txtCodCatHM").val(datar.codCatastral);
                    $("#txtDirHM").val(datar.direccion);
                    var datat=datar.listaHistorico;
                    var tam=datat.length;
                    var sumiHabilitado = datar.sumiActivo;
                    if( tam > 0){
                        $("#numDetalleHMC_Cmed").val(datat[tam - 1].numDetalle);
                        $("#idTipoMovTHMC_Cmed").val(datat[tam - 1].idTipoMovT);
                        $("#idMedidorHMC_Cmed").val(datat[tam - 1].idMedidor);
                    }
                    for(var i in datat){
                        datat[i].numDetalle="<input type='button' class='btnTr' onclick='cargaAdminHistMedidor(this.value,\u0022"+datat[i].idMedidor+"\u0022,\u0022"+$("#txtNroInsHM").val()+"\u0022)'  value='"+datat[i].numDetalle+"'  />";                         
                        if(datat[i].flagDefinitivo==true) {
                            datat[i].flagDefinitivo="<input type='checkbox' checked='checked' onClick='this.checked= !this.checked'>";            
                        }
                        else{
                            datat[i].flagDefinitivo="<input type='checkbox' onClick='this.checked= !this.checked'>";
                        }
                    }
                    cargarTablaHistoricoHMC_Cmed(datat);
                    //<security:authorize access="hasRole('PERFIL_CM_REGHISCLIMED')">
                    if(habilitar_nuevo){
                        $("#btn_NuevoHM").button("option","disabled",false);
                    }else{
                        $("#mensajesHM").html("<span class='lbFracaso'>"+da.msg2+"</span>");
                    }
                //</security:authorize>
                },
                function (mensaje){
                    $("#mensajesHM").html(mensaje);
                    $("#txtNombreHM").val("");
                    $("#txtCodCatHM").val("");
                    $("#txtDirHM").val("");
                    $("#listadoHistorico").html("");
                },
                function (mensaje){
                    $("#mensajesHM").html(mensaje);
                    $("#txtNombreHM").val("");
                    $("#txtCodCatHM").val("");
                    $("#txtDirHM").val("");
                    $("#listadoHistorico").html("");
                });
        },function (){
            desbloqueaContenedor($("#div_AdminHistMed"));
        },
        function (){
            desbloqueaContenedor($("#div_AdminHistMed"));
            $("#buscarHM").button("option","disabled",false);
            if(exito===true){
                $("#buscarHM").blur();
            }else{
                $("#txtNroInsBuscarHM").focus();
            }
        },true
        );
    }
}
//  <security:authorize access="hasRole('PERFIL_CM_REGHISCLIMED')">
function cargaAdminNuevoHistMedidor(){
    if($.trim($("#numDetalleHMC_Cmed").val()) != "")  //numDet
    {
        if($.trim($("#idTipoMovTHMC_Cmed").val())!= "" && $.trim($("#idTipoMovTHMC_Cmed").val()) ==  "RETIRO DEFINITIVO") { //flag
            cargaDinamicoComercial($('#idFlujoHMC_Cmed').val(), "adminHistMedidores", "#div_AdminHistMed",{
                numInscri:$("#txtNroInsHM").val(),
                numDetalle:"null",
                nombreHC:$("#txtNombreHM").val(),
                direccionHC:$("#txtDirHM").val(),
                miTarea:"N",
                ultimoTipoMov: $.trim($("#idTipoMovTHMC_Cmed").val())
            });
        }
        else {
            cargaDinamicoComercial($('#idFlujoHMC_Cmed').val(), "adminHistMedidores", "#div_AdminHistMed",{
                id:$("#idMedidorHMC_Cmed").val(),
                numInscri:$("#txtNroInsHM").val(),
                numDetalle:"null",
                nombreHC:$("#txtNombreHM").val(),
                direccionHC:$("#txtDirHM").val(),
                miTarea:"N",
                ultimoTipoMov: $.trim($("#idTipoMovTHMC_Cmed").val())
            });
        }
    }
    else{
        cargaDinamicoComercial($('#idFlujoHMC_Cmed').val(), "adminHistMedidores", "#div_AdminHistMed",{
            numInscri:$("#txtNroInsHM").val(),
            numDetalle:"null",
            nombreHC:$("#txtNombreHM").val(),
            direccionHC:$("#txtDirHM").val(),
            miTarea:"N"
        });
    }
}
// </security:authorize>