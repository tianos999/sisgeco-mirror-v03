<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="cat_generarSolInstNueMedPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SOLICITUD NUEVA CONEXI&Oacute;N</p>
            <table  width="65%" align="center">
                <thead>
                    <tr>
                        <th width="100%"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>
                            <table width="100%" align="center">
                            <caption style="width: 100%;"> <div align="left"> DATOS DEL SOLICITANTE</div><hr></caption>
                                <thead>
                                    <tr>
                                        <th width="20%"></th>
                                        <th width="15%"></th>
                                        <th width="45%"></th>
                                        <th width="20%"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td><label for="">NOMBRES</label></td>
                                        <td colspan="3">
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td><label for="">DNI</label></td>
                                        <td>
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                        <td align="right"><label for="">N&Uacute;MERO DE PARTIDA REGISTRAL</label></td>
                                        <td>
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td><label for="">DIRECCI&Oacute;N</label></td>
                                        <td colspan="3">
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                    </tr>
                    <tr><td>&nbsp;</td></tr>
                    <tr>
                        <td>
                            <table width="100%" align="center">
                            <caption style="width: 100%;"> <div align="left"> DATOS DEL REPRESENTANTE</div><hr></caption>
                                <thead>
                                    <tr>
                                        <th width="20%"></th>
                                        <th width="15%"></th>
                                        <th width="45%"></th>
                                        <th width="20%"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td><label for="">NOMBRES</label></td>
                                        <td colspan="3">
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td><label for="">DNI</label></td>
                                        <td>
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                        <td align="right"><label for="">N&Uacute;MERO DE PARTIDA REGISTRAL</label></td>
                                        <td>
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td><label for="">DIRECCI&Oacute;N</label></td>
                                        <td colspan="3">
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                    </tr>
                    <tr><td>&nbsp;</td></tr>
                    <tr>
                        <td>
                            <table width="100%" align="center">
                            <caption style="width: 100%;"> <div align="left"> DATOS DEL PREDIO</div><hr></caption>
                                <thead>
                                    <tr>
                                        <th width="30%"></th>
                                        <th width="70%"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td><label for="">TIPO DE CONSTRUCCI&Oacute;N</label></td>
                                        <td>
                                            <input type="text" id="" name="" style="width: 30%"/>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td><label for="">DIRECCI&Oacute;N</label></td>
                                        <td>
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                    </tr>
                    <tr><td>&nbsp;</td></tr>
                    <tr>
                        <td>
                            <table width="100%" align="center">
                            <caption style="width: 100%;"> <div align="left"> CONEXI&Oacute;N A LA QUE POSTULA</div><hr></caption>
                                <thead>
                                    <tr>                                        
                                        <th width="25%"></th>
                                        <th width="25%"></th>
                                        <th width="25%"></th>
                                        <th width="25%"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td><label for="">TIPO DE SERVICIO</label></td>
                                        <td>
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                        <td align="right"><label for="">USO DEL SERVICIO</label></td>
                                        <td>
                                            <input type="text" id="" name="" style="width: 100%"/>
                                        </td>
                                    </tr>                                    
                                </tbody>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <table border="0" width="60%" align="center">
                                <thead>
                                    <tr>
                                        <th width="50%"></th>
                                        <th width="50%"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td align="right">
                                            <button id="btnSiguienteGSINM_Cat" name="btnSiguienteGSINM_Cat" type="button" ><img alt=""  src="resources/imagenes/siguiente.png" ALIGN='middle'>Siguiente</button>
                                        </td>
                                        <td align="left">
                                            <button id="btnCancelarGSINM_Cat" name="btnCancelarGSINM_Cat" type="button" ><img alt=""  src="resources/imagenes/cancelar.png" ALIGN='middle'>CERRAR</button>
                                        </td>
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                    </tr>
                </tbody>
            </table>
            <div><input type="hidden" id="flujoGenerarSolicitudesInstNueMed" value="${flowExecutionUrl}" /></div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_generarSolicitudesInstNueMed();
</script>