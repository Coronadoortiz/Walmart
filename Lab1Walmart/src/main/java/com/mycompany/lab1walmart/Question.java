/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1walmart;

/**
 *
 * @author sebsc
 */
public class Question {
    private String text;
    private int weight;
    private Boolean answer;
    private String explanation;
    
    public Question(String text, int weight) {
    this.text = text;
    this.weight = weight;
    this.answer = null;   // aún no respondida
    this.explanation = "";
    }
    public Question(String text, int weight, Boolean answer, String explanation) {
        this.text = text;
        this.weight = weight;
        this.answer = answer;
        this.explanation = explanation;
    }
    public String getExplanation() {
        return explanation;
    }
    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
    public int getWeight() {
        return weight;
    }
    public void setWeight(int weight) {
        this.weight = weight;
    }
    public Boolean getAnswer() {
        return answer;
    }
    public void setAnswer(Boolean answer) {
        this.answer = answer;
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
    @Override
    public String toString() {
        return "Question{" + "texto=" + text + ", peso=" + weight + ", respuesta=" + answer + ", extension=" + explanation + '}';
    }
    public void answer(Boolean answer, String explanation){
        if(Boolean.TRUE.equals(answer)){
            setAnswer(answer);
            setExplanation(explanation);
        }else{
            setAnswer(answer);
            setExplanation("");
        }  
        //Asignar las respuestas a las diferentes preguntas        
    }
    public boolean isAnswered(){
        //La pregunta no ha sido respondida
        return this.answer != null; 
    }
    public int scored(){
        if(Boolean.TRUE.equals(this.answer)){//Si la pregunta se respondio de manera positiva
            return this.weight;
        }else return 0;
        //Se calcula el  puntaje que se da en base a la pregunta
    }
}