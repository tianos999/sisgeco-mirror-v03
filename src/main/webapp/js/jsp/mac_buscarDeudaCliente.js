var arrayComponentes_bdc_mac;
function inicializar_mac_buscarDeudaCliente(listaTipoDocSolicitante){
    $("#btnBuscarDeuCli_Mac").button();
    $("#btnRefrescarBusDeuCli_Mac").button();
    $("#btnBuscarAvanzadaCli_Mac").button();
    estilizaBoton("#btnBuscarDeuCli_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRefrescarBusDeuCli_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarAvanzadaCli_Mac", BTN.BUSCAR);
    saltoSiguiente("#txtDocBusDeuCli_Mac", "#btnBuscarDeuCli_Mac", 'doc');
    buscaEscogeCliente({
        input:'#txtDocBusDeuCli_Mac',
        btn:"#btnBuscarDeuCli_Mac",
        idTipoDoc:"#txtIdTipoDocBusDeuCli_Mac",
        descTipoDoc:"#txtDescTipoDocBusDeuCli_Mac"
    });
    cargaDataAutoComp(listaTipoDocSolicitante, "#txtIdTipoDocBusDeuCli_Mac", "#txtDescTipoDocBusDeuCli_Mac", "#txtDocBusDeuCli_Mac", 
        function(id){
            setMaxLengthToTextNumDoc("#txtIdTipoDocBusDeuCli_Mac", "#txtDocBusDeuCli_Mac");
            var longitud = $("#txtDocBusDeuCli_Mac").attr("maxlength");
            if($("#txtDocBusDeuCli_Mac").val().length >longitud){
                $("#txtDocBusDeuCli_Mac").val("");
            }
        },1, '3007');
        
    $("#btnBuscarDeuCli_Mac").click(function(){
        completaValores_bdc_mac([0,1]);
        $("#mensajeBDC_Mac").text("");
        var mensaje = evaluarCamposVacios(arrayComponentes_bdc_mac);
        if($.trim(mensaje).length!=0){ 
            $("#mensajeBDC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");        
        }else
        {   
            if(verificarDocBDC_Mac())buscarDeudasCliente_Mac();
        }
    });
    $("#btnBuscarAvanzadaCli_Mac").click(function () {
          var comp = {
            input:'#txtDocBusDeuCli_Mac',
            btn:"#btnBuscarDeuCli_Mac",
            idTipoDoc:"#txtIdTipoDocBusDeuCli_Mac",
            descTipoDoc:"#txtDescTipoDocBusDeuCli_Mac"
        };
        buscaEscogeCliente(comp);
    });
    $("#btnRefrescarBusDeuCli_Mac").click(function(){
        limpiarCampos();
    });
}

function verificarDocBDC_Mac(){
    console.log('aqui');
    var longitud = $("#txtDocBusDeuCli_Mac").attr("maxlength");
    var idTipoDocumento=$("#txtIdTipoDocBusDeuCli_Mac").val();
    if(idTipoDocumento!='9'){
         if($("#txtDocBusDeuCli_Mac").val().length !=longitud){
            $("#mensajeBDC_Mac").html("<span class='lbFracaso'>DOCUMENTO INV&Aacute;LIDO, DEBE TENER "+longitud+" D&Iacute;GITOS</span>");
            $("#txtDocBusDeuCli_Mac").focus();
            return false;
        }   
    }    
    return true;   
}

function after_ready_mac_buscarDeudaCliente(){
    crearTablaBDC_Mac('');
    $("#txtIdTipoDocBusDeuCli_Mac").focus();
}

function crearTablaBDC_Mac(data){
    $("#tablaBDC_Mac").html("<table id='listBDC_Mac' class='w100'></table><div id='plistBDC_Mac' class='w100'></div>");    
    $("#listBDC_Mac").jqGrid({
        data:data,
        datatype: "local",
        caption:'Deuda Cliente',
        height: 'auto',
        width:650,
        rowNum: 15,
        rowList: [5,10,15,20],
        viewrecords: true,
        view:true,
        colNames:['Suministro','Usuario', 'Direccion','Cod. Catastral','Deuda'],
        colModel:[                            
        {
            name:'numInscripcion',
            index:'numInscripcion',
            sorttype:"int",
            width:2,
            align:'center'
        },
        {
            name:'nombreCliente',
            index:'nombreCliente',
            width:7,
            align:'center'
        },
        {
            name:'direccionPredio',
            index:'direccionPredio',
            width:7
        },
        {
            name:'codCatastral',
            index:'codCatastral',
            width:3,
            align:'center'
        },
        {
            name:'montoDeuda',
            index:'montoDeuda',
            width:3,
            align:'center'
        }
        ],
        sortname:'numInscripcion',
        sortorder:'asc',
        hidegrid: false,
        pager: "#plistBDC_Mac"
    }).navGrid("#plistBDC_Mac",{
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
    $.addBtnImprimir("#listBDC_Mac");
}

function buscarDeudasCliente_Mac(){
    
    //var exito=false;
    ajaxGeneral("BuscarDeudasCliente.htm", {
        idCliente:$("#txtDocBusDeuCli_Mac").val(),
        tipoDocumento:$("#txtIdTipoDocBusDeuCli_Mac").val()
    }, 
    function(){
        $("#btnBuscarDeuCli_Mac").attr("disabled",true);
        $("#btnRefrescarBusDeuCli_Mac").attr("disabled",true);
        $("#mensajeBDC_Mac").html("<span class='lbinfo'>BUSCANDO CLIENTE...</span>");
        $("#listBDC_Mac").clearGridData();
    }, 
    function(datar){
        var suma=0;
        ejecutarSuccessDefault(datar, 
            function(mensaje, datat){
                //alert("exito");
                $("#mensajeBDC_Mac").html("<span class='lbinfo'>"+mensaje+"</span>");
                var mydata= JSON.parse(datat);
                            for (var i in mydata) {
                                mydata[i].numInscripcion=mydata[i].num_inscripcion;
                                mydata[i].nombreCliente=mydata[i].nombre_cliente;
                                mydata[i].direccionPredio=mydata[i].direccion_predio;
                                mydata[i].codCatastral=mydata[i].cod_catastral;
                                mydata[i].montoDeuda=mydata[i].monto_deuda; 
                                suma=suma+mydata[i].monto_deuda;
                            }
                $("#txtTotal").val(suma);            
              //  jQuery("#listBDC_Mac").jqGrid('addRowData',0,mydata);
                //$("#listBDC_Mac").addRowData(0,mydata,"first");
                $("#listBDC_Mac").jqGrid('setGridParam',{
                    data: mydata
                });
                $("#listBDC_Mac").trigger('reloadGrid');
            }, 
            function(mensaje){
                $("#mensajeBDC_Mac").html("<span class='lbinfo'>"+mensaje+"</span>");
            }, 
            function(mensaje){
                $("#mensajeBDC_Mac").html(mensaje);
            }, true
            );
    }, 
    function(a,b,errorThrow){
        $("#mensajeBDC_Mac").html(errorThrow);
    }, 
    function(){
        $("#btnBuscarDeuCli_Mac").attr("disabled",false);
        $("#btnRefrescarBusDeuCli_Mac").attr("disabled",false);
    }
    );
}

function limpiarCampos(){
    $("#txtIdTipoDocBusDeuCli_Mac").val("");
    $("#txtDescTipoDocBusDeuCli_Mac").val("");
    $("#txtDocBusDeuCli_Mac").val("");
    $("#mensajeBDC_Mac").html("");
    $("#txtIdTipoDocBusDeuCli_Mac").focus();
}   

function completaValores_bdc_mac(arrComponentes){
    arrayComponentes_bdc_mac=[];
    for(var i in arrComponentes){
        switch(arrComponentes[i]){
            case 0:
                arrayComponentes_bdc_mac=arrayComponentes_bdc_mac.concat([{
                    "id":"#txtIdTipoDocBusDeuCli_Mac",
                    "descripcion":"TIPO_DOCUMENTO"
                }]);
                break;
            case 1:
                arrayComponentes_bdc_mac=arrayComponentes_bdc_mac.concat([{
                    "id":"#txtDocBusDeuCli_Mac",
                    "descripcion":"NUM_DOCUMENTO"
                }]);
                break;
        }
    }
    
}


