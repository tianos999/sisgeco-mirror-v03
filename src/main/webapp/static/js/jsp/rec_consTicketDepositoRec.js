function inicializar_rec_consTicketDepositoRecaudador(){
    crearComponentesCTDR_Rec();
    asignarEventosCTDR_Rec();
    iniciarCTDR_Rec();
}

function crearComponentesCTDR_Rec(){
    $("#btnBuscarCTDR_Rec").button();
    estilizaBoton("#btnBuscarCTDR_Rec", BTN.BUSCAR); 
    cargaDataAutoComp(listasTO.oficinas, "#txtIdOficinaCTDR_Rec", "#txtDescOficinaCTDR_Rec", "#txtIdCarsCTDR_Rec", function(idCorrOficina){
        obtenerCarsPorOficina(idCorrOficina, "#txtIdCarsCTDR_Rec", "#txtDescCarsCTDR_Rec", "#txtFechaRecaudacionCTDR_Rec");  
    }, 2, null, function(){
        getListaOficinasRecaudacionHabilitadas("#txtIdOficinaCTDR_Rec", "#txtDescOficinaCTDR_Rec", "#txtIdCarsCTDR_Rec", false, function (idCorrOficina) {
            obtenerCarsPorOficina(idCorrOficina, "#txtIdCarsCTDR_Rec", "#txtDescCarsCTDR_Rec", "#txtFechaRecaudacionCTDR_Rec");
        });
    });
    $("#txtFechaRecaudacionCTDR_Rec").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaRecaudacionCTDR_Rec").mask("99/99/9999");
    crearTablaDepositoCTDR_Rec();
}

function asignarEventosCTDR_Rec(){
    saltoSiguiente("#txtFechaRecaudacionCTDR_Rec", "#btnBuscarCTDR_Rec");
    $("#btnBuscarCTDR_Rec").click(function(){
        buscarTicketsDepositosCTDR_Rec();
    });
}

function iniciarCTDR_Rec(){
    $("#txtIdOficinaCTDR_Rec").focus();
}

function buscarTicketsDepositosCTDR_Rec(){
    if(!hayCamposBusquedaVaciosCTDR_Rec()){
        var idCorrOficina = $("#txtIdOficinaCTDR_Rec").val();
        var idCorrCars = $("#txtIdCarsCTDR_Rec").val();
        var fechaRecaudacion = $("#txtFechaRecaudacionCTDR_Rec").val();
        ajaxGeneral("buscarTicketsDepositosParaRecaudador.htm", {
            idCorrOficina: idCorrOficina,
            idCorrCars: idCorrCars,
            fechaRecaudacion: fechaRecaudacion
        }, function () {
            setMensaje("#mensajeCTDR_Rec","BUSCANDO TICKETS DE DEP\xD3SITOS. ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarCTDR_Rec", false);
            $("#listDepositosCTDR_Rec").clearGridData();
        }, function (data) {
            ejecutarSuccessDefault(data, function(mensaje, datar){
                    setMensaje("#mensajeCTDR_Rec", mensaje, MSG.INFO2);
                    var data = JSON.parse(datar);
                    llenarTablaDepositosCTDR_Rec(data);
                }, function(mensaje){
                    setMensaje("#mensajeCTDR_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje){
                    setMensaje("#mensajeCTDR_Rec", mensaje, MSG.EXCEPTION);
                });
        }, null,
        function () {
            adcoui("#btnBuscarCTDR_Rec", true);
        });
    }
}

function hayCamposBusquedaVaciosCTDR_Rec(){
    var compBusqCTDR_Rec = [
        {
            id: "#txtIdOficinaCTDR_Rec",
            descripcion: "OFICINA_RECAUDACI\xD3N"
        },
        {
            id: "#txtFechaRecaudacionCTDR_Rec",
            descripcion: "FECHA_RECAUDACI\xD3N"
        }
    ];
    var mensaje = evaluarCamposVacios(compBusqCTDR_Rec);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeCTDR_Rec","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    return false;
}

function crearTablaDepositoCTDR_Rec(){
    $("#listDepositosCTDR_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 620,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['Ticket', 'Fec. Recaudacion','Fec. Generac.', 'Id Usuario', 'Generado Por', 'Estado'],
        colModel: [
            {
                name: 'idCorrTicketDeposito',
                index: 'idCorrTicketDeposito',
                width: 60,
                align: 'center',
                key: true
            },
            {
                name: 'fechaRecaudacion',
                index: 'fechaRecaudacion',
                width: 80,
                align: 'center'
            },
            {
                name: 'fechaGeneracion',
                index: 'fechaGeneracion',
                width: 140,
                align: 'center'
            },
            {
                name: 'idUsuarioGeneracion',
                index: 'idUsuarioGeneracion',
                width: 60,
                align: 'center'
            },
            {
                name: 'usuarioGeneracion',
                index: 'usuarioGeneracion',
                width: 200,
                align: 'left'
            },
            {
                name: 'descEstado',
                index: 'descEstado',
                width: 80,
                align: 'center'
            }          
        ],
        pager: "#pListDepositosCTDR_Rec",
        viewrecords: true,
        hidegrid: false,
        sortname:'idCorrTicketDeposito',
        caption: "LISTA DE DEP&Oacute;SITOS"
    });
}

function llenarTablaDepositosCTDR_Rec(data){
    $("#listDepositosCTDR_Rec").jqGrid('setGridParam',{
        data: data
    });
    $("#listDepositosCTDR_Rec").trigger('reloadGrid');
}