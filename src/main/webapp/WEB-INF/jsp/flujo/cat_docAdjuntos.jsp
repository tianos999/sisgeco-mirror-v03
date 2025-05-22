<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DOCUMENTOS ADJUNTOS</p>

            <table border="0" width="70%" align="center" cellspacing="5">
                <caption style="width: 100%;"> <div align="left">DOCUMENTOS QUE ADJUNTA EL SOLICITANTE </div><hr></caption>            
                <thead>
                    <tr>
                        <th width="1%"></th>
                        <th width="99%"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td><input type="checkbox" name="option1" value="" /></td>
                        <td>
                            <label for="">
                                DOCUMENTO DE ACREDITACI&Oacute;N DE POSESI&Oacute;N DE INMUEBLE.
                            </label>
                        </td>
                    </tr>
                    <tr>
                        <td><input type="checkbox" name="option1" value="" /></td>
                        <td>
                            <label for="">
                                COPIA SIMPLE DEL DOC. DEL SOLICITANTE O LOS DOCS. QUE ACREDITEN LA REPRESENTACI&Oacute;N.
                            </label>
                        </td>
                    </tr>
                    <tr>
                        <td><input type="checkbox" name="option1" value="" /></td>
                        <td>
                            <label for="">
                                PLANO DE UBICACI&Oacute;N O CROQUIS DEL PREDIO.
                            </label>
                        </td>
                    </tr>
                    <tr>
                        <td><input type="checkbox" name="option1" value="" /></td>
                        <td>
                            <label for="">
                                RECIBO DE PAGO POR DERECHO DE FACTIBILIDAD.
                            </label>
                        </td>
                    </tr>
                    <tr>
                        <td><input type="checkbox" name="option1" value="" /></td>
                        <td>
                            <label for="">
                                RESUMEN DEL SISTEMA DE TRATAMIENTO Y EVACUACI&Oacute;N DE LOS DESAG&Uuml;ES.
                            </label>
                        </td>
                    </tr>
                    <tr>
                        <td><input type="checkbox" name="option1" value="" /></td>
                        <td>
                            <label for="">
                                PLANOS DE DISEÑO DE SALIDAS DE ALCANTARILLADO SANITARIO.
                            </label>
                        </td>
                    </tr>
                    <tr>
                        <td><input type="checkbox" name="option1" value="" /></td>
                        <td>
                            <label for="">
                                DESCRIPCI&Oacute;N DE LA SERVIDUMBRE PACTADA O LEGAL ENTRE LAS PARTES POR DONDE PASAR&Iacute;AN LAS TUBER&Iacute;AS DE AGUA POTABLE Y/O ALCANTARILLADO SANITARIO.
                            </label>
                        </td>
                    </tr>
                    <tr><td colspan="2"><p></p></td></tr>
                    <tr>
                        <td colspan="2" align="center">
                            <button id="btnAceptar" name="btnAceptar" title="ACEPTAR" >GUARDAR</button>
                            <button id="btnCancelar" title="CANCELAR">CANCELAR</button>
                        </td>
                    </tr>
                </tbody>
            </table>            
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_docAdjuntos();
</script>
