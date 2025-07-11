function inicializar_cat_mantenimientoCliente(listaTipoDocumentoCliente){
    $("#btnNuevoMC_Cat").button();
    estilizaBoton("#btnNuevoMC_Cat", BTN.NUEVO);
    $("#btnBuscarMC_Cat").button();
    estilizaBoton("#btnBuscarMC_Cat", BTN.BUSCAR);
    saltoSiguiente("#txtClienteMC_Cat","#btnBuscarMC_Cat");
    
    $("#rdoDocMC_Cat").click(function(){        
        $("#txtClienteMC_Cat").val("");
        $("#txtIdTipoDocMC_Cat").show();
        $("#txtDescTipoDocMC_Cat").show();
        $("#txtClienteMC_Cat").attr("size",25);
        $("#txtClienteMC_Cat").addClass("tdCent");
        $("#txtClienteMC_Cat").attr("placeholder","N\xB0 DOCUMENTO");
        $("#txtIdTipoDocMC_Cat").focus();
    });
    $("#rdoNombreMC_Cat").click(function(){
        $("#txtClienteMC_Cat").val("");
        $("#txtClienteMC_Cat").focus();
        $("#txtIdTipoDocMC_Cat").hide();
        $("#txtDescTipoDocMC_Cat").hide();
        $("#txtClienteMC_Cat").attr("size",40);
        $("#txtClienteMC_Cat").attr("maxlength",null);
        $("#txtClienteMC_Cat").attr("placeholder","");
        $("#txtClienteMC_Cat").removeClass("tdCent");
    });
    
    cargaDataAutoComp(listaTipoDocumentoCliente, "#txtIdTipoDocMC_Cat", "#txtDescTipoDocMC_Cat", "#txtClienteMC_Cat", function(){
        setMaxLengthToTextNumDoc("#txtIdTipoDocMC_Cat", "#txtClienteMC_Cat");
    }, null, "3007");
    
    $("#btnBuscarMC_Cat").click(function(){
        var campos=[],mensaje="";
        if($("#rdoDocMC_Cat").is(":checked")){
            campos.push({
                id:"#txtIdTipoDocMC_Cat",
                descripcion:"TIPO_DOCUMENTO"
            },{
                id:"#txtClienteMC_Cat",
                descripcion:"NUMERO_DOCUMENTO"
            });
        }else if($("#rdoNombreMC_Cat").is(":checked")){
            campos.push({
                id:"#txtClienteMC_Cat",
                descripcion:"NOMBRE_CLIENTE"
            });
        }
        mensaje=evaluarCamposVacios(campos);
        if($.trim(mensaje).length>0){
            setMensaje("#mensajeMC_Cat", "CAMPOS FALTANTES: "+mensaje, 3);
            return;
        }
        buscarClienteMC_Cat(listaTipoDocumentoCliente);
    });
    
    $("#btnNuevoMC_Cat").click(function(){        
        cargaDinamicoComercial($("#idFlujoMC_Cat").val(),"accionRegistrarCliente","#div_mantenimientoClienteCat");
    });
}
function buscarClienteMC_Cat(listaTipoDocumentoCliente){
    if($("#txtClienteMC_Cat").val().length >0){
        var parametros ={
            valor_cliente:$("#txtClienteMC_Cat").val(),
            tipoDoc_cliente:$("#txtIdTipoDocMC_Cat").val(),
            op_cliente:($("#rdoDocMC_Cat").is(":checked"))?'1':'2'
            };

        ajaxGeneral("buscarClientes.htm", parametros,
            function(){
                $("#btnBuscarMC_Cat").button("option","disabled",true); 
                $("#btnNuevoMC_Cat").button("option","disabled",true);
                $("#divTablaMC_Cat").html(ajaxloadingTabla);
                setMensaje("#mensajeMC_Cat","BUSCANDO...",1);                
            },
            function (datare){
                var arrayCliente =[];
                ejecutarSuccessDefault(datare,
                    function(mensaje,datare){
                        $("#mensajeMC_Cat").html(mensaje);
                        var datar=JSON.parse(datare);
                        for( var i =0; i< datar.length; i++){
                            arrayCliente[i]= {};
                            arrayCliente[i].idTipoDoc = datar[i].tbClientePK.idTipoDocumentoT;
                            arrayCliente[i].idCliente = datar[i].tbClientePK.idCliente;
                            arrayCliente[i].nombre = datar[i].nombreCliente;
                            arrayCliente[i].apPaterno = datar[i].apellidoPaterno;
                            arrayCliente[i].apMaterno = datar[i].apellidoMaterno;
                            arrayCliente[i].direccion = datar[i].direccion;
                            arrayCliente[i].idProvincia  = datar[i].idProvincia;
                            arrayCliente[i].idDistrito = datar[i].idDistrito;
                            arrayCliente[i].provincia=datar[i].to_ClienteDireccion.descProvincia;
                            arrayCliente[i].distrito=datar[i].to_ClienteDireccion.descDistrito;
                        }               
                    },
                    function(mensaje){
                        $("#mensajeMC_Cat").html(mensaje);
                    },
                    function(mensaje){
                        $("#mensajeMC_Cat").html(mensaje);
                    });    
                cargaTablaClientesMC_Cat(arrayCliente,listaTipoDocumentoCliente);
            }, 
            function (){ 
                $("#mensajeMC_Cat").html("<span class='lbFracaso'>...Ocurrio algun error en la Transferencia !</span>"); 
            },

            function (){  
                $("#btnNuevoMC_Cat").button("option","disabled",false);
                $("#btnBuscarMC_Cat").button("option","disabled",false); 
                $("#txtClienteMC_Cat").focus();
            }); 
    }
}

function cargaTablaClientesMC_Cat(datar,listaTipoDocumentoCliente){    
    for(var i in datar){
        datar[i].idCliente="<input type='button' id='btn_tbm_MM'"+i+" class='btnTr' onclick='cargarMantenimientoClienteDetalle(\u0022"+datar[i].idCliente +"\u0022,\u0022"+ datar[i].idTipoDoc+"\u0022 )'  value='"+datar[i].idCliente+"'  >";
        datar[i].idTipoDoc= (getItemFromLisObjtWithID(listaTipoDocumentoCliente,datar[i].idTipoDoc) == null)?"":getItemFromLisObjtWithID(listaTipoDocumentoCliente,datar[i].idTipoDoc).descripcion;
    }
    $("#divTablaMC_Cat").html("<table id='listaClienteMC_Cat'></table><div id='plistaClienteMC_Cat'></div>");
    jQuery("#listaClienteMC_Cat").jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        rowNum: 15,
        rowList: [15],
        width: 710,
        colNames:['NUM.DOC','TIPO DOC','NOMBRE','AP.PATERNO','AP.MATERNO','DIRECCI&Oacute;N', 'PROVINCIA','DISTRITO'],
        colModel:[
        {
            name:'idCliente',
            index:'idCliente', 
            align:'center', 
            width:2
        },

        {
            name:'idTipoDoc',
            index:'idTipoDoc', 
            align:'center',
            width:1
        },

        {
            name:'nombre',
            index:'nombre', 
            width:3
        },

        {
            name:'apPaterno',
            index:'apPaterno', 
            width:3
        },

        {
            name:'apMaterno',
            index:'apMaterno', 
            width:3
        },

        {
            name:'direccion',
            index:'direccion', 
            width:5
        },

        {
            name:'provincia',
            index:'provincia', 
            width:2, 
            align:'center'
        },

        {
            name:'distrito',
            index:'distrito', 
            width:2 , 
            align:'center'
        }
        ],

        pager: "#plistaClienteMC_Cat",
        viewrecords: true,
        ignoreCase: true,
        sortname: 'idMarca',
        groupingView : {
            groupField : ['idMarca']
        },
        caption: "MANTENIMIENTO DE TABLA CLIENTE"
    });
    $.addBtnImprimir("#listaClienteMC_Cat");
}

function cargarMantenimientoClienteDetalle(idCliente, tipoDoc){
    var parametros= {
        idCliente : idCliente, 
        tipoDoc: tipoDoc
    };
    cargaDinamicoComercial($("#idFlujoMC_Cat").val(),"accionEditarCliente","#div_mantenimientoClienteCat",parametros);
}
function after_ready_cat_mantenimientoCliente(){
    cargaTablaClientesMC_Cat("",null);
    $("#txtIdTipoDocMC_Cat").focus();
}