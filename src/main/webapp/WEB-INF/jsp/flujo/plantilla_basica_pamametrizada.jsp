
<!--PK_NOMBRE_ARCHIVO, PK_SUFIJO, PK_ID_DIVPRINCIPAL, PK_NOMBRE_FORMULARIO, PK_CAMPO_1, PK_TABLA, PK_NOMBRE_COLUMNA_1, PK_NOMBRE_COLUMNA_2 -->

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    </head>
    <body>
        <div id="divPK_SUFIJO">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">PK_NOMBRE_FORMULARIO</p>
                                        
                    <table width="40%" align="center">                        
                        <tr>
                            <td>(*)PK_CAMPO_1</td>
                            <td>
                                <input type="text"  id="txtPK_CAMPO_1PK_SUFIJO" size="20" class="tdCent" />                                
                            </td>
                            <td>     
                                <button type="button" id="btnBuscarPK_SUFIJO">BUSCAR</button>
                                <input type="hidden" id="id_flujo_PK_SUFIJO" name="id_flujo_PK_SUFIJO" value="${flowExecutionUrl}" />
                            </td>
                        </tr>
                    </table>                            
                    <br/><hr/><div id="divMensajePK_SUFIJO" class="mensaje "><span class="lbinfo">INGRESE PARAMETROS</span></div><hr/>                   
                    <br/>                    
                    <table id='tbPK_TABLAPK_SUFIJO'></table><div id='pTbPK_TABLAPK_SUFIJO'></div>                    
                    <br/> 
                </div>
            </div>
        </div>
                        
        <script type="text/javascript">            
            ready_PK_NOMBRE_ARCHIVO();
        </script>
    </body>
</html>
