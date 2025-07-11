var idTipoConsumoAUU_Cat;
function inicializar_cat_adminUnidadUso(){
    $("#btnNuevoAUU_Cat").button();
    estilizaBoton("#btnNuevoAUU_Cat", BTN.NUEVO);
    $("#btnBuscarAUU_Cat").button();
    estilizaBoton("#btnBuscarAUU_Cat", BTN.BUSCAR);
    saltoSiguiente("#txtNumInscripcionBusquedaAUU_Cat", "#btnBuscarAUU_Cat", 'num');
    buscaEscogeSuministro({
        input:'#txtNumInscripcionBusquedaAUU_Cat',
        btn:'#btnBuscarAUU_Cat'
    });
    $("#btnBuscarAUU_Cat").click(function(){
        if($.trim($("#txtNumInscripcionBusquedaAUU_Cat").val()).length==0){
            $("#mensajeAUU_Cat").html("<span class='lbFracaso'>INGRESE EL N&Uacute;MERO DE INSCRIPICI&Oacute;N</span>");
            $("#txtNumInscripcionBusquedaAUU_Cat").focus();
            return;
        }
        
        cargaUnidadesUsoAUU_Cat($("#txtNumInscripcionBusquedaAUU_Cat").val());                
    });
}
function cargaUnidadesUsoAUU_Cat(numInscripcion){    
    ajaxGeneral("mostrarUnidadesUso.htm", {
        numInscri:numInscripcion
    }, 
    function(){
        bloqueaContenedor("#miDivUnidadUso");
        $(".rstAdminUU_Cat").each(function(){
            $(this).val("");
        });
        $("#listUnidadesUsoAUU_Cat").clearGridData();
        $("#listUnidadesUsoAUU_Cat").trigger('reloadGrid');
        setMensaje("#mensajeAUU_Cat","BUSCANDO...",1);
        adcoui("#btnBuscarAUU_Cat", false);
        adcoui("#btnNuevoAUU_Cat", false);            
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(msg,dat){
                setMensaje("#mensajeAUU_Cat", msg, 0);
                var datar=JSON.parse(dat);
                var header =datar.suministroHeader;     
                $("#txtNumInscripcionAUU_Cat").val(header.numInscripcion);
                $("#txtNombreAUU_Cat").val(header.dni_cliente+" - "+header.nombreCliente);
                $("#txtDirAUU_Cat").val(header.direccionPredio);
                $("#txtCodCatAUU_Cat").val(header.codCatastral); 
                $("#txtTipoSuministroAUU_Cat").val(header.idTipoSuministro);
                var listaUnid =datar.data;                    
                if(listaUnid!=null){                         
                    $("#txtcant_AUUD_Cat").val(listaUnid.length);                    
                    for(var i in listaUnid){
                        listaUnid[i].num_unidad="<input type='button' class=btnTr name='btn"+listaUnid[i].num_unidad+"_AUU_Cat' id='btn"+listaUnid[i].num_unidad+"_AUU_Cat' value='"+listaUnid[i].num_unidad+"' onclick=actualizarAUU_Cat(this.value,"+i+");  />";
                        listaUnid[i].vigente=eval(listaUnid[i].vigente)?"SI":"NO";
                        //listaUnid[i].flagTemporal=listaUnidUso[i].flagTemporal;
                        listaUnid[i].temporal="<input type='checkbox' "+ (listaUnid[i].flagTemporal?"checked='checked'":"") +" onClick='this.checked= !this.checked'>";
                        listaUnid[i].duracion=listaUnid[i].duracion==-1?"--":listaUnid[i].duracion;
                        idTipoConsumoAUU_Cat = listaUnid[i].id_tipo_consumo;
                    }     
                    $("#listUnidadesUsoAUU_Cat").jqGrid('setGridParam',{
                        data: listaUnid
                    });
                    adcoui("#btnNuevoAUU_Cat", true);   
                }                
            },                    
            function(msg){
                $("#mensajeAUU_Cat").html(msg);            
            }, function(msg){
                $("#mensajeAUU_Cat").html(msg);            
            });
    }, 
    function(){
    }, 
    function(){
            $("#listUnidadesUsoAUU_Cat").trigger('reloadGrid');
            adcoui("#btnBuscarAUU_Cat", true);
            $("#btnBuscarAUU_Cat").blur();
            $("#txtNumInscripcionBusquedaAUU_Cat").focus();
            desbloqueaContenedor("#miDivUnidadUso");
        }
        );    
}

function actualizarAUU_Cat(num_unidad,id){
    var uu =$("#listUnidadesUsoAUU_Cat").getRowData(id+1);
    var data={
        numInscripcion: $.trim($("#txtNumInscripcionAUU_Cat").val()),
        numUnidad:num_unidad,
        tipoSuministroT: $.trim($("#txtTipoSuministroAUU_Cat").val()),
        flagTemporal:uu.flagTemporal,
        duracion:uu.duracion
    };
    cargaDinamicoComercial($("#idFlujo_AUU_Cat").val(),"accionActualizarUnidadUso","#accionActualizarSumiUsuario",data);
}

function registrarAUU_Cat(){
    var data = {
        numInscripcion: $.trim($("#txtNumInscripcionAUU_Cat").val()),
        tipoSuministroT: $.trim($("#txtTipoSuministroAUU_Cat").val()),
        tipoConsumoT: idTipoConsumoAUU_Cat
    };                
    cargaDinamicoComercial($("#idFlujo_AUU_Cat").val(),"accionRegistrarUnidadUso","#accionActualizarSumiUsuario",data);
}

function mostrarUnidadUsoAUU_Cat(numInscripcion,accion,flujo,contenedor,numUnidad,vigente,cantUnidUso ){
    var data=new Object();
    data.numInscripcion=numInscripcion;
    data.numUnidad=numUnidad;
    data.vigente=vigente;
    data.cantidadUnidadUso=cantUnidUso;    
    cargaDinamicoComercial(flujo,accion,contenedor,data);    
}

function crearTablaAUU_Cat(){
    var lastSel;
    $("#tablaUnidadUsoAUU_Cat").html("<table id='listUnidadesUsoAUU_Cat'></table><div id='plistUnidadesUsoAUU_Cat'></div>");    
    jQuery("#listUnidadesUsoAUU_Cat").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        //rownumbers: true,
        width:750,
        rowNum: 20,
        rowList: [20,40],
        //overflow
        colNames:['NUM.','&Aacute;MBITO','CATEGOR&iacute;A','TIPO CONSUMO','CIIU','PRORRATEO','HABITANTES','VIGENTE','RESPONSABLE','TEMPORAL', 'FLAG', 'DURACION'],
        colModel:[
        {
            name:'num_unidad',
            index:'num_unidad',
            width:20,
            sorttype:"int",
            align:'center'
        },

        {
            name:'id_ambito',
            index:'id_ambito',
            width:10,
            sorttype:"int",
            align:'center'
        },

        {
            name:'categoria',
            index:'categoria',
            width:30,
            align:'center'
        },

        {
            name:'tipo_consumo',
            index:'tipo_consumo',
            width:30,
            align:'center'
        },

        {
            name:'ciiu',
            index:'ciiu',
            width:40,
            align:'center'
        },

        {
            name:'prorrateo',
            index:'prorrateo',
            width:20,
            align:'center'
        },

        {
            name:'numHabitantes',
            index:'numHabitantes',
            width:10,
            align:'center'
        },

        {
            name:'vigente',
            index:'vigente',
            width:10, 
            align:'center', 
            edittype:"checkbox", 
            editoptions: {
                value:"SI:NO"
            }
        },

        {
            name:'cliente',
            index:'cliente',
            width:60,
            align:'center'
        },
        {
            name:'temporal',
            index:'temporal',
            width:10,
            align:'center'
            
        },
        {
            name:'flagTemporal',
            index:'flagTemporal',
            width:10,
            hidden:true
            
        },
        {
            name:'duracion',
            index:'duracion',
            width:10,
            align:'center'
        }
        ],
        pager: "#plistUnidadesUsoAUU_Cat",
        viewrecords: true,
        sortname: 'num_unidad',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#listUnidadesUsoAUU_Cat").saveRow(lastSel,true,'clientArray');   
                jQuery("#listUnidadesUsoAUU_Cat").editRow(id,true);
            }  
            lastSel=id
        },
        modal: false,
        groupingView : {
            groupField : ['num_unidad']
        }
    });
    //    $("#listUnidadesUsoAUU_Cat"+" .ui-jqgrid .ui-jqgrid-bdiv").css({
    //        "overflow-x":"hidden"
    //    });
    $.addBtnImprimir("#listUnidadesUsoAUU_Cat");    
}
function after_ready_cat_adminUnidadUso(numInscripcion){
    crearTablaAUU_Cat();
    if(numInscripcion!=''){
        $("#txtNumInscripcionBusquedaAUU_Cat").val(numInscripcion);
        cargaUnidadesUsoAUU_Cat($("#txtNumInscripcionBusquedaAUU_Cat").val());
    }else{
        $("#btnNuevoAUU_Cat").button("option","disabled",true);
    }
    $("#txtNumInscripcionBusquedaAUU_Cat").focus();
}