var listaTipoSuministroForConsultaSuministro;
function inicializar_cat_consultaSuministro(listaTipoSuministro){
    $("#btnBuscarConsultaSumin").button();
    estilizaBoton("#btnBuscarConsultaSumin", BTN.BUSCAR);
    saltoSiguiente("#txtNumInscripcionConsultaSumi", "#btnBuscarConsultaSumin", "num");
    buscaEscogeSuministro({
        input:'#txtNumInscripcionConsultaSumi',
        btn:'#btnBuscarConsultaSumin'
    });
    listaTipoSuministroForConsultaSuministro = listaTipoSuministro;
    $("#btnBuscarConsultaSumin").click(function (){
        var prueba = [            
            {id:"#txtNumInscripcionConsultaSumi",descripcion:"NUM_INSCRIPCION"}
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaConsultaSumi").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtNumInscripcionConsultaSumi").focus();
        }else{
            var numInscripcion = $("#txtNumInscripcionConsultaSumi").val();
            obtenerSuministroConsultaSU_Cat(numInscripcion);     
            $("#txtNumInscripcionConsultaSumi").focus();
        }
    });
}

function limpiarConsuSu_Cat(){
    $(".dsConsuSU_Cat").val("");
}
function mostrarDetalleSumiSeleccionado(fila){        
    var sumiDepe = jQuery("#listConsultaSumi").getRowData(fila);        
    $("#txtNumSumiSumiDepe_Cat").val(sumiDepe.num_inscripAux);
    $("#txtCodCatasSumiDepe_Cat").val(sumiDepe.cod_catastral);
    $("#txtNombreTituSumiDepe_Cat").val(sumiDepe.nombre_cli);
    $("#txtDireTituSumiDepe_Cat").val(sumiDepe.direccion);
    $("#txtIdTipoSumiDepeMostrar").val(sumiDepe.tipo_suministro);
    $("#txtDescTipoSumiDepeMostrar").val(sumiDepe.descTipoSuministro);
    $("#txtCategoriaSumiDepeMostrar").val(sumiDepe.categoria);
    $("#tablaDetalleSumiDependiente").fadeIn('slow');
}
function mensajeAnuladoSuministroPrincipal(){
    $("#mensaConsultaSumi").html("<span class='lbFracaso'> SUMINISTRO PRINCIPAL ESTA ANULADO</span>");
}
function obtenerSuministroConsultaSU_Cat(numInscripcion){
    var data = new Object();var exito = false;
    data.numInscri = numInscripcion;
    ajaxGeneral("mostrarSuministroYDependientes.htm", data, function(){

        $("#tabla_ConsultaSumi_Cat").html(ajaxloadingTabla);
        $("#btnBuscarConsultaSumin").button("option","disabled",true);
        $("#btnBuscarConsultaSumin").blur();
        $("#tablaDetalleSumiDependiente").hide();
        limpiarConsuSu_Cat();
        setMensaje("#mensaConsultaSumi","BUSCANDO...",1);    
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);exito = true;var suministro=datat.tbSuministro;
            $("#txtNumInscripcionConsultaSU_Cat").val(numInscripcion);
            $("#txtNombreConsultaSU_Cat").val(suministro.nombClientUlt);
            $("#txtDirConsultaSU_Cat").val(decodificaHtml(suministro.dirPredio));
            $("#txtCodCatConsultaSU_Cat").val(suministro.codCatastral);
            $("#txtTipoSumiConsultaSU_Cat").val(consultarDescripcionSuministro(suministro.idTipoSumi));
            $("#txtTipoServConsultaSU_Cat").val(suministro.idTipoServ);
            $("#txtIdProvinciaConsultaSU_Cat").val(suministro.provincia);
            $("#txtIdDistritoConsultaSU_Cat").val(suministro.distrito);
            $("#txtDescProvinciaConsultaSU_Cat").val(suministro.nombProvincia);
            $("#txtDescDistritoConsultaSU_Cat").val(suministro.nombDistrito);
            if(suministro.numInscripcionPadre>0){
                $("#trSuministroPrincipalSU_Cat").show();
                $("#txtNumInscripcionPrincipalConsultaSU_Cat").val(suministro.numInscripcionPadre);
            }else{
                $("#trSuministroPrincipalSU_Cat").hide();
            }
            var lista_categorias=datat.listaCategorias;                
            var categoriaSuministro = getDescripcionCategoriasFromListTO(lista_categorias);
            $("#txtCategoriaConsultaSU_Cat").val(categoriaSuministro);
            if(!suministro.habilitado){
                 $("#txtEstadoConsultaSU_Cat").val("ANULADO");
                var newMsg = msg.replace("lbinfo2","lbFracaso");
                 $("#mensaConsultaSumi").html(newMsg);                 
            }else {
                $("#txtEstadoConsultaSU_Cat").val("HABILITADO");
                $("#mensaConsultaSumi").html(msg);
            } 
            var otherTabla =suministro.listaSumiSon;
            cargarTablaConsultaSuministro(otherTabla,suministro.numInscripcion,suministro.habilitado);
        }, function(msg){
            $("#mensaConsultaSumi").html(msg);
            $("#tabla_ConsultaSumi_Cat").html("");
        }, function(msg){
            $("#mensaConsultaSumi").html(msg);
            $("#tabla_ConsultaSumi_Cat").html("");
        });            
    }, function(){

    }, function(){
        $("#btnBuscarConsultaSumin").button("option","disabled",false);         
        if(!exito){$("#txtNumInscripcionConsultaSumi").focus();}
    });
}
function cargarTablaConsultaSuministro(otherTabla,numInscri,habilitado){
    if(otherTabla!=null){
        $("#tabla_ConsultaSumi_Cat").html("<table id='listConsultaSumi'></table><div id='plistConsultaSumi'></div>");                        
        $("#txtCantidadConsultaSumi").val(otherTabla.length);
        var fila = 0;
        for(var i in otherTabla){
            if(fila%15==0){
                fila = 0;
            }
            fila = fila + 1;
            otherTabla[i].num_inscripAux= otherTabla[i].num_inscrip;
            if(habilitado){
                otherTabla[i].num_inscrip="<input type=\u0027button\u0027 id=\u0027btn_tbm_"+i+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027mostrarDetalleSumiSeleccionado("+fila+")\u0027 value=\u0027"+otherTabla[i].num_inscrip+"\u0027>";
            }else{
                otherTabla[i].num_inscrip="<input type=\u0027button\u0027 id=\u0027btn_tbm_"+i+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027mensajeAnuladoSuministroPrincipal()\u0027  value=\u0027"+otherTabla[i].num_inscrip+"\u0027>";
            }
            otherTabla[i].descTipoSuministro=consultarDescripcionSuministro(otherTabla[i].tipo_suministro);
            otherTabla[i].categoria=getDescripcionCategoriasFromListTO(otherTabla[i].list_categorias);
        }
        jQuery("#listConsultaSumi").jqGrid({
            data: otherTabla,
            datatype: "local",
            height: 'auto',
            width:'750',
            rowNum: 15,
            rowList: [15],
            colNames:['Suministro','Cod.Catastral','Titular','Direccion','Tipo Suministro','Categoria','Num.Inscrip Aux.','Id.TipoSuministro'],
            colModel:[
                {name:'num_inscrip', index:'num_inscrip', width:20},
                {name:'cod_catastral',index:'cod_catastral',width:25, align:'center'},
                {name:'nombre_cli', index:'nombre_cli',width:35},
                {name:'direccion',index:'direccion', width:40},
                {name:'descTipoSuministro', index:'descTipoSuministro', width:30},
                {name:'categoria', index:'categoria', width:30},
                {name:'num_inscripAux', index:'num_inscripAux',width:30, hidden:true},
                {name:'tipo_suministro',index:'tipo_suministro',width:30, hidden:true}
            ],
            pager: "#plistConsultaSumi",
            viewrecords: true,
            //sortname: 'num_inscrip',
            groupingView : {
                groupField : ['num_inscrip']
            },
            caption: "RELACI&Oacute;N DE SUMINISTROS DEPENDIENTES"
        });
        $.addBtnImprimir("#listConsultaSumi");
    }
}
function after_ready_cat_consultaSuministro(){
    $("#txtNumInscripcionConsultaSumi").focus();
    $("#tablaDetalleSumiDependiente").hide();
    $("#trSuministroPrincipalSU_Cat").hide();
}
function consultarDescripcionSuministro(idTipoSumi){
    var listaTipoSumi =listaTipoSuministroForConsultaSuministro;
    var descrTipoSumi;
    for(var i in listaTipoSumi){
        if($.trim(idTipoSumi)==$.trim(listaTipoSumi[i].id)){
            descrTipoSumi = listaTipoSumi[i].descripcion;                
            return descrTipoSumi;
        }
    }
}