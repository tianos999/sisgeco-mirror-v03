/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var idUU;
var idTipCartera;
var insertarActualizar=2;//1:ins,2:act
var listaCatResidencial=[];
var listaCatNoResidencial=[];
var filaSeleccionada=0;
var aux=0;//0;se cargara lista de detalles despues de escoger idCartera,1:se cargara lista despues de guardar o actualizar
var nroMaximoMesesCartera = 0;
var nroMinimoMesesCartera = 0;
function inicializar_cob_mantenimientoCartera(listaCartera, listaClaseUU, listaTipoCartera, listaCategorias){    
    $("#btnNuevoCarDet1_Cob").button();
    $("#btnNuevoCarDet2_Cob").button();
    $("#btnGuardarCarDet_Cob").button();
    $("#btnEliminarCarDet_Cob").button();
    estilizaBoton("#btnNuevoCarDet1_Cob", BTN.NUEVO);
    estilizaBoton("#btnNuevoCarDet2_Cob", BTN.NUEVO);
    estilizaBoton("#btnGuardarCarDet_Cob", BTN.GUARDAR);
    estilizaBoton("#btnEliminarCarDet_Cob", BTN.ELIMINAR);
    cargaDataAutoComp(listaClaseUU, "#txtIdClaseUU_Cob","#txtDesClaseUU_Cob");
    cargaDataAutoComp(listaTipoCartera, "#txtIdTipCartera_Cob","#txtDesTipCartera_Cob");
    //cargaDataAutoComp(listaCategorias, "#txtIdCategoria_Cob","#txtDesCategoria_Cob");
    saltoSiguiente("#txtIdCartera_Cob", "#tablaCartera_Cob");
    saltoSiguiente("#txtIdCategoria_Cob", "#txtNumRecDeu_Cob");
    saltoSiguiente("#txtNumRecDeu_Cob", "#txtCuoIniMin_Cob");
    saltoSiguiente("#txtCuoIniMin_Cob", "#txtNumCuoMax_Cob","num",2,function(){
        var cuotaMin = parseFloat($("#txtCuoIniMin_Cob").val());
        if(! (cuotaMin >=0 && cuotaMin<= 1)){
            $("#txtCuoIniMin_Cob").val('');            
            $("#txtCuoIniMin_Cob").focus();
            $("#mensajeManCarDet_Cob").html("<span class='lbFracaso'>CUOTA MINIMA DEBE ESTAR ENTRE 0 Y 1</span>");
        }else{
            $("#txtNumCuoMax_Cob").focus();
            $("#mensajeManCarDet_Cob").html("");
        }
    });
    saltoSiguiente("#txtNumCuoMax_Cob", "#btnGuardarCarDet_Cob");    
    $("#txtIdCartera_Cob").focus();
    separarListaCategoriasXClaseUU(listaCategorias);
    var listaConvertidaObjetoTipo = convertirObjetoTipoMC_Cob(listaCartera,listaClaseUU,listaTipoCartera);
    cargaDataAutoComp(listaConvertidaObjetoTipo, "#txtIdCartera_Cob", "#txtDescCartera_Cob", null,
    function(idCartera){
         prepararVistaAntesCargarTabla(idCartera,listaCartera);
          listarCarteraDetalle();
    });
   
    eventoClickManCar();
    
    crearDialogMensajeConfirmacion("#dialog-eliminarCarteraDetalle", null, 
        function(){
            eliminarCarteraDetalle();
        }, null, "&#191;DESEA ELIMINAR ESTE DETALLE?");
        
    crearDialogMensajeConfirmacion("#dialog-guardarCarteraDetalle", null, 
        function(){
            guardarCarteraDetalle();            
        }, null, "&#191;DESEA GUARDAR ESTE DETALLE?"); 
        
    crearTablaCartera_Cob("#tablaCartera_Cob","#ptablaCartera_Cob");  
    $("#divManCar_Cob").hide();
    
}
function convertirObjetoTipoMC_Cob(listaCartera,listaClaseUU,listaTipoCartera){
    var lista=[];
    for(var i in listaCartera){
        var obj={};
        obj.id = listaCartera[i].idCorrCartera;
        obj.descripcion = getDescripcionListas(listaCartera[i].idClaseUnidadUsoT,listaClaseUU)+" | "+getDescripcionListas(listaCartera[i].idTipoCarteraT,listaTipoCartera);
        lista.push(obj);
    }
    return lista;
}

function separarListaCategoriasXClaseUU(listaCategorias){
    for(var i in listaCategorias){
        var ob = {};
        ob.id=listaCategorias[i].id;
        ob.descripcion=listaCategorias[i].descripcion;
        if($.trim(listaCategorias[i].idClaseUnidUso)=="1"){            
            listaCatResidencial.push(ob);
        }else{
            if($.trim(listaCategorias[i].idClaseUnidUso)=="2"){
                listaCatNoResidencial.push(ob);
            }
        }
    }
}


function after_ready_cob_mantenimientoCartera(){
    
}

function getDescripcionListas(id,lista){
    for(var i in lista)
        if(lista[i].id==id){
            return lista[i].descripcion;
        }
    return "";
}

function eventoClickManCar(){
    $("#btnGuardarCarDet_Cob").click(function(){
        validadDatosCarteraDetalle();
    });
    $("#btnEliminarCarDet_Cob").click(function(){ 
        if($.trim($("#txtIdCarteraDetalle_Cob").val())!="")
            $("#dialog-eliminarCarteraDetalle").dialog("open");
        else setMensaje("#txtIdCarteraDetalle_Cob", "VALOR DE ID CARTERA DETALLE VAC&Iacute;O", 3);
    });
    $("#btnNuevoCarDet1_Cob").click(function(){
        $("#btnNuevoCarDet1_Cob").hide();
        prepararNuevoDetalle();
        bajarPantalla();
        //bajarPantallaParaDetalle("#tablaCartera_Cob");
    });
    $("#btnNuevoCarDet2_Cob").click(function(){
        prepararNuevoDetalle();        
    });   
    
}

function prepararNuevoDetalle(){
    setEnabledComponentes(true);
    limpiaFormCarteraDetalle();
    $("#divManCar_Cob").show();
    setMensaje("#mensajeManCarDet_Cob", "INGRESE LOS DATOS DEL FORMULARIO PARA REGISTRAR UN NUEVO DETALLE DE CARTERA", 1);
    $("#txtIdCategoria_Cob").focus();
    $("#txtIdCarteraAux_Cob").val($("#hddIdCartera_Cob").val()+" | "+$("#txtDesClaseUU_Cob").val()+" "+$("#txtDesTipCartera_Cob").val());
    $("#txtIdCarteraDetalle_Cob").val("Auto");
    adcoui("#btnEliminarCarDet_Cob",false);
    insertarActualizar=1;
    cargaDataAutoComp(($("#txtIdClaseUU_Cob").val()==1)?listaCatResidencial:listaCatNoResidencial, "#txtIdCategoria_Cob","#txtDesCategoria_Cob");
}

function prepararVistaAntesCargarTabla(id,listaCartera){
    $("#hddIdCartera_Cob").val(id);
    $("#divManCar_Cob").hide();
    $("#btnNuevoCarDet1_Cob").show();
    adcoui("#btnNuevoCarDet1_Cob",false);
    $("#txtIdCartera_Cob").val(id);
    for(var i in listaCartera)
        if(listaCartera[i].idCorrCartera==id){
            idUU=listaCartera[i].idClaseUnidadUsoT;
            idTipCartera=listaCartera[i].idTipoCarteraT;
        }
    asignarValorAC("#txtIdClaseUU_Cob","#txtDesClaseUU_Cob",idUU);
    asignarValorAC("#txtIdTipCartera_Cob","#txtDesTipCartera_Cob",idTipCartera);
}

function listarCarteraDetalle(){
    ajaxGeneral("buscarCarteraDetalleXIdCartera.htm", {
        idCartera:$.trim($("#txtIdCartera_Cob").val())
    },function(){
        setMensaje("#mensajeManCar_Cob", "BUSCANDO DETALLE", 1);
        $("#tablaCartera_Cob").clearGridData();
        $("#tablaCartera_Cob").trigger('reloadGrid');        
    }, 
    function(datar){            
        ejecutarSuccessDefault(datar, function(msg,datar){            
            var dataCartera = JSON.parse(datar);
            nroMinimoMesesCartera = dataCartera.mesesMinimo;
            nroMaximoMesesCartera = dataCartera.mesesMaximo;
            var mydata = dataCartera.listaDetalle;
            var fila=0;
            for(var i in mydata){
                if(fila%15==0){
                    fila = 0;
                }
                fila = fila + 1;
                mydata[i].idCorrCarteraDetalleAux = mydata[i].idCorrCarteraDetalle;
                mydata[i].idCorrCarteraDetalle="<input type=\u0027button\u0027 id=\u0027btn_manCar_"+i+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027cargarCarteraDetalleSeleccionada("+mydata[i].idCorrCarteraDetalle+")\u0027 value=\u0027"+mydata[i].idCorrCarteraDetalle+"\u0027>";
            }
            $("#tablaCartera_Cob").addRowData($("#tablaCartera_Cob").getGridParam('records'),mydata,'last');
            $("#tablaCartera_Cob").trigger('reloadGrid');            
            (aux==0)?setMensaje("#mensajeManCar_Cob", msg, 2):setMensaje("#mensajeManCar_Cob", "TABLA ACTUALIZADA", 2);
            //setMensaje("#mensajeManCar_Cob", msg, 2);
            adcoui("#btnNuevoCarDet1_Cob",true);
            
        }, 
        function(msg,datar){
            var dataCartera = JSON.parse(datar);
            nroMinimoMesesCartera = dataCartera.mesesMinimo;
            nroMaximoMesesCartera = dataCartera.mesesMaximo;
            adcoui("#btnNuevoCarDet1_Cob",true);
            setMensaje("#mensajeManCar_Cob", msg, 2);
        }, 
        function(msg){
            adcoui("#btnNuevoCarDet1_Cob",false);
            setMensaje("#mensajeManCar_Cob", msg, 2);        
        },null,null,null,aux==0?true:false);            
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeManCar_Cob",errorThrow,0);
    }, 
    function(){
        });    
}

function guardarCarteraDetalle(){    
    ajaxGeneral("actualizarCarteraDetalle.htm", {
        idCartera:$("#txtIdCarteraAux_Cob").val().split(' | ')[0],
        idCarteraDetalle:$("#txtIdCarteraDetalle_Cob").val(),
        idCategoria:$("#txtIdCategoria_Cob").val(),
        nroRecibosDeuda:$("#txtNumRecDeu_Cob").val(),
        cuotaInicialMinima:$("#txtCuoIniMin_Cob").val(),
        numeroCuotasMaxino:$("#txtNumCuoMax_Cob").val(),
        insertarActualizar:insertarActualizar
        
    },function(){
        setMensaje("#mensajeManCarDet_Cob", "GUARDANDO DETALLE", 1);
        adcoui("#btnEliminarCarDet_Cob",false);
        adcoui("#btnGuardarCarDet_Cob",false);
    }, 
    function(datar){            
        ejecutarSuccessDefault(datar, function(msg,datar){
            aux=1;
            setEnabledComponentes(false);
            $("#mensajeManCarDet_Cob").html(msg);            
            listarCarteraDetalle();            
        //            $("#mensajeManCar_Cob").html("TABLA ACTUALIZADA");
            
        }, 
        function(msg){
            setMensaje("#mensajeManCarDet_Cob", msg, 2);
            adcoui("#btnGuardarCarDet_Cob",true);
            $("#txtIdCategoria_Cob").focus();
        }, 
        function(msg){
            setMensaje("#mensajeManCarDet_Cob", msg, 2);
            adcoui("#btnGuardarCarDet_Cob",true);
            $("#txtIdCategoria_Cob").focus();
        },null,null,null,false);            
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeManCarDet_Cob",errorThrow,0);
    }, 
    function(){
        //adcoui("#btnGuardarCarDet_Cob",true);
        //adcoui("#btnEliminarCarDet_Cob",true);           
        });    
}

function eliminarCarteraDetalle(){
    ajaxGeneral("eliminarCarteraDetalle.htm", {
        idCarteraDetalle:$("#txtIdCarteraDetalle_Cob").val()
    },function(){
        setMensaje("#mensajeManCarDet_Cob", "ELIMINANDO DETALLE", 1);
        adcoui("#btnEliminarCarDet_Cob",false);
        adcoui("#btnGuardarCarDet_Cob",false);
    }, 
    function(datar){            
        ejecutarSuccessDefault(datar, function(msg,datar){
            setEnabledComponentes(false);            
            $("#tablaCartera_Cob").delRowData(filaSeleccionada);
            //$("#tablaCartera_Cob").trigger('reloadGrid');
            $("#mensajeManCarDet_Cob").html(msg);
        }, 
        function(msg){
            setMensaje("#mensajeManCarDet_Cob", msg, 2);
            adcoui("#btnEliminarCarDet_Cob",true);
        }, 
        function(msg){
            setMensaje("#mensajeManCarDet_Cob", msg, 2);
            adcoui("#btnEliminarCarDet_Cob",true);
        },null,null,null,false);            
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeManCarDet_Cob",errorThrow,0);
    }, 
    function(){
        //adcoui("#btnEliminarCarDet_Cob",true);
        });
    
}

function crearTablaCartera_Cob(tabla, pie){
    var c = ['AUX','ID CARTERA DETALLE','ID CARTERA', 'ID CATEGOR&Iacute;A','CATEGOR&Iacute;A','N&deg; RECIBOS DEUDA','CUOTA INICIAL M&Iacute;NIMA','N&deg; CUOTAS M&Aacute;XIMO'];
    var cm = [
    {
        name:'idCorrCarteraDetalleAux',//idCorrCarteraDetalleAux
        index:'idCorrCarteraDetalleAux',
        width:3,
        align:'center',
        hidden:true
    },
        
    {
        name:'idCorrCarteraDetalle',//idCorrCarteraDetalle
        index:'idCorrCarteraDetalle',
        width:3,
        sorttype:"int",
        align:'center'
    //hidden:true
    },
        
    {
        name: 'idCorrCartera',
        index: 'idCorrCartera',
        width:2,
        align:'center',
        hidden:true
    },

    {
        name:'idCorrCategoria',
        index:'idCorrCategoria',
        width:2,
        align:'center',
        sorttype:'int',
        hidden:true
    },
    {
        name:'descCategoria',
        index:'descCategoria',
        width:2,
        align:'center',
        sorttype:'int',
    },
    {
        name:'nroRecibosDeuda',
        index:'nroRecibosDeuda',
        width:2,
        align:'center',
        sorttype:'int'
    },

    {
        name:'cuotaInicialMinima',
        index:'cuotaInicialMinima',
        width:2,
        align:'center',
        sorttype:'int'
    },

    {
        name:'numeroCuotasMaximo',
        index:'numeroCuotasMaximo',
        width:2,
        align:'center',
        sorttype:'integer'
    }
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        caption: 'CARTERA',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 15,                                                                                                                                  
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        sortname: 'id',
        hidegrid: false,
        pager: pie,
        loadtext:'Cargando',
        emptyrecords:'No hay resultados'
    });
    $(tabla).trigger('reloadGrid'); 
    $.addBtnImprimir(tabla);
}

function cargarCarteraDetalleSeleccionada(idCorrCarteraDetalle){
    
    $("#btnNuevoCarDet1_Cob").hide();    
    setEnabledComponentes(true); 
    
    
    ajaxGeneral("buscarCarteraDetalle.htm", {
        idCarteraDetalle:idCorrCarteraDetalle
    },function(){
        setMensaje("#mensajeManCarDet_Cob", "BUSCANDO DETALLE CARTERA", 1);
        $("#btnGuardarCarDet_Cob").button("disabled",true);
        $("#btnEliminarCarDet_Cob").button("disabled",true);

    }, 
    function(datar){            
        ejecutarSuccessDefault(datar, function(msg,datar){
            var carDetalle = JSON.parse(datar);
            $("#txtIdCategoria_Cob").focus();
            $("#txtIdCarteraAux_Cob").val(carDetalle.idCorrCartera+" | "+$("#txtDesClaseUU_Cob").val()+" "+$("#txtDesTipCartera_Cob").val());
            $("#txtIdCarteraDetalle_Cob").val(carDetalle.idCorrCarteraDetalleAux);
            cargaDataAutoComp(($("#txtIdClaseUU_Cob").val()==1)?listaCatResidencial:listaCatNoResidencial, "#txtIdCategoria_Cob","#txtDesCategoria_Cob");
            asignarValorAC("#txtIdCategoria_Cob","#txtDesCategoria_Cob",carDetalle.idCorrCategoria);
            $("#txtNumRecDeu_Cob").val(carDetalle.nroRecibosDeuda);
            $("#txtCuoIniMin_Cob").val(carDetalle.cuotaInicialMinima);
            $("#txtNumCuoMax_Cob").val(carDetalle.numeroCuotasMaximo);    
            $("#mensajeManCarDet_Cob").html(msg);
            
            $("#divManCar_Cob").show();
            bajarPantalla();
            insertarActualizar=2;
        }, 
        function(msg){
            setMensaje("#mensajeManCarDet_Cob", msg, 2);
            $("#btnGuardarCarDet_Cob").button("disabled",true);
            $("#btnEliminarCarDet_Cob").button("disabled",true);
        }, 
        function(msg){
            setMensaje("#mensajeManCarDet_Cob", msg, 2);
            $("#btnGuardarCarDet_Cob").button("disabled",true);
            $("#btnEliminarCarDet_Cob").button("disabled",true);
        },null,null,null,false);            
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeManCarDet_Cob",errorThrow,0);
    }, 
    function(){
        $("#btnGuardarCarDet_Cob").button("disabled",false);
        $("#btnEliminarCarDet_Cob").button("disabled",false);
    });   
   
    
}

function setEnabledComponentes(b){
    $("#txtIdCategoria_Cob").attr("readonly",!b);
    $("#txtNumRecDeu_Cob").attr("readonly", !b);
    $("#txtCuoIniMin_Cob").attr("readonly", !b);
    $("#txtNumCuoMax_Cob").attr("readonly", !b);
    adcoui("#btnGuardarCarDet_Cob",b);
    adcoui("#btnEliminarCarDet_Cob",b);
}

function limpiaFormCarteraDetalle(){
    $("#mensajeManCarDet_Cob").html("");
    $("#txtIdCarteraDetalle_Cob").val("");
    $("#txtIdCategoria_Cob").val("");
    $("#txtDesCategoria_Cob").val("");
    $("#txtNumRecDeu_Cob").val("");
    $("#txtCuoIniMin_Cob").val("");
    $("#txtNumCuoMax_Cob").val("");
}

function validadDatosCarteraDetalle(){
    var datosObligatorio = [
    {
        id:"#txtIdCarteraDetalle_Cob",
        descripcion:"ID_CARTERA_DETALLE"
    },
    {
        id:"#txtIdCategoria_Cob",
        descripcion:"ID_CATEGORIA"
    },
    
    {
        id:"#txtNumRecDeu_Cob",
        descripcion:"N&deg;_DE_RECIBOS_DEUDA"
    },

    {
        id:"#txtCuoIniMin_Cob",
        descripcion:"CUOTA_INICIAL_M&Iacute;NIMA"
    },

    {
        id:"#txtNumCuoMax_Cob",
        descripcion:"N&deg;_DE_CUOTAS_M&Aacute;XIMO"
    }   
    ];
    var mensaje = evaluarCamposVacios(datosObligatorio,null,false);
    if($.trim(mensaje).length!=0)
        $("#mensajeManCarDet_Cob").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
    else {
        //alert(insertarActualizar);
        var nroRecibosDeuda = parseInt($("#txtNumRecDeu_Cob").val());
        if(nroRecibosDeuda>= nroMinimoMesesCartera && nroRecibosDeuda <=nroMaximoMesesCartera){
            $("#dialog-guardarCarteraDetalle").dialog("open");
        }else{
            $("#txtNumRecDeu_Cob").focus();
            $("#mensajeManCarDet_Cob").html("<span class='lbFracaso'>N&Uacute;MERO DE RECIBOS DEUDA FUERA DE RANGO ["+nroMinimoMesesCartera+","+nroMaximoMesesCartera+"] </span>");    
        }
        
    }
}

function bajarPantalla(){
    var filas=(jQuery("#tablaCartera_Cob").jqGrid('getGridParam', 'reccount')==0)?1:jQuery("#tablaCartera_Cob").jqGrid('getGridParam', 'reccount');
    var pix=filas*60;
    $('html,body').animate({
        scrollTop:pix+'px'
    }, 100);
}