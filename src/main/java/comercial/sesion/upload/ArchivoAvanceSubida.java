/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.sesion.upload;

import java.util.Calendar;

/**
 *
 * @author Administrador
 */
public class ArchivoAvanceSubida {

    private byte[][] archivoBinario;

    public byte[][] getArchivoBinario() {
        return archivoBinario;
    }

    public String generaArchivo(Integer partes, String extension) {
        archivoBinario = new byte[partes][];
        String nombre_archivo = Calendar.getInstance().getTimeInMillis() + "." + extension;
        return nombre_archivo;
    }

    public void asignarParte(Integer parte, byte[] datos) {
        archivoBinario[parte] = datos;
    }

    public byte[] todos() {
        byte[] rpta = new byte[0];
        for (int i = 0; i < archivoBinario.length; i++) {
            byte[] archivoBinario1 = archivoBinario[i];
            rpta = unir2Arrays(rpta, archivoBinario1);
        }
        return rpta;
    }

    public boolean verificarCompleto() {
        boolean rpta = true;
        for (int i = 0; i < archivoBinario.length; i++) {
            byte[] archivoBinario1 = archivoBinario[i];
            if (archivoBinario1 == null) {
                rpta = false;
                break;
            }
        }
        return rpta;
    }

    private byte[] unir2Arrays(byte[] a, byte[] b) {
        int aLen = a.length;
        int bLen = b.length;
        byte[] c = new byte[aLen + bLen];
        System.arraycopy(a, 0, c, 0, aLen);
        System.arraycopy(b, 0, c, aLen, bLen);
        return c;
    }
}
