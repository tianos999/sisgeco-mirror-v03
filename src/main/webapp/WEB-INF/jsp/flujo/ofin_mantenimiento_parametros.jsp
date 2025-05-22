<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Mant_Parametros">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Lista de Par&aacute;metros</p>
            <table class="w100 tdCent">
                <tr>
                    <td  align="center">
                        <input type="hidden" name="id_flujo_Mant_Parametros" id="id_flujo_Mant_Parametros" value="${flowExecutionUrl}" />
                        <table id="tablaParametros" align="center">
                            <thead>
                                <tr>
                                    <th>id</th>
                                    <th>acc</th>
                                    <th>descripcion</th>
                                    <th>sistema</th>
                                    <th>valor</th>
                                    <th>vigente</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${listadoParametros}" var="parametros">
                                    <tr>                        
                                        <td>
                                            ${parametros.idParametro}
                                        </td>
                                        <td>
                                            <input type="button" id="btn_ofin_mant_param_Cat_${parametros.idParametro}" class="btnTr" value="${parametros.idParametro}" onclick="cargarVentAdminParametros('${parametros.idParametro}','${parametros.descripcionParametro}','${parametros.valor}','${parametros.vigente}')" >
                                        </td>
                                        <td>${parametros.descripcionParametro}</td>
                                        <td>${parametros.idSistemaResponsableT}</td>
                                        <td>${parametros.valor}</td>
                                        <td><c:if test="${parametros.vigente}" >SI</c:if><c:if test="${not parametros.vigente}">NO</c:if></td>                                    
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <div class="w100 tdIzq" id="ptablaParametros"></div>

                    </td>
                </tr>
                <tr><td><br></td></tr>
                <tr>
                    <td  class="w80 tdCent">
                        <button type="button" class="tdCent" id="btnNuevoParametro" name="btnNuevoParametro" >NUEVO PAR&Aacute;METRO </button></td>
                <input type="hidden" name="id_area_mantenimientoParametros" id="id_area_mantenimientoParametros" value="${idArea}" />
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>

<script type="text/javascript">
    $(document).ready(function() {
        $("#btnNuevoParametro").button();
        estilizaBoton("#btnNuevoParametro", BTN.NUEVO);        
        crearTablaParametros_Cat("#tablaParametros","#ptablaParametros");        
    });
    
    $("#btnNuevoParametro").click(function(){
        var data = new Object();
        data.idArea = $("#id_area_mantenimientoParametros").val();
        cargaDinamicoComercial($("#id_flujo_Mant_Parametros").val(),"cargarAdminParametros","#div_Mant_Parametros",data);
    });
    function crearTablaParametros_Cat(tabla, pie){
        var c = ['ID','ID PAR&Aacute;METRO','DESCRIPCI&Oacute;N','SISTEMA','VALOR','VIGENTE'];
        var cm = [
            {
                name:'id',
                index:'id',
                width:2,
                align:'center', 
                hidden:true,
                search:false
            },

            {
                name:'acc',
                index:'acc',
                width:3,
                align:'center',
                search:false
            },

            {
                name:'descripcion',
                index:'descripcion',
                width:5,
                align:'left',
                search:true
            },
            {
                name:'sistema',
                index:'sistema',
                width:4,
                align:'center',
                hidden:true
            },
            {
                name:'valor',
                index:'valor',
                width:3, sorttype:'int',
                align:'center',
                search:false
            },
            {
                name:'vigente',
                index:'vigente',
                width:1,
                align:'center',
                search:false
            }
        ];
        tableToGrid(tabla, {
            colNames:c, 
            colModel:cm, 
            width:670,
            caption: 'PAR&Aacute;METROS',
            height: 'auto', 
            datatype: 'local', 
            url: 'clientArray',
            cellsubmit:'clientArray', 
            rowNum: 10, 
            rowList: [10,15,20], 
            viewrecords: true, 
            viewGrid:true,
            hidegrid: false,
            pager: pie
        });
        $(tabla).trigger('reloadGrid');   
        $.addBtnImprimir(tabla);
        $.addFuncBuscar(tabla);
    }
    function cargarVentAdminParametros(idParametro,descripcion,valor,vigente ){        
        var data = new Object();
        data.idParametro = idParametro;
        data.descri = descripcion;
        data.valor = valor;
        data.vigente = vigente;
        data.idArea = $("#id_area_mantenimientoParametros").val();
        cargaDinamicoComercial($("#id_flujo_Mant_Parametros").val(),"cargarAdminParametros","#div_Mant_Parametros",data);        
    }
</script>