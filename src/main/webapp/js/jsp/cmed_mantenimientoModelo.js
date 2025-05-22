function inicia_cmed_mantenimientoModelo(idMarca){
    $("#cmbMarca_Mod").val(idMarca);
    $("#btnNuevaModeloMM").button();
    $("#btnNuevaModeloMM").button('option','disabled',true);
    estilizaBoton("#btnNuevaModeloMM",BTN.NUEVO);
    
    if($("#cmbMarca_Mod").val()!= -1){
        cargarModelos();
    }
    
    $("#btnNuevaModeloMM").click(function(){
        cargaDinamicoComercial($("#id_flujo_MMod").val(),"cargarAdminModelo","#div_Det_Tabla_Modelo",{
            idMarca:$("#cmbMarca_Mod").val()
        });
    });

    $("#cmbMarca_Mod").change(function(){
        cargarModelos();
    });
}
function cargarModelos(){
    $("#btnNuevaModeloMM").button('option','disabled',false);
    $("#div_Tab_mod").html("<table width='100%' id='tablaModelo' ></table><div style='width:100%;' id='ptablaModelo' align='left'></div>");
        
    ajaxGeneral("traerModelos.htm", {
        idMarca:$("#cmbMarca_Mod").val()
    }, 
    function(){}, function(data){
        try{
            var datar=JSON.parse(data);
        }
        catch(ex){
            $("#div_Tab_mod").html(msjErrorJSONData);
            return;
        }
        for(var i in datar){
            var desc=datar[i].descripcion;
            if($.trim((datar[i].idModelo)).length >0)
                datar[i].idModelo="<input type='button' id='btn_tbm_Mod'"+i+" class='btnTr' onclick='cargarVentAdminModelo(this.value,\u0022"+addslashes(desc)+" \u0022)'  value='"+datar[i].idModelo+"'  >";
        }

        jQuery("#tablaModelo").jqGrid({
            data: datar,
            datatype: "local",
            height: 'auto',
            rowNum: 15,
            rowList: [15],
            colNames:['Id','Descripcion'],
            colModel:[
            {
                name:'idModelo',
                index:'idModelo', 
                width:150,
                align:'center'
            },

            {
                name:'descripcion',
                index:'descripcion', 
                width:280
            }

            ],
            pager: "#ptablaModelo",
            viewrecords: true,
            sortname: 'idModelo',
            groupingView : {
                groupField : ['idModelo']
            },
            caption: "MODELOS DE LA MARCA :"+$("#cmbMarca_Mod").val()
        });
         $.addBtnImprimir("#tablaModelo");
    },function(){}, function(){});
}
function cargarVentAdminModelo(idModelo,descMod){
    cargaDinamicoComercial($("#id_flujo_MMod").val(),"cargarAdminModelo","#div_Det_Tabla_Modelo",{
        idMarca:$("#cmbMarca_Mod").val(),
        desc:descMod,
        idModelo:idModelo
    });
}