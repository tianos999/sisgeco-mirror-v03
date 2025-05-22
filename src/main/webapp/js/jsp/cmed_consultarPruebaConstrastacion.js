function inicia_cmed_consultarPruebaConstrastacion(){
    //$(function() {
    $( "#txtFecha_Cons" ).datepicker({
        showWeek: true,
        firstDay: 1,
        dateFormat: 'yy'
    });
    //});
    ejecutarAccionChangeComponente("#txtFecha_Cons", function(){
        $("#cmbLugar_Cons").focus()
    });
    $(function(){
        $('#tabs_Admin_med_Cons').crearTabs();
    });
    habilita_deshabilita_cons_medidor(false);
    $("#btnBuscarAdm_Cons").button();
    $("#btnBusqAvanz_Cons").button();
    estilizaBoton("#btnBuscarAdm_Cons", BTN.BUSCAR);
    estilizaBoton("#btnBusqAvanz_Cons", BTN.BUSCAR);
    $("#btnNuevoPre_Cons").button();
    $("#btnNuevoPre_Cons").button("option","disabled",true)
    if($("#autobuscar_Cmed").val()!='null'){
        $("#btnBuscarAdm_Cons").blur();
        $("#txtCodMedidorAdm_Cons").val($("#autobuscar_Cmed").val());
        funcion_ajax_carga_datos_medidor_Cons($("#autobuscar_Cmed").val(),$("#administrarMedidorPadre_Cons"));
    }
    $("#btnBusqAvanz_Cons").click(function(){
        cargaDinamicoComercial($('#idFlujoCM_Cmed').val(),"accionBusquedaAvan_cons","#administrarMedidorPadre_Cons");
    })
    $("#cmbMarca_Cons").change(function(){
        funcion_ajax_cargaMarcaModelo($("#cmbMarca_Cons").val(),$("#cmbModelo_Cons"));
    });
    $("#txtCodMedidorAdm_Cons").keypress(function(event){
        if(event.which==13){
            $("#btnBuscarAdm_Cons").focus();
            event.preventDefault();
        }else{
            $("#txtCodMedidorAdm_Cons").focus();
        }
    });
    $("#btnBuscarAdm_Cons").click(function(){
        $("#btnBuscarAdm_Cons").blur();
        funcion_ajax_carga_datos_medidor_Cons($("#txtCodMedidorAdm_Cons").val(),$("#administrarMedidorPadre_Cons"));
    });
    $("#btnBuscarAdm_Cons").button("option","disabled", true);
    $("#txtCodMedidorAdm_Cons").keyup(function(event){
        if($("#txtCodMedidorAdm_Cons").val().length>=4){
            $("#btnBuscarAdm_Cons").button("option","disabled", false);
        }
        else{
            $("#btnBuscarAdm_Cons").button("option","disabled", true);
        }
    });
    $("#cmbMarca_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbModelo_Cons").focus();
            return false;
        }
    });
    $("#txtLote_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbCondicion_Cons").focus();
            return false;
        }
    });
    $("#cmbCondicion_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbClase_Cons").focus();
            return false;
        }
    });
    $("#cmbLugar_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbFlujo_Cons").focus();
            return false;
        }
    });
    $("#txtFecha_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbLugar_Cons").focus();
            return false;
        }
    });
    $("#cmbProcedencia_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbDiametro_Cons").focus();
            return false;
        }
    });
    $("#cmbDiametro_Cons").keypress(function(event){
        if(event.which==13){
            $("#txtFecha_Cons").focus();
            return false;
        }
    });
    $("#cmbTransmision_Cons").keypress(function(event){
        if(event.which==13){
            $("#txtPrecinto_Cons").focus();
            return false;
        }
    });
    $("#cmbEsfera_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbTransmision_Cons").focus();
            return false;
        }
    });
    $("#cmbFlujo_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbTipoLectura_Cons").focus();
            return false;
        }
    });
    $("#cmbTipoLectura_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbTipo_Cons").focus();
            return false;
        }
    });
    $("#cmbModelo_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbCondicion_Cons").focus();
            return false;
        }
    });
    $("#cmbTipo_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbSubTipo_Cons").focus();
            return false;
        }
    });
    $("#cmbSubTipo_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbEsfera_Cons").focus();
            return false;
        }
    });
    $("#cmbClase_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbCapacidad_Cons").focus();
            return false;
        }
    });
    $("#cmbCapacidad_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbProcedencia_Cons").focus();
            return false;
        }
    });
    $("#txtPrecinto_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbColor_Cons").focus();
            return false;
        }
    });
    $("#cmbExtremos_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbColor_Cons").focus();
            return false;
        }
    });
    $("#cmbColor_Cons").keypress(function(event){
        if(event.which==13){
            $("#cmbMaterial_Cons").focus();
            return false;
        }
    });
    $("#cmbMarca_Cons").keypress(function(event){
        if(event.which==13){
            funcion_ajax_cargaMarcaModelo($("#cmbMarca_Cons").val(),$("#cmbModelo_Cons"));
            $("#cmbModelo_Cons").focus();
            return false;
        }
    });
}
function generarActaContratacionReport(id_prueba_cons){
    $("#msjReporteConsultaActa").text("");            
    $.download('ReporteContrast_Cons.htm','filename=reporte&format=pdf&btnRepConsMedidor=' + id_prueba_cons,"btnRepConsMedidor","msjReporteConsultaActa");
}