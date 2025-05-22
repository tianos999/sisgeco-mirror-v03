function inicializar_rec_registrarVoucherInicial() {
    crearComponentesRVI_Rec();
    asignarEventosRVI_Rec();
    iniciarRVI_Rec();
}

function crearComponentesRVI_Rec() {
    $("#btnBuscarRVI_Rec").button();
    estilizaBoton("#btnBuscarRVI_Rec", BTN.BUSCAR);
    $("#txtFecRecaudacionRVI_Rec").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFecRecaudacionRVI_Rec").mask("99/99/9999");
    crearTablaDepositosRVI_Rec();
}

function asignarEventosRVI_Rec() {
    saltoSiguiente("#txtFecRecaudacionRVI_Rec", "#btnBuscarRVI_Rec");
    $("#btnBuscarRVI_Rec").click(function () {
        if (!hayCamposVaciosBusqRVI_Rec()) {
            buscarDepositosRegVouchersRVI_Rec();
        }
    });
}

function iniciarRVI_Rec() {
    verificarUsuarioEsSupervisorRVI_Rec();    
}

function verificarUsuarioEsSupervisorRVI_Rec() {
    if (isUsuarioSupervisor !== 'true') {
        setMensaje("#mensajeRVI_Rec", isUsuarioSupervisor, MSG.FRACASO);
        habilitarCompBusqRVI_Rec(false);        
    }else{
        buscarDepositosAutomaticoRVI_Rec();        
    }
}

function crearTablaDepositosRVI_Rec() {
    $("#tbListDepositosRVI_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 680,
        rowNum: 20,
        rowList: [20, 30],
        colNames: ['Id','Ticket Dep\xF3s.', 'Id Cheque', 'Cod. Cheque', 'Oficina/CARS', 'Tipo Pago', 'Monto'],
        colModel: [
            {name: 'id',index: 'id',hidden: true, key:true},
            {name: 'idCorrTicket', index: 'idCorrTicket', width: 2, align: 'center', classes: 'btnTr'},
            {name: 'idCorrCheque', index: 'idCorrCheque', hidden: true},
            {name: 'codigoCheque', index: 'codigoCheque', width: 2, align: 'center'},
            {name: 'descOficinaCars', index: 'descOficinaCars', width: 4, align: 'left'},
            {name: 'descTipoPago', index: 'descTipoPago', width: 4, align: 'center'},
            {name: 'monto', index: 'monto', width: 2, align: 'right'}
        ],
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            cargarFormularioRegVouchersRVI_Rec(rowid, iCol, cellcontent);
        },
        pager: "#pTbListDepositosRVI_Rec",
        viewrecords: true,
        hidegrid: false,
        caption: "LISTA DE DEP&Oacute;SITOS"
    });
}

function hayCamposVaciosBusqRVI_Rec(){    
    var fecRecaudacion = $("#txtFecRecaudacionRVI_Rec").val();
    if(!isNotVacio(fecRecaudacion)){
        setMensaje("#mensajeRVI_Rec","DEBE INDICAR LA FECHA DE RECAUDACI\xD3N PARA OBTENER LOS DEP\xD3SITOS", MSG.FRACASO);
        $("#txtFecRecaudacionRVI_Rec").focus();
        return true;
    }
    return false;
}

function buscarDepositosRegVouchersRVI_Rec(){
    var fecRecaudacion = $("#txtFecRecaudacionRVI_Rec").val();
    var exito = false;
    ajaxGeneral("obtenerDepositosARegistrarVouchers.htm", {
        fecRecaudacion: fecRecaudacion
    },
    function() {
        setMensaje("#mensajeRVI_Rec", "OBTENIENDO LISTA DE DEP\xD3SITOS... ESPERE POR FAVOR", MSG.INFO);
        habilitarCompBusqRVI_Rec(false);
        $("#tbListDepositosRVI_Rec").clearGridData();
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    var datar = JSON.parse(data);                    
                    setMensaje("#mensajeRVI_Rec", mensaje, MSG.INFO2);
                    llenarTablaDepositosRVI_Rec(fecRecaudacion, datar);
                    exito = true;
                }, function(mensaje) {
                    setMensaje("#mensajeRVI_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeRVI_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        habilitarCompBusqRVI_Rec(true);
        if(!exito){
            $("#txtFecRecaudacionRVI_Rec").focus();
        }
    });
}

function habilitarCompBusqRVI_Rec(modo){
    adcoui("#btnBuscarRVI_Rec", modo);
    adco("#txtFecRecaudacionRVI_Rec", modo);
}

function llenarTablaDepositosRVI_Rec(fecRecaudacion, lista){        
    if(lista !== null && lista !== undefined && lista.length > 0){
        setListaDepositosRVI_Rec(lista);
        $("#tbListDepositosRVI_Rec").jqGrid('setGridParam',{
            data: lista
        });
        $("#tbListDepositosRVI_Rec").trigger('reloadGrid');
    }else{
        setMensaje("#mensajeRVI_Rec", "NO EXISTEN DEP\xD3SITOS REMITIDOS PARA REGISTRAR VOUCHERS EN EL D\xCDA "+fecRecaudacion, MSG.FRACASO);
        $("#txtFecRecaudacionRVI_Rec").focus();
    }
}

function setListaDepositosRVI_Rec(lista){
    for(var i in lista){
        lista[i].id = i;
        lista[i].monto = lista[i].monto.toFixed(2);
    }
}

function cargarFormularioRegVouchersRVI_Rec(rowid, iCol, content){
    if(iCol === 1){
        var deposito = $("#tbListDepositosRVI_Rec").getRowData(rowid);
        var fecRecaudacion = $("#txtFecRecaudacionRVI_Rec").val();
        cargaDinamicoComercial($("#idFlujoRVI_Rec").val(),"registrar", "#divRegVouchersIniRVI_Rec", {
            idCorrTicket: content,
            idCorrCheque: deposito.idCorrCheque,
            codigoCheque: deposito.codigoCheque,
            montoTicket: deposito.monto,
            fecRecaudacion: fecRecaudacion
        });
    }
}

function buscarDepositosAutomaticoRVI_Rec(){
    var fecRecaudacion = $("#txtFecRecaudacionRVI_Rec").val();
    if(isNotVacio(fecRecaudacion)){        
        $("#btnBuscarRVI_Rec").click();
    }else{
        $("#txtFecRecaudacionRVI_Rec").focus();
    }
}