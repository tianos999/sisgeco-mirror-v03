/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_registroProyectoConvenio(listas){
    crearComponentesRPC_Mac(listas);
    asignarEventosRPC_Mac();    
    iniciarRPC_Mac();
}

function crearComponentesRPC_Mac(listas){
    $("#btnGuardarRPC_Mac").button();
    $("#btnCancelarRPC_Mac").button();
    
    estilizaBoton("#btnGuardarRPC_Mac", BTN.GUARDAR);
    estilizaBoton("#btnCancelarRPC_Mac", BTN.CANCELAR);
    limitarCajaTexto("#txtDescripcionRPC_Mac", 200);
    cargaDataAutoComp(listas.listaConceptos, "#txtIdConceptoRPC_Mac", "#txtDescConceptoRPC_Mac", "#txtDescripcionRPC_Mac");
    crearDialogMensajeConfirmacion("#dialog-registrarRPC_Mac", null,function(){
        registrarProyectoRPC_Mac();
        $("#dialog-registrarRPC_Mac").dialog("close");
    },null,"&#191; SEGURO QUE DESEA REGISTRAR EL PROYECTO PARA CONVENIO?");
    crearDialogMensajeConfirmacion("#dialog-cerrarRPC_Mac", null,function(){
        cerrarPestania();
        $("#dialog-cerrarRPC_Mac").dialog("close");
    },null,"&#191; DESEA SALIR DEL REGISTRO DE PROYECTO PARA CONVENIO?");
    
    crearTablaRPC_Mac();
}

function asignarEventosRPC_Mac(){
    saltoSiguiente("#txtNumProyectoRPC_Mac", "#txtIdConceptoRPC_Mac", 'num');
    saltoSiguiente("#txtDescripcionRPC_Mac", "#btnGuardarRPC_Mac", 'num_car');
    $("#btnGuardarRPC_Mac").click(function(){
        verificarDatosRPC_Mac();
    });
    $("#btnCancelarRPC_Mac").click(function(){
        $("#dialog-cerrarRPC_Mac").dialog("open");
    });
}

function verificarDatosRPC_Mac(){
    var campos = [];        
    campos = [
    {
        id:"#txtNumProyectoRPC_Mac",
        descripcion:"NUMERO_DE_PROYECTO"
    },
    {
        id:"#txtIdConceptoRPC_Mac",
        descripcion:"CONCEPTO"
    },
    {
        id:"#txtDescripcionRPC_Mac",
        descripcion:"DESCRIPCION"
    }
    ]
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!==0){
        setMensaje("#mensajeRPC_Mac", "CAMPOS FALTANTES: "+salida, 3);
        return;
    }
    $("#dialog-registrarRPC_Mac").dialog("open");    
}

function limpiarDatosRPC_Mac(){
    $("#txtNumProyectoRPC_Mac").val("");
    $("#txtIdConceptoRPC_Mac").val("");
    $("#txtDescConceptoRPC_Mac").val("");
    $("#txtDescripcionRPC_Mac").val("");
}

function registrarProyectoRPC_Mac(){    
    var dataPost = getDataPostRPC_Mac();
    ajaxGeneral("registrarProyectoConvenioEncargatura.htm", dataPost, function(){
        adcoui("#btnGuardarRPC_Mac", false);
        setMensaje("#mensajeRPC_Mac","REGISTRANDO PROYECTO...", 1);        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            setMensaje("#mensajeRPC_Mac", mensaje, 2);    
            limpiarDatosRPC_Mac();
            setTimeout(function(){
                obtenerDatosRPC_Mac();
            }, T_NORMAL);
        }, function(mensaje){
            setMensaje("#mensajeRPC_Mac",mensaje, 3);    
        }, function(mensaje){
            setMensaje("#mensajeRPC_Mac",mensaje, 3);    
        });
    }, function(a,b,error){
        setMensaje("#mensajeRPC_Mac",error, 4);
    }, function(){
        adcoui("#btnGuardarRPC_Mac", true);
    });    
}

function getDataPostRPC_Mac(){
    var data = {
        objProyecto:JSON.stringify({
            descripcion : $("#txtDescripcionRPC_Mac").val(),
            numeroProyectoEps : $("#txtNumProyectoRPC_Mac").val(),
            idConcepto: $("#txtIdConceptoRPC_Mac").val()
        })
    };
    return data;
}

function iniciarRPC_Mac(){    
    obtenerDatosRPC_Mac();
}

function obtenerDatosRPC_Mac(){    
    var dataPost = {};    
    ajaxGeneral("obtenerDatosConvenioEncargatura.htm", dataPost, function(){
        setMensaje("#mensajeRPC_Mac","OBTENIENDO PROYECTOS...", 1);
        $("#listRPC_Mac").clearGridData();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var dat = JSON.parse(data);
            setMensaje("#mensajeRPC_Mac", mensaje, 2);            
            $("#listRPC_Mac").setDataJQrid(dat);    
        }, function(mensaje){
            setMensaje("#mensajeRPC_Mac",mensaje, 3);    
        }, function(mensaje){
            setMensaje("#mensajeRPC_Mac",mensaje, 3);    
        });
    }, function(a,b,error){
        setMensaje("#mensajeRPC_Mac",error, 4);
    }, function(){
    });
    
}

function crearTablaRPC_Mac(){      
    var tabla = $("#listRPC_Mac");
    var c = ['Id','Descripcion','Num.Proy.','Concepto'];
    var cm = [
    {
        name:'idCorrConvenioEncargatura',
        index:'idCorrConvenioEncargatura', 
        width:1, 
        align:'right', 
        sorttype:'integer',
        search:true,
        key:true
    },{
        name:'descripcion',
        index:'descripcion', 
        width:5, 
        align:'left', 
        search:true
    },
    {
        name:'numeroProyectoEps', 
        index:'numeroProyectoEps',
        width:2,
        align:'right', sorttype:"int",
        search:true
    },
    {
        name:'descConcepto',
        index:'descConcepto',
        width:4, 
        align:'left', 
        search:true
    }];
    var data = [];
    jQuery(tabla).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: 'auto',
        width:375,
        rowNum:10,
        rowList:[5,10,15],
        colNames:c,
        colModel:cm,
        pager: "#plistRPC_Mac",
        viewrecords: true,
        sortname: 'idCorrConvenioEncargatura',
        caption:"LISTADO DE PROYECTOS"
    });             
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}