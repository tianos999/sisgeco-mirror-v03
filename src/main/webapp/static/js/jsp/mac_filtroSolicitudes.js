function inicializar_mac_filtroSolicitudes(listaTipoDocSolicitante){
    $("#btnBuscarFS_Mac").button();
    estilizaBoton("#btnBuscarFS_Mac", BTN.BUSCAR);
    $("#btnRefrescarFS_Mac").button();
    estilizaBoton("#btnRefrescarFS_Mac", BTN.ACTUALIZAR_RECARGAR);
    
    saltoSiguiente("#txtDocFS_Mac", "#btnBuscarFS_Mac"); 
    saltoSiguiente("#txtSolicitanteFS_Mac", "#btnBuscarFS_Mac", 'car');    
    saltoSiguiente("#txtFechaInicioFS_Mac", "#txtFechaFinFS_Mac");
    saltoSiguiente("#txtFechaFinFS_Mac", "#btnBuscarFS_Mac");
    saltoSiguiente("#chkFechasSF_Mac", "#txtFechaInicioFS_Mac");
    cargaDataAutoComp(listaTipoDocSolicitante, "#txtIdTipoDocFS_Mac", "#txtDescTipoDocFS_Mac", "#txtDocFS_Mac", 
        function(id){
            setMaxLengthToTextNumDoc("#txtIdTipoDocFS_Mac", "#txtDocFS_Mac");
            var longitud = $("#txtDocFS_Mac").attr("maxlength");
            if($("#txtDocFS_Mac").val().length >longitud){
                $("#txtDocFS_Mac").val("");
            }
        },1, '3007');
        
    $("#btnBuscarFS_Mac").click(function(){
        obtenerSolicitudesSF_Mac();
    });

    $("#chkFechasSF_Mac").click(function(){
        deshabilitaComponentesSF_Mac();
        $("#txtFechaInicioFS_Mac").focus();
    });
    
    $("#chkSolSF_Mac").click(function(){
        deshabilitaComponentesSF_Mac();
        $("#txtSolicitanteFS_Mac").attr("disabled", false);
        $("#txtSolicitanteFS_Mac").focus();
    });

    $("#chkDocSF_Mac").click(function(){
        deshabilitaComponentesSF_Mac();
        $("#txtIdTipoDocFS_Mac").attr("disabled", false);
        $("#txtDocFS_Mac").attr("disabled", false);
        $("#txtIdTipoDocFS_Mac").focus();
    });

    
    $("#btnRefrescarFS_Mac").click(function(){
        $("#divInputsFS_Mac").find(":input").val("");
        setMensaje("#mensajeFS_Mac", "COMPLETE TODOS LOS CAMPOS O BUSQUE POR FECHAS O NUMEROS", 1);
        $("#listFS_Mac").clearGridData();
    });
}
function after_ready_mac_filtroSolicitudes(fechaActual){
    registrarFechasDependientes("txtFechaInicioFS_Mac","txtFechaFinFS_Mac", null,null, fechaActual, true);  
    crearTablaFS_Mac();
    $("#chkDocSF_Mac").click();  
}

function crearTablaFS_Mac(){
    $("#tablaFS_Mac").html("<table id='listFS_Mac' class='w100'></table><div id='plistFS_Mac' class='w100'></div>");    
    $("#listFS_Mac").jqGrid({
        data:'',
        datatype: "local",
        caption:'Solicitudes Encontradas',
        height: 'auto',
        width:700,
        rowNum: 15,
        rowList: [5,10,15,20],
        viewrecords: true,
        view:true,
        colNames:['Solicitud','Estado','Nombres','documento','fecha'],
        colModel:[                            
        {
            name:'numSolicitud',
            index:'numSolicitud',
            sorttype:"int",
            width:2,
            align:'center'
        },{
            name:'estado',
            index:'estado',
            sorttype:"int",
            width:2,
            align:'center'
        },
        {
            name:'nombreCompleto',
            index:'nombreCompleto',
            width:10,
            align:'center'
        },

        {
            name:'codigoCliente',
            index:'codigoCliente',
            width:2,
            align:'center'
        },

        {
            name:'fecha',
            index:'fecha',
            width:2,
            align:'center'
        }
        ],
        sortname:'numSolicitud',
        sortorder:'asc',
        hidegrid: false,
        pager: "#plistFS_Mac"
    }).navGrid("#plistFS_Mac",{
        view:true,
        edit:false,
        add:false,
        search:false,
        del:false,
        refresh:false
    },{},{},{},{},{
        jqModal:false,
        width:600,
        overlay:false
    });  
    $.addBtnImprimir("#listFS_Mac");
    $.addFuncBuscar("#listFS_Mac");   
}

function verificarDocSF_Mac(){
    var longitud = $("#txtDocFS_Mac").attr("maxlength");
    if($("#txtDocFS_Mac").val().length !=longitud){
        $("#mensajeFS_Mac").html("<span class='lbFracaso'>DOCUMENTO INVALIDO, DEBE TENER "+longitud+" NUMEROS</span>");
        $("#txtDocFS_Mac").focus();
        return false;
    }
    return true;   
}

function obtenerSolicitudesSF_Mac(){    
    $("#listFS_Mac").clearGridData();
    var tdoc = $.trim($("#txtIdTipoDocFS_Mac").val());
    var doc = $.trim($("#txtDocFS_Mac").val());
    var fi = $.trim($("#txtFechaInicioFS_Mac").val());
    var ff = $.trim($("#txtFechaFinFS_Mac").val()); 
    var nombreSolicitante = $.trim($("#txtSolicitanteFS_Mac").val());
    var url="";

    var porDocumento = $("#chkDocSF_Mac").is(":checked");
    var porFecha = $("#chkFechasSF_Mac").is(":checked");
    var porSolicitantes = $("#chkSolSF_Mac").is(":checked");
    
    if(porDocumento===true){
        if(tdoc.length==0  || doc.length==0){
            setMensaje("#mensajeFS_Mac", "SE DEBEN COMPLETAR LOS DATOS DE BUSQUEDA: TIPO DE DOCUMENTO Y N&Uacute;MERO", 3);
            $("#chkDocSF_Mac").click();
            return;
        }
        if(verificarDocSF_Mac()==false){
            return;
        }
        url = "buscarSolicitudesPorDocumento.htm";
    }
    
    if(porFecha===true){
        if(fi.length==0 || ff.length==0){
            setMensaje("#mensajeFS_Mac", "SE DEBEN COMPLETAR LOS DATOS DE BUSQUEDA: FECHA INICIO Y FECHA FIN", 3);
            $("#chkFechasSF_Mac").click();
            return;
        }  
        if(porDocumento===true){
            url = "6";
        }else{
            url = "buscarSolicitudesPorFecha.htm";
        }
    }
    
    if(porSolicitantes===true){
        if(nombreSolicitante.length==0){
            setMensaje("#mensajeFS_Mac", "SE DEBEN COMPLETAR APELLIDOS - NOMBRE DEL SOLICITANTE", 3);
            $("#chkSolSF_Mac").click();
            return;
        }  
        url = "buscarSolicitudesPorNombreSolicitante.htm";
      
    }
    
    var dataToSend = {
        fechaInicio:$("#txtFechaInicioFS_Mac").val(),
        fechaFin:$("#txtFechaFinFS_Mac").val(),
        tipoDoc:$("#txtIdTipoDocFS_Mac").val(),
        doc:$("#txtDocFS_Mac").val(),
        nombreSolicitante : $.trim($("#txtSolicitanteFS_Mac").val())
    };
    ajaxGeneral(url, dataToSend, function(){
        setMensaje("#mensajeFS_Mac", "OBTENIENDO SOLICITUDES...", 1);
        $("#listFS_Mac").clearGridData();
        $("#btnBuscarFS_Mac").button("disabled","option", true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            setMensaje("#mensajeFS_Mac", mensaje, 0);
            var datax = JSON.parse(datare);
            for(var i in datax){
                var n = datax[i].numSolicitud;
                var id = "000000000000"+n;                    
                id= id.substr(id.length-12, 12);
                datax[i].id=datax[i].numSolicitud;
                datax[i].estado = datax[i].estadoAtencion.descripcion;
                //El boton numSolicitud se cambió de ir a duplicados a imprimir directamente el duplicado de la solicitud
                datax[i].numSolicitud="<input type='button' class=btnTr name='btn"+id+"SF_Mac' id='btn"+id+"SF_Mac' value='"+n+"' title='IMPRIMIR DUPLICADO DE SOLICITUD "+n+"' onclick='imprimirDuplicadoSolicitudSF_Mac("+n+","+i+");'/>";                
                if(porDocumento===true)$("#txtDocFS_Mac").focus();  
                if(porSolicitantes===true)$("#txtSolicitanteFS_Mac").focus();         
                if(porFecha===true)$("#chkFechasSF_Mac").focus();
            }                
            $("#listFS_Mac").jqGrid('setGridParam',{
                data: datax
            });
            $("#listFS_Mac").trigger('reloadGrid');                
        }, function(mensaje){
            setMensaje("#mensajeFS_Mac", mensaje, 0);
            if(porDocumento===true)$("#txtDocFS_Mac").focus();  
            if(porSolicitantes===true)$("#txtSolicitanteFS_Mac").focus();         
            if(porFecha===true)$("#chkFechasSF_Mac").focus();
        }, function(mensaje){
            setMensaje("#mensajeFS_Mac", mensaje, 0);
            if(porDocumento===true)$("#chkDocSF_Mac").focus();  
            if(porSolicitantes===true)$("#txtSolicitanteFS_Mac").focus();         
            if(porFecha===true)$("#chkFechasSF_Mac").focus();
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeFS_Mac", errorThrow, 0);
    },function(){                    
    });      
}

function abrirSolicitudSF_Mac(numSolicitud){
    crearTabNuevo('accionDuplicados','DUPLICADOS'); 
    buscarSolicitudFS_Mac=function(){
        $("#radSolicitudDUP_Mac").click();
        $("#txtNumeroDUP_Mac").val(numSolicitud);
        $("#btnBuscarNumeroDUP_Mac").click();
    }
    buscarSolicitudFS_Mac();
}
function deshabilitaComponentesSF_Mac(){
    $("#txtIdTipoDocFS_Mac").attr("disabled", true);
    $("#txtDocFS_Mac").attr("disabled", true);
    $("#txtSolicitanteFS_Mac").attr("disabled", true); 
    $("#btnBuscarFS_Mac").button("option","disabled",false)  ;
    $("#btnRefrescarFS_Mac").button("option","disabled",false)  ;
    //1er criterio
    $("#txtIdTipoDocFS_Mac").val("");
    $("#txtDescTipoDocFS_Mac").val("");
    $("#txtDocFS_Mac").val("");
    //2do criterio
    $("#txtSolicitanteFS_Mac").val("");
    //3er criterio
    $("#txtFechaInicioFS_Mac").val("");
    $("#txtFechaFinFS_Mac").val("");
}

function imprimirDuplicadoSolicitudSF_Mac(numSolicitud,sufijo){
    ajaxGeneral("buscarDuplicado.htm", {
        numDuplicado:numSolicitud,
        opcionDuplicado: "1"//1 Duplicado Solicitud por ser la primera opcion en DUPLICADOS DE MAC
    },
    function(){
        setMensaje("#mensajeFS_Mac","IMPRIMIENDO DUPLICADO DE SOLICITUD...",1);                    
    }, function(datare){
        ejecutarSuccessDefault(datare, function(mensaje, datar){
            $("#mensajeFS_Mac").html(mensaje);    
            var tipoServicio=datar;
            var tipo = (tipoServicio=="127" || tipoServicio=="307")?1:2;
            var nombreBoton = "btn"+sufijo+"SF_Mac";
            $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=true&nro_solicitud=' + numSolicitud,nombreBoton,"mensajeFS_Mac", "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//            if(tipoServicio=="127" || tipoServicio=="307"){
//                $.downloadReporte("solicitudAccesoServicios.htm", {
//                    numSolicitud:numSolicitud,
//                    tipo:(tipoServicio=="127" || tipoServicio=="307")?1:2,
//                    duplicado:true
//                });
        }, function(mensaje){
            $("#mensajeFS_Mac").html(mensaje);
        }, function(mensaje){
            $("#mensajeFS_Mac").html(mensaje);
        });
    }, function(){
    }, function(){
    });
}
