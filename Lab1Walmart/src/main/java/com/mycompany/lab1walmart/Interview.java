/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1walmart;

import java.util.ArrayList;

/**
 *
 * @author neider
 */
public class Interview {

    private String date;
    private double score;
    private ArrayList<Question> questions;

    public Interview() {
        this.date = "";
        this.score = 0.0;
        this.questions = new ArrayList<>();
    }

    public Interview(String date, double score, ArrayList<Question> questions) {
        this.date = date;
        this.score = score;
        this.questions = questions;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public ArrayList<Question> getQuestions() {
        return questions;
    }
    public void setQuestions(ArrayList<Question> questions) {
        this.questions = questions;
    }
    public double getScore() {
        return score;
    }
    public void setScore(double score) {
        this.score = score;
    }
    @Override
    public String toString() {
        return "Interview{" + "fecha=" + date + ", puntaje=" + score  + ", preguntas=" + questions + '}';
    }
    public void initQuestions() {
        questions.clear();
        // aqui las preguntas deben ser de respues SI O NO y marcar el puntaje que da cada pregunta, si la respues a la pregunta es 'si' se pasa a booleano y da puntos
        // si es 'no' igual se pasa a booleano en otro metodo pero no da punyos
        questions.add(new Question("Se considera usted alguien bueno para trabajar en equipo?: ", 30));
        questions.add(new Question("Ha trabajado en servicio al cliente? :", 30));
        questions.add(new Question("Tiene usted metodo de transporte propio? :", 10));
        questions.add(new Question("Tiene disponibilidad para viajar?:", 10));
        questions.add(new Question("Tiene disponibilidad de tiempo completo? :", 20));
        //Donde se inician las 5 preguntas
    }
    public void answerQuestion(int i, boolean answer, String explanation) {
        /// aqui se pasan a boleanas las respuestas asi que 'res' debe ser un string que solo diga 'true o false ' el cual hice en el metodo entrevista 
        Question q = questions.get(i);
        if (!answer) {
            q.answer(answer, "");
        } else {
            q.answer(answer, explanation);
        }
        //Donde se asigna la respuesta a la pregunta
    }
    public double calcScore() {
        double total = 0;
        for (Question q : questions) {
            total += q.scored();
        }
        this.score = total;
        return total;
        //Se calcula el puntaje del candidato
    }
    public boolean isDone() {
        for (Question q : questions) {
            if (!q.isAnswered()) {
                return false;
            }
        }
        return true;    //Se verifica si ya se terminaron todas las preguntas y se da por finalizada la entrevista
    }
}
