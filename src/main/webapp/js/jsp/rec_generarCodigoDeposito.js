function inicializar_rec_generarCodigoDeposito(){
    crearComponentesGCD_Rec();
    asignarEventosGCD_Rec();    
    iniciarGCD_Rec();
}

function crearComponentesGCD_Rec(){
    $("#btnGuardarGCD_Rec").button();
    estilizaBoton("#btnGuardarGCD_Rec", BTN.GENERAR);    
    $("#btnRegresarGCD_Rec").button();
    estilizaBoton("#btnRegresarGCD_Rec", BTN.ATRAS_REGRESAR);    
    crearTablaOficinasCarsGCD_Rec();
    crearDialogMensajeConfirmacion( "#dialog-ConfirmaGenerarGCD_Rec" , null, function(){
        generarTicketDepositoGCD_Rec();
    }, 
    null, "\u00BFEST\xC1 SEGURO DE GENERAR TICKET DE DEP\xD3SITO COMERCIAL?");
    $("#txtFechaRecaudacionGCD_Rec").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaRecaudacionGCD_Rec").mask("99/99/9999");
}

function asignarEventosGCD_Rec(){
    $("#btnGuardarGCD_Rec").click(function () {
        if(!hayCamposVaciosGCD_Rec()){
            $("#dialog-ConfirmaGenerarGCD_Rec").dialog("open");
        }        
    });        
    $("#btnRegresarGCD_Rec").click(function () {
        cargaDinamicoComercial($("#idFlujoGCD_Rec").val(),"regresar", $("#divGenerarCodDepositoGCD_Rec"), { });
    });
    $("#chkGenerarTodosGCD_Rec").click(function(){
        marcarTodasOficinasCarsGCD_Rec($(this).is(":checked"));
    });
}

function iniciarGCD_Rec(){
    llenarTablaOficinasCarsGCD_Rec();
    $("#txtFechaRecaudacionGCD_Rec").focus();
}

function crearTablaOficinasCarsGCD_Rec(){
    var lastSel;
    $("#listOficinasCarsGCD_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 500,
        rowNum: 1000,
        colNames: ['Id','Oficina / CARS', 'Cantidad', '\xBFGenerar\x3F', 'Es Cars'],
        colModel: [
            {
                name: 'idOficinaCars',
                index: 'idOficinaCars',
                width: 2,
                align: 'center',
                key: true
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 5,
                align: 'left'
            },
            {
                name: 'cantidad',
                index: 'cantidad',
                width: 2,
                align: 'center'
            },
            {
                name: 'flagGenerar',
                index: 'flagGenerar',
                width: 2,
                align: 'center',
                editable: true, 
                edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [
                            {
                                type: 'click',
                                fn: function(e) {
                                    $("#listOficinasCarsGCD_Rec").saveRow(lastSel,true,'clientArray');
                                    if (!$(e.target).is(':checked')) {
                                        mdchChkMarcarTodasOficinasCarsGCD_Rec(false);
                                    } else {
                                        if (esUltimaOficinaCarsGCD_Rec())
                                            mdchChkMarcarTodasOficinasCarsGCD_Rec(true);
                                    }
                                }
                            },
                            {
                                type:'blur',
                                fn:function(e) {
                                    $("#listOficinasCarsGCD_Rec").saveRow(lastSel,true,'clientArray');
                                }
                            }]
                },
                search: false
            },
            {
                name: 'esCars',
                index: 'esCars',
                hidden: true
            }
        ],
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        onSelectRow: function (rowid, status, e) {
            $("#listOficinasCarsGCD_Rec").saveRow(lastSel,true,'clientArray');
            if(status){                
                $("#listOficinasCarsGCD_Rec").editRow(rowid, true);
            }                
            lastSel = rowid;            
        },
        caption: "LISTA DE OFICINAS Y/O CARS"
    });
}

function generarTicketDepositoGCD_Rec(){
    var fechaRecaudacion = $("#txtFechaRecaudacionGCD_Rec").val();
    var lOficinasCars = getOficinasCarsEnviarGCD_Rec();
    var exito = false;
    ajaxGeneral("generarTicketDeposito.htm", {
        fechaRecaudacion: fechaRecaudacion,
        lOficinasCars: lOficinasCars
    }, function () {
        setMensaje("#mensajeGCD_Rec","GENERANDO TICKETS DE DEP\xD3SITO. ESPERE POR FAVOR...", MSG.INFO);
        adcoui("#btnGuardarGCD_Rec", false);
        adcoui("#btnRegresarGCD_Rec", false);
    }, function (data) {
        ejecutarSuccessDefault(data, function(mensaje, datar){
                exito = true;
                setMensaje("#mensajeGCD_Rec", mensaje, MSG.INFO2);
                setTimeout(function(){
                    $("#btnRegresarGCD_Rec").click();
                }, T_NORMAL);
            }, function(mensaje){
                setMensaje("#mensajeGCD_Rec", mensaje, MSG.FRACASO);
            }, function(mensaje){
                setMensaje("#mensajeGCD_Rec", mensaje, MSG.EXCEPTION);
            });
    }, null,
    function () {
        adcoui("#btnGuardarGCD_Rec", !exito);
        adcoui("#btnRegresarGCD_Rec", exito);
    });
}

function hayCamposVaciosGCD_Rec(){
    var componentes = [{
        id:"#txtFechaRecaudacionGCD_Rec",
        descripcion:"FECHA_RECAUDACI\xD3N"
    }];
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeGCD_Rec","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    /*VERIFICAR LA TABLA DE OFICINAS Y/O CARS*/
    if(!existenOficinasCarsMarcadasGCD_Rec()){
        setMensaje("#mensajeGCD_Rec","DEBE MARCAR AL MENOS UNA OFICINA O CARS, PARA GENERA TICKET DE DEP\xD3SITO",MSG.FRACASO);
        return true;
    }
    return false;
}

function existenOficinasCarsMarcadasGCD_Rec(){
    var lista = $("#listOficinasCarsGCD_Rec").getGridParam('data');
    for(var i in lista){
        if(lista[i].flagGenerar === 'SI')return true;
    }
    return false;
}

function llenarTablaOficinasCarsGCD_Rec(){
    var lista = listasTO.oficinasCars;    
    if(lista !== null && lista !== undefined && lista.length > 0){
        setListaOficinasCarsGCD_Rec(lista);
        $("#listOficinasCarsGCD_Rec").jqGrid('setGridParam',{
            data: lista
        });
        $("#listOficinasCarsGCD_Rec").trigger('reloadGrid');
    }
}

function setListaOficinasCarsGCD_Rec(lista){
    for(var i in lista){
        lista[i].flagGenerar = 'SI';
        lista[i].cantidad = '<input id="txtCantidad'+i+'GCD_Rec" type="number" onkeydown="return permiteOnkeyDown(event, \'num\');" class="tdCent w50" min="1" value="1" />';
    }
}

function marcarTodasOficinasCarsGCD_Rec(modo) {
    var lista = $("#listOficinasCarsGCD_Rec").getGridParam('data');
    if (modo) {
        for (var i in lista) {
            lista[i].flagGenerar = 'SI';
        }
        $("#listOficinasCarsGCD_Rec #last").click();
    } else {
        for (var j in lista) {
            lista[j].flagGenerar = 'NO';
        }
        $("#listOficinasCarsGCD_Rec #first").click();
    }
    $("#listOficinasCarsGCD_Rec").trigger('reloadGrid');
}

function mdchChkMarcarTodasOficinasCarsGCD_Rec(op) {
    mdch("#chkGenerarTodosGCD_Rec", op);
}

function esUltimaOficinaCarsGCD_Rec() {
    var lista = $("#listOficinasCarsGCD_Rec").getGridParam('data');
    var cantSeleccionados = 0;
    for (var i in lista) {
        if (lista[i].flagGenerar.toString() === 'SI')
            cantSeleccionados++;
    }
    return cantSeleccionados === lista.length;
}

function getOficinasCarsEnviarGCD_Rec(){
    var lista = $("#listOficinasCarsGCD_Rec").getGridParam('data');
    var listaTO = [];
    for(var i in lista){
        var cant = Number($("#"+$(lista[i].cantidad)[0].id).val());
        if(lista[i].flagGenerar === 'SI' && cant > 0){
            listaTO.push({
               idOficinaCars: lista[i].idOficinaCars,
               esCars: lista[i].esCars,
               cantidad: cant
            });
        }
    }
    return JSON.stringify(listaTO);
}