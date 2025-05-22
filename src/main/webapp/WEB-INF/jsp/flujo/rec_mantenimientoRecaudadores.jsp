<%-- 
    Document   : rec_mantenimientoRecaudadores
    Created on : 2012, 12:29:19 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<div id="divPadreMR_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE RECAUDADORES</p>        
            <hr/>        
            <div id="mensaje" class="mensaje">
                <span class="lbinfo">SELECCIONE UN RECAUDADOR PARA ACTUALIZAR O REGISTRE UN NUEVO RECAUDADOR</span>                                
            </div>
            <hr/>                    
            <br/>
            <div >
                <table id="listMR_Rec" class="w100">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>dni</th>      
                            <th>nombres</th>
                            <th>descZona</th>
                            <th>descOficina</th>                                                    
                            <th>habilitado</th>
                            <th>cars</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${listaRecaudadores}" var="recaudador">
                            <c:set value="${recaudador.oficinaRecaudacion}" var="oficinaRecaudador"></c:set>
                            <tr>
                                <td>${recaudador.dni}</td>
                                <td><input type="button" id="btnSig${recaudador.dni}MR_Mac" onclick="cargarDetalleMR_Rec('${recaudador.dni}')" class="btnTr" value="${recaudador.dni}"></td>
                                <td>${recaudador.nombres}</td>
                                <td>${oficinaRecaudador.descProvincia} - ${oficinaRecaudador.descDistrito}</td>
                                <td>${oficinaRecaudador.descirpcion}</td>                                
                                <td>${recaudador.habilitado == true? "SI":"NO"}</td>
                                <td>${recaudador.cars== true? "SI":"NO"}</td>
                            </tr>                    
                        </c:forEach>
                    </tbody>
                </table>
                <div id="plistMR_Rec"></div>
                <br/>
                <div class="tdCent">
                    <button id="btnNuevoMR_Rec" >NUEVO RECAUDADOR</button>
                </div>
            </div>
            
            <input type="hidden" id="idFlujoMR_Rec" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_rec_mantenimientoRecaudadores();            
    });
</script>