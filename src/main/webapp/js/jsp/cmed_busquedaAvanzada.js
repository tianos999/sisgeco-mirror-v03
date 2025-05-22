function inicia_cmed_busquedaAvanzada(){
    $("#btnBuscarBA").button();
    $("#btnRegresarBA").button();
    estilizaBoton("#btnBuscarBA", BTN.BUSCAR);
    estilizaBoton("#btnRegresarBA",BTN.ATRAS_REGRESAR);
    saltoSiguiente("#txtCodMedidorBA", "#btnBuscarBA");
        
    $("#btnRegresarBA").click(function(){
        cargaDinamicoComercial($('#idFlujoBA_Cmed').val(), "accionAtras", "#administrarMedidorPadre", {});        
    });
    
    var exito = false;
    $("#btnBuscarBA").click(function(){
        var codMedidor = $("#txtCodMedidorBA").val();
        if(codMedidor.length<4){            
            $("#mensaBA_CMED").html("<span class='lbFracaso'>"+mensaBAmin+"</span>");
            $("#txtCodMedidorBA").focus();              
            return;
        }else{            
            ajaxGeneral("busqAvanzada.htm", {
                medi:codMedidor
            }, 
            function(){
                $("#btnBuscarBA").button("option","disabled", true);
                cargaTablaBACMED([]);
                setMensaje("#mensaBA_CMED","BUSCANDO...",1);                            
            },
            function(datare){
                ejecutarSuccessDefault(datare, 
                    function(mensaje, datar){
                        var data = JSON.parse(datar);
                        cargaTablaBACMED(data); 
                        exito = true;
                        $("#mensaBA_CMED").html(mensaje);
                    }, function(fracaso){                            
                        $("#mensaBA_CMED").html(fracaso);
                    },function(errorExcepcion){
                        $("#mensaBA_CMED").html(errorExcepcion);
                    }
                    );                    
            },
            function(jqXHR, textStatus, errorThrown){
                $("#mensaBA_CMED").html("<span class='lbExcpErr'>"+errorThrown+"</span>");
            },
            function(){
                $("#btnBuscarBA").button("option","disabled", false);
                if(exito===true){
                    $("#btnBuscarBA").blur();
                }else{
                    $("#txtCodMedidorBA").focus();
                }
            }
            );
        }
    });
    
    $("#mensaBA_CMED").html("<span class='lbinfo'>"+mensaBAmin+"</span>");
    creaTablaBACMED();
    $("#administrarMedidorPadre_busqavan").show();
}
function creaTablaBACMED(){
    $("#tablaBusquedaAvanzada").html("<table id='listBusqAvanzada'></table><div id='plistBusqAvanzada'></div>");
    jQuery("#listBusqAvanzada").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        rowNum: 10,
        rowList: [10,15,20],
        colNames:['MEDIDOR','PROV', 'DIST','N&deg; INSC.','NOMBRE','FECHA INST','FECHA REGIST.','OPERADOR'],
        colModel:[
        {
            name:'medidor',
            index:'medidor',
            width:90,
            align:'center'
        },

        {
            name:'Provincia',
            index:'Provincia',
            width:30,
            align:'center'
        },

        {
            name:'Distrito',
            index:'Distrito',
            width:30,
            align:'center'
        },

        {
            name:'numInscri',
            index:'numInscri',
            width:100,
            sorttype:"int",
            align:'center'
        },

        {
            name:'nombre',  
            index:'nombre', 
            width:200,
            align:'left'
        },

        {
            name:'fechaInst',
            index:'fechaInst',
            width:83,
            align:'center'
        },

        {
            name:'fechaReg',
            index:'fechaReg',
            width:83,
            align:'center'
        },

        {
            name:'operador',
            index:'operador',
            width:80,
            align:'center'
        }
        ],
        pager: "#plistBusqAvanzada",
        viewrecords: true,
        sortname: 'medidor',
        groupingView : {
            groupField : ['medidor']
        },
        caption: "LISTA DE MEDIDORES"
    });  
    $.addBtnImprimir("#listBusqAvanzada");
}
    
function cargaTablaBACMED(data){
    var idf = $('#idFlujoBA_Cmed').val();
    for(var i in data){
        data[i].medidor="<input type='button' class='btnTr' onclick='cargaDinamicoComercial(\u0022"+idf+"\u0022,\u0022accionCargaMedidor\u0022,\u0022#administrarMedidorPadre\u0022, { id: \u0022"+data[i].medidor+"\u0022 })' value='"+data[i].medidor+"'>";
    }
    $("#listBusqAvanzada").clearGridData();
    $("#listBusqAvanzada").jqGrid('setGridParam',{
        data: data
    });
    $("#listBusqAvanzada").trigger('reloadGrid');
}