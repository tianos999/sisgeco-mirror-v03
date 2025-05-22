/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

/**
 *
 * @author Cmop
 */
public class ValidacionesBasicas {

    public static boolean validaRUC(String ruc) {
        boolean ind = false;
        int[] val_param = {5, 4, 3, 2, 7, 6, 5, 4, 3, 2};
        if (ruc.length() != 11) {
            ind = false;
        } else {
            int suma = 0;
            int resto = -1;
            int resta;
            for (int i = 0; i < 10; i++) {
                suma = suma + Integer.parseInt(String.valueOf(ruc.charAt(i)), 10) * val_param[i];
            }
            resto = suma % 11;
            resta = 11 - resto;
            if (resta == 10) {
                resta = 0;
            }
            if (resta == 11) {
                resta = 1;
            }
            if (resta == Integer.parseInt(String.valueOf(ruc.charAt(10)), 10)) {
                ind = true;
            } else {
                ind = false;
            }
        }
        return ind;
    }
}
