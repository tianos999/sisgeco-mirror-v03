<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divDecargarFicherosCatastro">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">          
            <p class="titulo1 tdCent ui-widget-header ui-corner-all">&Aacute;REA DE CATASTRO - DESCARGAR DOCUMENTOS</p>        
            <hr><div id="mensaje_DownDoc_Cat" class="mensaje"><span class="lbinfo">SELECCIONE UNA OPCI&Oacute;N</span></div> <hr>
            <table border="0" width="52%" cellspacing="5" align="center">
                <thead>
                    <tr>
                        <th class="w50"></th>
                        <th class="w50"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>                                     
                        <td colspan="4" align="center">                                        
                            <input type="radio" id="opt1DownDoc_Cat" name="optDownDoc_Cat" /><label for="opt1DownDoc_Cat">N&deg; SUMINISTRO</label>&nbsp;
                            <input type="radio" id="opt2DownDoc_Cat" name="optDownDoc_Cat"/><label for="opt2DownDoc_Cat">N&deg; SOLICITUD</label>&nbsp;                                       
                            <br>
                        </td>
                    </tr>                    
                    <tr>
                        <td><label for="">N&Uacute;MERO SUMINISTRO</label></td>
                        <td>
                            <input type="text" id="txtNumInscripcionDownDoc_Cat" maxlength="11" onkeydown="return permiteOnkeyDown(event,'num');" size="30" placeholder="B&Uacute;SQUEDA AVANZADA CON F3"/>
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">NUM SOLICITUD</label></td>
                        <td>
                            <input type="text" id="txtNumSolicitudDownDoc_Cat" path="numSolicitudSubirFicheroCastro" size="30" maxlength="11" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQUEDA AVANZADA CON F3"/>
                        </td>
                    </tr>               
                    <tr>
                        <td align="center">
                            <button type="button" id="btnGetDocDownDoc_Cat" name="btn_getDocDownDoc_Cat" >DESCARGAR DOCUMENTOS</button>                          
                        </td>
                        <td>
                            <button type="button" id="btnGoToAdjDocDownDoc_Cat" name="btnGoToAdjDocDownDoc_Cat" >ADJUNTAR DOCUMENTOS</button> 
                        </td>
                    </tr>
                </tbody>
            </table>
            <div style="height: 400px">
                <div id="mensaje_Tabla_DownDoc_Cat" class="mensaje"></div>
                <div id="tabla_DocumentoDownDoc_Cat"></div>
            </div>
        </div>
    </div>    
</div>
<script type="text/javascript">
    inicializar_cat_descargarDocumentos();
    $(document).ready(function(){
        after_ready_cat_descargarDocumentos();        
    });
</script>