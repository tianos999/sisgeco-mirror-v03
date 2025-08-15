var listaBuscaFechas=[{
    "id":"1",
    "descripcion":"DE INSTALACION Y/O RETIRO"
},{
    "id":"2",
    "descripcion":"DE PROCESO"
}] ;
var encontroBusquedaMCS_CMED = false;
function inicia_cmed_medidorClienteSici(listaProvincias,usuarioProvincia,usuarioDistrito, fecha){
    $("#btnGenerarMCS_CMED").button();
    $("#btnMostrarMCS_CMED").button();
    adcoui("#btnGenerarMCS_CMED", false);
    estilizaBoton("#btnGenerarMCS_CMED", BTN.GENERAR);
    estilizaBoton("#btnMostrarMCS_CMED",BTN.BUSCAR);

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txtIdProvinciaMCS_CMED",
        descCompProvincia : "#txtDescProvinciaMCS_CMED",
        idCompDistrito : "#txtIdDistritoMCS_CMED",
        descCompDistrito : "#txtDescDistritoMCS_CMED",            
        idCompSiguiente : "#txtIdFechaMCS_CMED"
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    
    $("#btnGenerarMCS_CMED").click(function(){
        $("#dialog-ConfirmaGenerarArchivoMCS_Cmed").dialog("open");
    });
    
    $("#btnMostrarMCS_CMED").click(function(){
        cargarHistoricoMCS_CMED();
    });
    
    saltoSiguiente("#fechaInicioMCS_CMED", "#fechaFinMCS_CMED");
    saltoSiguiente("#fechaFinMCS_CMED", "#btnMostrarMCS_CMED");    
    
    cargaDataAutoComp(listaBuscaFechas,"#txtIdFechaMCS_CMED","#txtDescFechaMCS_CMED","#fechaInicioMCS_CMED"); 
   
    registrarFechasDependientes("fechaInicioMCS_CMED", "fechaFinMCS_CMED",null, function(selectedDate, input){
        if(input.id == "fechaInicioMCS_CMED"){
            var depart = $.datepicker.parseDate('dd/mm/yy', selectedDate);
            depart.setDate(depart.getDate() + parseInt('35'));
            $("#fechaFinMCS_CMED").datepicker( "option", "maxDate",depart );
        }
    }, fecha, true);
   
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarArchivoMCS_Cmed", null, 
        function(){
            obtenerTxtHMCS_CMED();
            $("#dialog-ConfirmaGenerarArchivoMCS_Cmed").dialog("close");
        },null,"\u00BF DESEA GENERAR ARCHIVO DE HIST&Oacute;RICO DE MEDIDORES ?");
    
}
function cargarHistoricoMCS_CMED(){
    $("#mensajeMCS_CMED").text("");
    if(encontroBusquedaMCS_CMED===true){
        $("#divParametrosMCS_CMED").find(":input").attr("disabled", false);
        $("#divParametrosMCS_CMED").find(":input").val("");
        encontroBusquedaMCS_CMED= false;
        $("#listadoHistoricoMCS_CMED").html("");
        $("#txtIdProvinciaMCS_CMED").focus();
        $("#btnMostrarMCS_CMED").button({
            label:" BUSCAR "
        });     
        return;
    }    
    var comDireccion = [
    {
        id:"#txtIdProvinciaMCS_CMED", 
        descripcion:"PROVINCIA"
    },{
        id:"#txtIdDistritoMCS_CMED", 
        descripcion:"DISTRITO"
    },{
        id:"#txtIdFechaMCS_CMED", 
        descripcion:"BUSQUEDA_POR_FECHA"
    },
    {
        id:"#fechaInicioMCS_CMED", 
        descripcion:"FECHA_INICIO"
    },
    {
        id:"#fechaFinMCS_CMED", 
        descripcion:"FECHA_FIN"
    }  
    ];
    var mensaje = evaluarCamposVacios(comDireccion);
    if($.trim(mensaje).length!=0){
        $("#mensajeMCS_CMED").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        $("#txtIdProvinciaMCS_CMED").focus();
        return;
    }
    
    $("#mensajeMCS_CMED").html("<span class='lbinfo2'>BUCANDO...</span>");   
    $("#listadoHistoricoMCS_CMED").html("<table id='listMCS_CMED'></table><div id='plistMCS_CMED'></div>");
    var dataPost = {
        provincia:$("#txtIdProvinciaMCS_CMED").val(),
        distrito:$("#txtIdDistritoMCS_CMED").val(),
        buscarpor:$("#txtIdFechaMCS_CMED").val(),
        fec_ini:$("#fechaInicioMCS_CMED").val(),
        fec_fin:$("#fechaFinMCS_CMED").val()
    }    
    ajaxGeneral("CargaHistMedSici.htm",dataPost, function(){
        setMensaje("#mensajeMCS_CMED", "OBTENIENDO HIST&Oacute;RICO INFORMACI&Oacute;N... ", 1);  
        adcoui("#btnMostrarMCS_CMED", false);
        adcoui("#btnGenerarMCS_CMED", false); 
    },function(data){
        try{
            ejecutarSuccessDefault(data, function(mensaje,datare){           
                encontroBusquedaMCS_CMED= true;
                var datar = JSON.parse(datare);                
                crearTablaMCS_CMED(datar);    
                setMensaje("#mensajeMCS_CMED", mensaje, 0);                   
                $("#divParametrosMCS_CMED").find(":input").attr("disabled",true);                
                $("#btnMostrarMCS_CMED").button({
                    label:" NUEVO "
                }); 
            }
            , function(mensaje){
                setMensaje("#mensajeMCS_CMED", mensaje, 0);
            }, function(mensaje){
                setMensaje("#mensajeMCS_CMED", mensaje, 0);
            });
        }                        
        catch(e){}
    }, function(a,b,errorThrow){
        setMensaje("#mensajeMCS_CMED", errorThrow, 0);
    }, function(){
        desbloqueaContenedor($("#div_HistMedMCS_CMED"));        
        adcoui("#btnMostrarMCS_CMED", true);   
        if(encontroBusquedaMCS_CMED === true ){
            adcoui("#btnGenerarMCS_CMED", true);
            $("#btnGenerarMCS_CMED").focus();
        }else{
            $("#txtIdProvinciaMCS_CMED").focus();            
        }
    });    
}

function crearTablaMCS_CMED(datar){
    jQuery("#listMCS_CMED").jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        rowNum: 10,
        rowList: [10,20,30],
        colNames:['Provincia','Distrito','N\u00B0 Inscripcion','Medidor','Fec. Instalaci\u00F3n','Lectura','Tipo Movi.','Fec. Proceso'],
        colModel:[
        {
            name:'region',
            index:'region',
            align:'center',
            sorttype:"int",
            width:50
        },
        {
            name:'zona',
            index:'zona', 
            width:50,
            align:'center'
        },
        {
            name:'numInscrip',
            index:'numInscrip',
            width:110,
            align:'center'
        },
        {
            name:'medidor',
            index:'medidor',
            align:'center',
            width:120
        },
        {
            name:'fechaInstalacion', 
            index:'fechaInstalacion',
            width:120,
            align:'center'
        },
        {
            name:'lectura',
            index:'lectura', 
            width:60, 
            align:'center'
        } ,
{
            name:'tipoMov', 
            index:'tipoMov',
            width:70, 
            align:'center'
        },
        {
            name:'fechaProceso', 
            index:'fechaProceso', 
            width:150, 
            align:'center'
        }
        ],
        pager: "#plistMCS_CMED",
        viewrecords: true,
        sortname: 'region',
        groupingView : {
            groupField : ['region']
        },
        caption: ""
    });  
     $.addBtnImprimir("#listMCS_CMED");
}
function obtenerTxtHMCS_CMED(){
    if(encontroBusquedaMCS_CMED){
        var form="prov="+$("#txtIdProvinciaMCS_CMED").val()+"&dist="+$("#txtIdDistritoMCS_CMED").val()+"&idFecha="+$("#txtIdFechaMCS_CMED").val()+"&finicio="+$("#fechaInicioMCS_CMED").val()+"&ffin="+$("#fechaFinMCS_CMED").val()
        $.downloadTxt('GenerarArchivoTxt.htm','filename=reporte&format=pdf&'+form,"btnGenerarMCS_CMED","mensajeMCS_CMED");
        $("#btnGenerarMCS_CMED").button("option", "disabled", true);
    }
}


jQuery.downloadTxt = function(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida) {
    url = "seguridadComercial/" + url;
    crearDescargaTxt(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError, tipoSalida);
    
};

function crearDescargaTxt(url, data, botonReporte, labelMensaje, textoMensajeEspera, textoMensajeExito, textoMensajeError) {
    
    downloadReporteArchivo(url,data,botonReporte,labelMensaje,textoMensajeEspera,textoMensajeExito,textoMensajeError);
}
