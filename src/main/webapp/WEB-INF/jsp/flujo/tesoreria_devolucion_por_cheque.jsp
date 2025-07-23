<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<div>  
    <div class="toggler">
        <form action="GenerarReporteVMA.htm"  name="formREP_GIS" method="post" id="formREP_GIS">
            <div id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">To do</p>
                <div align="center" >
                    <table id="list48REP_GIS" ></table>
                    <div id="plist48REP_GIS"></div>
                </div>

                <div align="center">
                    <table width="85%" >
                        <tr>
                            <td align="right" >
                                <button type="button" id="btnGenerarREP_GIS" name="btnGenerarREP_GIS"  disabled onclick="return" > GENERAR REPORTE</button>
                            </td>
                        </tr>
                    </table>
                </div>
            </div>
        </form>
    </div>
</div>