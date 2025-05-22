function cargaDetallePlanMantenimiento() {
    ajaxGeneral("cargaTablaPlanesManttoDetalle.htm", {
        numPlan:$("#numPlanDt").val()
    }, function(){
        $("#fechaDPM").val(mensajeCargando);
        $("#cantidadDPM").val(mensajeCargando);
        $("#tipoDPM").val(mensajeCargando);
    },  function(datar){
        if(datar!=""){
            try{
                var data = JSON.parse(datar);
            }catch(ex){
                $("#mensaPMDet").html(msjErrorJSONData);
                return;
            }
            var dataCabeza=data[0];
            if(dataCabeza != null){
                $("#fechaDPM").val(dataCabeza.fecha);
                $("#cantidadDPM").val(dataCabeza.cantidad);
                $("#tipoDPM").val(dataCabeza.tipo);
            }                          

            var mydata=data[1];

            jQuery("#gridPlanManttoDetalle").jqGrid({
                data: mydata,
                datatype: "local",
                height: 'auto',
                rowNum: 10,
                rowList: [10],
                colNames:['Provincia','Distrito', 'IdMedidor', 'NumInscrip', 'Nombre'],
                colModel:[
                {
                    name:'id_provincia',
                    index:'id_provincia', 
                    width:100,
                    sorttype:"int",
                    align:"center"
                },

                {
                    name:'id_distrito',
                    index:'id_distrito', 
                    width:100,
                    align:"center"
                },

                {
                    name:'id_Medidor',
                    index:'id_Medidor', 
                    width:100,
                    align:"center"
                },

                {
                    name:'id_NumInscrip',
                    index:'id_NumInscrip', 
                    width:100,
                    align:"center"
                },

                {
                    name:'nombre',
                    index:'nombre', 
                    width:320,
                    align:"left"
                }
                ],
                pager: "#gridPlanManttoDetalle",
                viewrecords: true,
                sortname: 'id_provincia',
                groupingView : {
                    groupField : ['id_provincia']
                },
                loadtext:'cargando',
                emptyrecords: 'No hay resultados',
                caption: "DETALLE PLAN DE MANTENIMIENTO"
            });
            $.addBtnImprimir("#gridPlanManttoDetalle");
        }
    }, function(){}, function(){
        $("#mensaPMDet").html('');
    });                
}   
          
function inicia_cmed_planMatenimientoDetalle(){
    $("#reportepdf_DPM").button();
    $("#reportexls_DPM").button();
    $("#btnRegresarDPM").button();
    $("#btnRegresarDPM").click(function(){
        cargaDinamicoComercial($("#id_flujo_DPM").val(),"regresarPlanMantenimiento","#div_Plan_Mant");
    });
    $("#reportepdf_DPM").click(function (){
        
        generarReporteDetalle_Pdf_DPM();
    });
    
    $("#reportexls_DPM").click(function (){
        return generarReporteDetalle_Xls_DPM();
    });
}



    
    
function generarReporteDetalle_Pdf_DPM(){
    $("#mensaPMDet").html("");        
    
    var nombreReporte = "";
    $.download('GenerarReporte_DetallePlanMantenimiento.htm','filename='+nombreReporte+'&format=pdf&num_plan='+$("#num_planDPM").val()+'&tipo_archivo=pdf',"reportepdf_DPM","mensaPMDet","GENERANDO REPORTE DEL DETALLE",
        "REPORTE DETALLE GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR EL REPORTE");
        
}
    

    
    
function generarReporteDetalle_Xls_DPM(){
    $("#mensaPMDet").html("");            
    var nombreReporte = "";
    $.download('GenerarReporte_DetallePlanMantenimiento.htm','filename='+nombreReporte+'&format=pdf&num_plan='+$("#num_planDPM").val()+'&tipo_archivo=xls',"reportepdf_DPM","mensaPMDet","GENERANDO REPORTE DEL DETALLE",
        "REPORTE DETALLE GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR EL REPORTE");
        
}