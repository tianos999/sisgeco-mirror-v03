<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<div id="divGenerarProgramaPreFact">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">EXPORTAR ASIENTOS CONTABLES</p>
            <div align="center" class="w90">
                <table class="w50" cellspacing="5">
                    <thead>
                    <tr>
                        <hr><div id="mensaje_AsientosContablesFAC" class="mensaje"><span class="lbinfo">INGRESE PERIODO</span></div><hr>
                    </tr>
                    </thead>
                    <tbody>
                    <tr>
                        <td>(*)PERIODO</td>
                        <td>
                            (*)MES
                            <input type="text" name="txtMesAsientosContables" id="txtMesAsientosContables" class="w20 tdCent"/>
                            (*)A&Ntilde;O
                            <input type="text" name="txtAnioAsientosContables" id="txtAnioAsientosContables" class="w20 tdCent"  />
                        </td>
                    </tr>
                    </tbody>
                </table>
                <br/>

                <br/>
                <div>
                    <button type="button" id="btnExportarAsientosContables" name="btnExportarAsientosContables"  >EXPORTAR ASIENTOS CONTABLES</button>
                </div>
                <br/>
                <br/>
                <br/>
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_emitirAsientoContablesFac();
    });
</script>
</html>
