/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1walmart;


import Modulo2.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author sebsc
 */
public class Utils {
        //Este es el metodo del menu que lleva a todo lo demas, se hace con un while que termina el ciclo al elegir la opcion sali
    public static void menu(ArrayList<Candidate> candidates, ArrayList<Candidate> apt, ArrayList<Candidate> noApt,ArrayList<JobOffer> jobOffers) {
        int opt;
        String id;
        do {
            opt = Integer.parseInt(JOptionPane.showInputDialog("""
                                                               ---MENU WALMART--- 
                                                               1. Registro
                                                               2. Entrevista
                                                               3. Reportes
                                                               4. Busqueda por cedula
                                                               5. Gestor para recursos humanos
                                                               6.Salir"""));
            switch (opt) {
                case 1:
                    Candidate c = Utils.registerCandidate(candidates); //se llama al metodo registrar hoja y se le manda el arreglo de candidatos
                    saveCandidate(apt, noApt, c);
                    break;
                case 2:
                    id = Utils.inputId();
                    Candidate candidate = Utils.findById(id, candidates);
                    if (candidate == null) {
                        JOptionPane.showMessageDialog(null, "No existe un candidato con esa cédula.");
                    } else {
                        if (!candidate.getApto()) {
                            JOptionPane.showMessageDialog(null, "El candidato no es apto.\nMotivo: " + candidate.getReason());
                        } else {
                            if (candidate.hasInterview()) {
                                JOptionPane.showMessageDialog(null, "El candidato ya tiene entrevista.\nPuntaje: "
                                        + candidate.getInterview().getScore());
                            } else {
                                // Crear entrevista e inicializar preguntas
                                Interview interview = new Interview();
                                interview.initQuestions();
                                for (Question q : interview.getQuestions()) {
                                    String resp = JOptionPane.showInputDialog(
                                            q.getText() + "\n\nResponda SI o NO:"
                                    );
                                    boolean ans = resp != null && resp.trim().equalsIgnoreCase("SI");
                                    String explanation = "";
                                    if (ans) {
                                        explanation = JOptionPane.showInputDialog("Escriba una explicación (opcional):");
                                        if (explanation == null) {
                                            explanation = "";
                                        }
                                    }
                                    q.answer(ans, explanation); // se responde directamente la pregunta
                                }
                                interview.calcScore();
                                candidate.setInterview(interview);
                                JOptionPane.showMessageDialog(null, "Entrevista finalizada.\nPuntaje: " + interview.getScore()+"/100.0");
                            }
                        }
                    }
                    break;
                case 3:
                    int opt1;
                    opt1 = Integer.parseInt(JOptionPane.showInputDialog("""
                                                               Que lista desea ver? 
                                                               1. Candidatos
                                                               2. Candidatos aptos
                                                               3. Candidatos no aptos"""));
                    switch (opt1) {
                        case 1 ->
                            Utils.printCandidate(candidates);
                        case 2 ->
                            Utils.printApt(apt);
                        case 3 ->
                            Utils.printNoApt(noApt);
                    }
                    break;
                case 4:
                    id = Utils.inputId();
                    Candidate candidate1 = Utils.findById(id, candidates);
                    Utils.printOneCandidate(candidate1);
                    break;
                case 5:
                    UtilsMod.menu(jobOffers);
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null, "SALIENDO....");
                    opt = 6;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Esta opcion no esta entre las elegibles, escoge otra... ");
                    break;
            }
        } while (opt != 6);
    }
    
    public static void saveCandidate(ArrayList<Candidate> apt, ArrayList<Candidate> noApt, Candidate candidate) {
        candidate.checkApto();
        if (candidate.getApto() == true) {
            apt.add(candidate);
        } else {
            noApt.add(candidate);
        }
    }
    public static int inputAge() {
        int age;
        boolean flag;
        do {
            age = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad : "));
            flag = checkAge(age);
            if (!flag) {
                JOptionPane.showMessageDialog(null, "Ingrese un valor valido para la edad.");
            }
        } while (!flag);
        return age;
    }
    public static String inputId() {
        return JOptionPane.showInputDialog("Ingrese la cédula: ");
    }
    public static boolean checkAge(int edad) {
        //Asegurarnos de que los datos que se introducen al crear la persona sean posibles, no aceptaremos edades mayores a 100, edades negativas ni en 0
        return edad > 0 && edad < 100;
    }
    public static boolean checkId(String id, ArrayList<Candidate> candidates) {
        for (Candidate c : candidates) {
            if (c.getId().equals(id)) {
                return false; // ya existe
            }
        }
        return true; // es única
    }
    public static String inputUniqueId(ArrayList<Candidate> candidates) {
        String id;
        boolean ok;
        do {
            id = inputId();                 // solo pide
            ok = checkId(id, candidates);   // valida
            if (!ok) {
                JOptionPane.showMessageDialog(null, "Esa cédula ya existe. Intente de nuevo.");
            }
        } while (!ok);
        return id;
    }
    public static void printNoApt(ArrayList<Candidate> noApt) {
        if (noApt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay candidatos no aptos");
            return;
        }
        StringBuilder sb = new StringBuilder("Candidatos no aptos \n");
        for (Candidate c : noApt) {
            sb.append("Nombre: ").append(c.getName())
                    .append(" | ID: ").append(c.getId())
                    .append(" | Motivo: ").append(c.getReason())
                    .append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
    public static void printApt(ArrayList<Candidate> apt) {
        if (apt.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay candidatos aptos");
            return;
        }
        StringBuilder sb = new StringBuilder("Candidatos aptos \n");
        for (Candidate c : apt) {
            sb.append("Nombre: ").append(c.getName())
                    .append(" | ID: ").append(c.getId());
            if (c.hasInterview()) {
                sb.append(" | Puntaje: ").append(c.getInterview().getScore()).append("/100.0");
            } else {
                sb.append(" | Puntaje: Pendiente");
            }
            sb.append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
        public static void printCandidate(ArrayList<Candidate> candidates) {
        if (candidates.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay candidatos ");
            return;
        }
        StringBuilder sb = new StringBuilder(" Candidatos registrados:\n");
        for (Candidate c : candidates) {
            sb.append("Nombre: ").append(c.getName())
                    .append(" | ID: ").append(c.getId())
                    .append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
    public static void printOneCandidate(Candidate candidate) {
        if (candidate == null) {
            JOptionPane.showMessageDialog(null, "No se encontró el candidato.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("=== Candidato ===\n")
                .append("Nombre: ").append(candidate.getName()).append("\n")
                .append("ID: ").append(candidate.getId()).append("\n")
                .append("Edad: ").append(candidate.getAge()).append("\n")
                .append("Nacionalidad: ").append(candidate.getNationality()).append("\n")
                .append("Ciudad: ").append(candidate.getCity()).append("\n")
                .append("Nivel académico: ").append(candidate.getAcademicLevel()).append("\n")
                .append("Meses de experiencia: ").append(candidate.getMonthsExperience()).append("\n")
                .append("Apto: ").append(candidate.getApto() ? "Sí" : "No").append("\n")
                .append("Motivo: ").append(candidate.getReason()).append("\n");
        if (!candidate.hasInterview()) {
            sb.append("\n=== Entrevista ===\n")
                    .append("No registrada.\n");
            JOptionPane.showMessageDialog(null, sb.toString());
            return;
        }
        Interview interview = candidate.getInterview();
        sb.append("\n=== Entrevista ===\n")
                .append("Puntaje: ").append(interview.getScore()).append("/100.0\n")
                .append("Preguntas:\n");
        int n = 1;
        for (Question q : interview.getQuestions()) {
            String resp;
            if (q.getAnswer() == null) {
                resp = "Pendiente";
            } else {
                resp = q.getAnswer() ? "Sí" : "No";
            }
            sb.append("\n").append(n).append(") ").append(q.getText()).append("\n")
                    .append("   Respuesta: ").append(resp).append("\n");
            // Mostrar explicación solo si hay texto
            String expl = q.getExplanation();
            if (expl != null && !expl.trim().isEmpty()) {
                sb.append("   Explicación: ").append(expl).append("\n");
            }
            n++;
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
    public static Candidate findById(String id, ArrayList<Candidate> candidates) {
        for (Candidate c : candidates) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }
public static Candidate registerCandidate(ArrayList<Candidate> candidates) { // metodo para crear la hoja de vida donde se viden todos los valores y al final se crea un nuevo objeto candidato
        String name, id, nacionality, academicLevel, city;
        int age, expMonths;
        name = JOptionPane.showInputDialog("Ingrese el nombre: ");
        id = inputUniqueId(candidates);
        age = inputAge();
        city = JOptionPane.showInputDialog("Ingrese la ciudad de residencia: ");
        nacionality = JOptionPane.showInputDialog("Ingrese la nacionalidad: ");
        academicLevel = JOptionPane.showInputDialog("Ingrese el nivel academico(Bachiller, Tecnico, Tecnologo, Profesional): ");
        expMonths = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de meses de experiencia que posee: "));
        Candidate newCan = new Candidate(name, id, age, nacionality, academicLevel, expMonths, city);
        candidates.add(newCan); // se agrega el objeto a el arreglo de candidatos
        return newCan;
    }

    
}
