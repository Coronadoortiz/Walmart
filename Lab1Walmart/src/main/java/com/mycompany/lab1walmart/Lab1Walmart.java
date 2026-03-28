/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.lab1walmart;

import java.util.ArrayList;
import Modulo2.*;

/**
 *
 * @author neider
 */
// Esta es la clase principal
public class Lab1Walmart {
    public static void main(String[] args) {
        ArrayList<JobOffer> jobOffers = new ArrayList<>();
        ArrayList<Candidate> candidates = new ArrayList<>(); // se crea el arreglo de candidatos para enviarlo al menu y asi usarlo en los metodos del menu
        ArrayList<Candidate> apt = new ArrayList<>();
        ArrayList<Candidate> noApt = new ArrayList<>();
        Utils.menu(candidates, apt, noApt,jobOffers);
    }
}
