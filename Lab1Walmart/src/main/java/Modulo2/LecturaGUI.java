/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modulo2;

import javax.swing.JOptionPane;

/**
 *
 * @author sebsc
 */
public class LecturaGUI {

    public static String leerS(String mensaje) {
        String dato;
        dato = JOptionPane.showInputDialog(mensaje);
        return dato;
    }

    public static long leerL(String mensaje) {
        long dato;
        dato = Long.parseLong(JOptionPane.showInputDialog(mensaje));
        return dato;
    }
    public static int leerI(String mensaje) {
        int dato;
        dato = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
        return dato;
    }

    public float leerF(String mensaje) {
        float dato;
        dato = Float.parseFloat(JOptionPane.showInputDialog(mensaje));
        return dato;
    }
    public static double leerD(String mensaje){
        double dato;
        dato = Double.parseDouble(JOptionPane.showInputDialog(mensaje));
        return dato;
    }
}
