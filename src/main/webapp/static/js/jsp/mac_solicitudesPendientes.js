/* 
 * @autor pk
 */
var usuPro;
var usuDis;
var idAre;
function inicializar_mac_solicitudesPendientes(usuarioProvincia,usuarioDistrito,idArea){
    $("#btnCerrarSP_Mac").button();
    $("#btnConsultarSP_Mac").button();
    estilizaBoton("#btnConsultarSP_Mac", BTN.BUSCAR);
    estilizaBoton("#btnCerrarSP_Mac", BTN.CANCELAR);
    $("#btnCerrarSP_Mac").click(function(){
        $("#dialog-CancelarSP_Mac").dialog("open");
    });
    
    $("#btnConsultarSP_Mac").click(function(){
        inicioSP_Mac();
    });
    this.usuPro=usuarioProvincia;
    this.usuDis=usuarioDistrito;
    this.idAre=idArea;
}
function after_ready_mac_solicitudesPendientes(){
    crearTablaSP_Mac();
    inicioSP_Mac();
    crearDialogMensajeConfirmacion("#dialog-CancelarSP_Mac", null, function(){
        cerrarPestania();
    }, null,"CERRAR LA CONSULTA DE SOLICITUDES PENDIENTES");    
}

function crearTablaSP_Mac(){
    $("#tablaSP_Mac").html("<table id='listSolPenSP_Mac' class='w100'></table><div id='plistSolPenSP_Mac' class='w100'></div>");    
    $("#listSolPenSP_Mac").jqGrid({
        data:'',
        datatype: "local",
        caption:'Solicitudes Pendientes',
        height: 'auto',
        width:750,
        rowNum: 15,
        rowList: [5,10,15,20],
        viewrecords: true,
        view:true,
        colNames:['Solicitud', 'Estado Tiempo Atencion','D&iacute;as','Fecha Registro', 'Fecha Seguimiento','Fecha Vencimiento','Area Anterior','Tarea Realizada','Tarea Pendiente', 'Derivar'],
        colModel:[       
        {
            name:'solicitud',
            index:'solicitud',
            width:2,
            align:'center', 
            sorttype:'int'
        },
        {
            name:'estadoTiempoAtencion',
            index:'estadoTiempoAtencion',
            width:2,
            align:'center', 
            hidden:true,
            search:false
        },
        {
            name:'tiempoAtencionCola',
            index:'tiempoAtencionCola',
            width:2,
            align:'center'
        },
        
        {
            name:'fechaRegistro',
            index:'fechaRegistro',
            width:3,
            align:'center'
        },
        
        {
            name:'fechaSeguimiento',
            index:'fechaSeguimiento',
            width:3,
            align:'center'
        },
        
        {
            name:'fechaVencimientoSolicitud',
            index:'fechaVencimientoSolicitud',
            width:3,
            align:'center'
        },

        {
            name:'idAreaActualTDesc',
            index:'idAreaActualTDesc',
            width:6,
            align:'center'
        },

        {
            name:'tareaAreaActual',
            index:'tareaAreaActual',
            width:6,
            align:'left'
        },        

        {
            name:'tareaAreaSiguiente',
            index:'tareaAreaSiguiente',
            width:6,
            align:'center'
        },

        {
            name:'codigo',
            index:'codigo',
            sorttype:"int",
            width:2,
            align:'center', 
            search:false
        }
        ],
        sortname:'estadoTiempoAtencion',
        sortorder:'desc',
        hidegrid: false,
        
        pager: "#plistSolPenSP_Mac"
    }).navGrid("#plistSolPenSP_Mac",{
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
    $.addFuncBuscar("#listSolPenSP_Mac");    
}

function atenderSP_Mac(numsol){
    globalSolicitudAtender=numsol;
    var idArea = idAre;
    if(!crearTabNuevo('accionDerivarSolicitudes','DERIVAR SOLICITUDES',idArea)){
        var arr= $("a:contains('DERIVAR SOLICITUDES')");
        if(arr!==undefined && arr!=null && arr.length!=0){
            $("#txtNumBuscarSolicitud_AS").val(numsol);
            setTimeout(function(){
                $("#btnBuscarSolicitud_AS").click()
            },T_SMALL);
            $(arr[0]).click();
        }   
    }             
}    
function inicioSP_Mac(){
    $("#mensajeSP_Mac").html("<span class='lbinfo'> CARGANDO SOLICITUDES PENDIENTES...</span>");        
    $("#listSolPenSP_Mac").clearGridData();
    $("#listSolPenSP_Mac").trigger('reloadGrid');
    
    var exito=false;
    ajaxGeneral("listasolpencat.htm", {
        idProvincia:usuPro,//prov:usuPro,dist:usuDis,
        idDistrito:usuDis,
        insc:-1, 
        idAreaSig:idAre,
        fechaInicial:"",
        fechaFinal:""
        
    },
    function(){
        $("#btnConsultarSP_Mac").button("option","disabled",true);
    },
    function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, datare){
            var dataJson=JSON.parse(datare);
            var cantSolInconsistenciaFecha=0;
            var mjeInconsistenciaFecha="";//cuando taco<0
            for(var i in dataJson){
                var taco=dataJson[i].tiempoAtencionCola;
                var estiloInconsistenciaFecha=((taco<0)?"btnTr6":"btnTr3");
                if(taco<0)cantSolInconsistenciaFecha++;
                //1:normal, 2:por acabar, 3:acabado Logica en BussinessSolicitudes.java
                var estilo=(dataJson[i].estadoTiempoAtencion==3)?"btnTr5":(dataJson[i].estadoTiempoAtencion==2)?"btnTr4":"btnTr3";
                dataJson[i].solicitud= "<input type='button' class='"+estilo+"' value='"+$.trim(dataJson[i].numSolicitud)+"' title='"+dataJson[i].numSolicitud+"'>";
                dataJson[i].tiempoAtencionCola="<label class='"+estiloInconsistenciaFecha+"'>"+dataJson[i].tiempoAtencionCola+"</label>";
                //dataJson[i].solicitud= "<label class='"+estilo+"'>"+ $.trim(dataJson[i].numSolicitud) + "</label>";
                dataJson[i].codigo='<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick=\u0027atenderSP_Mac('+dataJson[i].numSolicitud+');\u0027 ><img src=\u0027resources/imagenes/page-next.png\u0027/></button>';                                        
            }
            mjeInconsistenciaFecha=((cantSolInconsistenciaFecha>0)?"</br><span class='lbFracaso'>EXISTEN "+cantSolInconsistenciaFecha+" SOLICITUDES CON N&deg; DE D&Iacute;AS NEGATIVO POR TENER FECHA DE REGISTRO MAYOR A LA FECHA ACTUAL</span>":"");
            $("#mensajeSP_Mac").html(mensaje+mjeInconsistenciaFecha);
            $("#listSolPenSP_Mac").jqGrid('setGridParam',{
                data: dataJson
            });
            $("#listSolPenSP_Mac").trigger('reloadGrid');
            exito=true;  
        }, function(mensaje){
            $("#mensajeSP_Mac").html(mensaje);
        }, function(mensaje){
            $("#mensajeSP_Mac").html(mensaje);
        })
                                      
    }, function(){}, 
        function(){
            $("#btnConsultarSP_Mac").button("option","disabled",false);
        });
}    