function inicializar_rec_mantenimientoCars(){
    crearComponentesMC_Rec();
    asignarEventosMC_Rec();
    iniciarMC_Rec();
}

function crearComponentesMC_Rec(){
    crearTablaCarsMC_Rec();
    $("#btnNuevoMC_Rec").button();
    estilizaBoton("#btnNuevoMC_Rec", BTN.NUEVO);
}

function asignarEventosMC_Rec(){    
    $("#btnNuevoMC_Rec").click(function(){
        cargaDinamicoComercial($("#idFlujoMC_Rec").val(),"nuevo", $("#divPadreMantCars_Rec"), { });
    });
}
    
function iniciarMC_Rec(){
    llenarTablaCarsMC_Rec();
}

function cargarDetalleMC_Rec(idCorrCars){
    cargaDinamicoComercial($("#idFlujoMC_Rec").val(),"editar", $("#divPadreMantCars_Rec"), {
        idCorrCars: idCorrCars
    });
}

function crearTablaCarsMC_Rec(){
    $("#listCarsMC_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 550,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['idCorrCars','Id', 'Nombre', 'Oficina Recaudaci\xF3n', 'Habilitado'],
        colModel: [
            {
                name: 'idCorrCars',
                index: 'idCorrCars',                
                hidden: true,
                key: true
            },
            {
                name: 'btnIdCorrCars',
                index: 'btnIdCorrCars',
                width: 1,
                align: 'center'
            },
            {
                name: 'nombre',
                index: 'nombre',
                width: 5,
                align: 'left'
            },
            {
                name: 'descOficina',
                index: 'descOficina',
                width: 5,
                align: 'center'
            },
            {
                name: 'habilitado',
                index: 'habilitado',
                width: 2,
                align: 'center',
                key: true
            }
        ],
        pager: "#pListCarsMC_Rec",
        viewrecords: true,
        hidegrid: false,
        caption: "LISTA DE CARS"
    });
    $.addFuncBuscar("#listCarsMC_Rec");
}

function llenarTablaCarsMC_Rec(){
    var lista = listasTO.cars;    
    if(lista !== null && lista !== undefined && lista.length > 0){
        setListaCarsMC_Rec(lista);
        $("#listCarsMC_Rec").jqGrid('setGridParam',{
            data: lista
        });
        $("#listCarsMC_Rec").trigger('reloadGrid');
    }
}

function setListaCarsMC_Rec(lista){
    for(var i in lista){
        lista[i].btnIdCorrCars = "<input type='button' class=btnTr name='btn"+lista[i].idCorrCars+"MC_Rec' id='btn"+lista[i].idCorrCars+"MC_Rec' value='"+lista[i].idCorrCars+"' onclick=cargarDetalleMC_Rec("+lista[i].idCorrCars+"); />";
    }
}