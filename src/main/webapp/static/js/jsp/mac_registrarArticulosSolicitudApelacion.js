/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


function inicializa_mac_registrarArticulosSolicitudApelacion(){
    $("#btnGuardarSolictudApelacion").button();
    $("#btnRegresarSolictudApelacion").button();
    $("#btnAgregarSAD_Mac").button();
    saltoSiguiente("#txtArticuloSAS_Mac", "#txtEstadoArticuloSAS_Mac");
    saltoSiguiente("#txtEstadoArticuloSAS_Mac", "#txtAreaDescripcionSAS_Mac");
    saltoSiguiente("#txtAreaDescripcionSAS_Mac", "#btnAgregarSAD_Mac");
       
    
    $("#btnAgregarSAD_Mac").click(function() {
        agregarDescripcionRSAS_Mac();
    });
    
    jQuery("#tablaDescripcionSA_Mac").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: 'auto',
        rownumbers: true,
        width:650,
        rowNum: 5,
        rowList: [5,10],
        caption:"LISTA DE ARTICULOS",
        colNames:['Numero','Articulo','Estado','Descripcion','Eliminar'],
        colModel:[
        {
            name:'id',
            index:'id',
            width:50,
            sorttype:"int",
            align:'center', 
            hidden:true
        },
        {
            name:'articulo',
            index:'articulo',
            width:50,
            align:'left'
        },
        {
            name:'estado',
            index:'estado',
            width:50,
            align:'left'
        },
        {
            name:'descripcion',
            index:'descripcion',
            width:400,
            align:'left'
        },
        {
            name:'eliminar',
            index:'eliminar',
            width:50,
            align:'center'
        }
        ],
        pager: "#ptablaDescripcionSA_Mac",
        viewrecords: true
    });
    listAllEstadoArticulos_RASA_Mac();
    cargarEstadosArticulo_RASA_Mac();
    $("#divRetornoReclamoSAS_Mac").hide();
}

function agregarSolicitudApelacion(){
    
    var articulo = $("#txtArticuloSAS_Mac").val();
    var estado = $("#txtEstadoArticuloSAS_Mac").val();
    var desc = $("#txtAreaDescripcionSAS_Mac").val();
    if(articulo.length == 0){
        setMensaje("#mensajeCSA_Mac","INGRESE ARTICULO",3);
        $("#txtArticuloSAS_Mac").focus();
        return;
    }
    if(estado.length == 0){
        setMensaje("#mensajeCSA_Mac","SELECCIONE ESTADO ARTICULO",3);
        $("#txtDescEstadoArticuloSAS_Mac").focus();
        return;
    }
    if(desc.length==0){
        setMensaje("#mensajeCSA_Mac","INGRESE DESCRIPCION",3);
        $("#txtAreaDescripcionSAS_Mac").focus();
        return;
    }
    var data = $("#tablaDescripcionSA_Mac").getGridParam('data');    
    var nextIndex = 1+data.length;
    var btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delDescripcionSA_Mac("+nextIndex+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id:nextIndex,
        estado:estado,
        articulo:articulo,
        descripcion:desc.toUpperCase(),
        eliminar:btnEliminar
    };
    data.push(obj);
    $("#tablaDescripcionSA_Mac").setDataJQrid(data);
    $("#txtArticuloSAS_Mac").val("");
    $("#txtEstadoArticuloSAS_Mac").val("");
    $("#txtDescEstadoArticuloSAS_Mac").val("");
    $("#txtAreaDescripcionSAS_Mac").val("");
    $("#txtArticuloSAS_Mac").focus();
    $("#btnGuardarSolictudApelacion").button("option","disabled",false);
}

function delDescripcionSA_Mac(id){
    $("#tablaDescripcionSA_Mac").delRowData(id);
    $("#tablaDescripcionSA_Mac").trigger('reloadGrid');
    $("#txtArticuloSAS_Mac").focus();
    DesHabBtnGuardar(id, "btnGuardarSolictudApelacion");
}

function DesHabBtnGuardar(filas, boton){
    if(filas==1){
        $("#"+boton).button("option","disabled",true);
    }
    else{
        $("#"+boton).button("option","disabled",false);
    }
}
/*
function verificarEstadoArticuloRASA_Mac(id){
}
*/
function buscarEstadoArticulo(){
    
    ajaxGeneral("obtenerEstadoArticulos.htm", {
        estadoArticulo:$("#txtEstadoArticuloSAS_Mac").val()
    }, 
    function(){
        $("#btnAgregarSAD_Mac").button("option","disabled",true);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje,datar ){ 
                var data = JSON.parse(datar);
                reiniciarFormISS_Mac();
                cargaDatosFromSuministroISS_Mac(data);
                setMensaje("#mensajeISS_Mac",mensaje,0);
                $("#txtIdServicioISS_Mac").focus();
                exito = true;                
                $("#txtIdServicioISS_Mac").focus(); 
            }, 
            function(mensaje){
                setMensaje("#mensajeISS_Mac",mensaje,0);
                $("#txtNumInscripcionISS_Mac").focus();
            },
            function(mensaje){
                setMensaje("#mensajeISS_Mac",mensaje,0);                 
                $("#txtNumInscripcionISS_Mac").focus();
            });
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeISS_Mac",errorThrow,0);
    }, 
    function(){
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",exito);
    }
    );
    
}

    function listAllEstadoArticulos_RASA_Mac(){
    ajaxGeneral("obtenerEstadosArticulo.htm",{},function(){
        setMensaje("#mensajeISS_Mac", "Cargando Estados ...", 1);
        $("#tabsISS_MacDatosIniciales").block(
        {
            message: "<span class=\"lbinfo\">Cargando Listas Necesarias</span>",
            css:{
                backgroundColor: '#B0C4DE',
                opacity: 0.4
            }
        }
        ); 
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje, data){
                cargaDataAutoComp(eval(data), "#txtEstadoArticuloSAS_Mac", "#txtDescEstadoArticuloSAS_Mac",null,function(id){
                   // verificarEstadoArticuloRASA_Mac(id);
                });
            }, 
            function(mensaje){                
            }, function(mensaje){});
    }, function(){}, function(){}, true);
}

/*function getListaEstadoArticulo(){
    return "";
}*/

function cargarEstadosArticulo_RASA_Mac(){
    cargaDataAutoComp(getListaEstadoArticulo(), "#txtEstadoArticuloSAS_Mac", "#txtDescEstadoArticuloSAS_Mac", null, function(id){
        getItemFromLisObjtWithID(getListaEstadoArticulo(),id); 
        saltoSiguiente("#txtEstadoArticuloSAS_Mac","#txtDescEstadoArticuloSAS_Mac");
        
    },2, null, function(){      
    });
}

function agregarDescripcionRSAS_Mac(){
    var articulo = $("#txtArticuloSAS_Mac").val();
    var desc = $("#txtAreaDescripcionSAS_Mac").val();
    var estado=$("#txtEstadoArticuloSAS_Mac").val();
    
    var campos= [];
    campos.push({
        id:"#txtArticuloSAS_Mac",
        descripcion:"NUMERO_ARTICULO"
    },
    {
        id:"#txtAreaDescripcionSAS_Mac",
        descripcion:"DESCRIPCION_ARTICULO"
    },
    {
        id:"#txtEstadoArticuloSAS_Mac",
        descripcion:"ESTADO_ARTICULO"
    }
    ); 
    
    var mensaje = evaluarCamposVacios(campos);
    if(mensaje.length >0){
        setMensaje("#mensajeRARS_Mac", "CAMPOS FALTANTES EN ART\xCDCULOS: "+ mensaje, 3);
        $("#tabsCSA_Mac").tabs({
            selected: 1
        });
        return;
    }
    
    var data = $("#tablaDescripcionSA_Mac").getGridParam('data');    
    var nextIndex = 1+data.length;
    var btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delDescripcionSA_Mac("+nextIndex+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id:nextIndex,
        articulo:articulo,
        estado:estado,
        descripcion:desc.toUpperCase(),
        eliminar:btnEliminar
    };
    data.push(obj);
    $("#tablaDescripcionSA_Mac").setDataJQrid(data);
    $("#txtAreaDescripcionSAS_Mac").val("");
    $("#txtArticuloSAS_Mac").focus();
    verificarEstadoArticuloRASA_Mac($("#txtEstadoArticuloSAS_Mac").val(),1);
}

function delDescripcionSA_Mac(id){
    var estadoArticulo = $("#tablaDescripcionSA_Mac").jqGrid ('getCell', id, 'estado');
    verificarEstadoArticuloRASA_Mac(estadoArticulo, 0);
    console.log("estadoArticulo = "+estadoArticulo );
    $("#tablaDescripcionSA_Mac").delRowData(id);
    $("#tablaDescripcionSA_Mac").trigger('reloadGrid');
    $("#txtAreaDescripcionSAS_Mac").focus();
}

function verificarEstadoArticuloRASA_Mac(id, opcion) {//opcion 0 quitar, 1 agregar, 
    switch (id) {
        case '1':
            console.log("anterior tieneFundado=" + tieneFundado);
            if (opcion == 0) {
                tieneFundado--;
            } else {
                tieneFundado++;
            }
            console.log("nuevo tieneFundado=" + tieneFundado);
            break;
        case '2':
        case '4':
            console.log("anterior tieneInfundado_Nulidad=" + tieneInfundado_Nulidad);
            if (opcion == 0) {
                tieneInfundado_Nulidad--;
            } else {
                tieneInfundado_Nulidad++;
            }
            console.log("nuevo tieneInfundado_Nulidad=" + tieneInfundado_Nulidad);
            break;
        default :
            break;
    }
    if (tieneFundado <= 0 && tieneInfundado_Nulidad > 0) {
        mdch("#chkRetornoReclamoSAS_Mac", false);
        $("#divRetornoReclamoSAS_Mac").show();
    } else {
        mdch("#chkRetornoReclamoSAS_Mac", false);
        $("#divRetornoReclamoSAS_Mac").hide();
    }
}