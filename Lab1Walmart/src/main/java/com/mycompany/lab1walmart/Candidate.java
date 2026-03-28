/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1walmart;


/**
 *
 * @author sebsc
 */
public class Candidate extends Person {

    private String academicLevel;     // Ej: "Bachiller", "Tecnico", "Tecnologo", "Profesional"
    private int monthsExperience;      // 0 si no tiene experiencia
    private String city;             // Ciudad de residencia
    private boolean apto;
    private String reason;             // Si no es apto, guardar la razón
    // Agregación: entrevista (puede ser null si aún no se entrevista)
    private Interview interview;

    public Candidate(String name, String id, int age, String nacionality,
            String academicLevel, int monthsExperience, String city) {
        super(name, id, age, nacionality);
        this.academicLevel = academicLevel;
        this.monthsExperience = monthsExperience;
        this.city = city;
        // Por defecto, cuando se crea el candidato aún no ha sido evaluado
        this.apto = false;
        this.reason = "No evaluado";
        this.interview = null;
    }
    public String getAcademicLevel() {
        return academicLevel;
    }
    public void setAcademicLevel(String academicLevel) {
        this.academicLevel = academicLevel;
    }
    public int getMonthsExperience() {
        return monthsExperience;
    }
    public void setMonthsExperience(int monthsExperience) {
        this.monthsExperience = monthsExperience;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public boolean getApto() {
        return apto;
    }
    public void setApto(boolean apto) {
        this.apto = apto;
    }
    public String getReason() {
        return reason;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }
    public Interview getInterview() {
        return interview;
    }
    public void setInterview(Interview interview) {
        this.interview = interview;
    }
    public boolean hasInterview() {
        return interview != null;
    }
    @Override
    public String toString() {
        return "Candidate{"
                + "nombre='" + getName() + '\''
                + ", cedula='" + getId() + '\''
                + ", edad=" + getAge()
                + ", nacionalidad='" + getNationality() + '\''
                + ", nivelAcademico='" + academicLevel + '\''
                + ", experienciaMeses=" + monthsExperience
                + ", ciudad='" + city + '\''
                + ", apto=" + apto
                + ", motivo='" + reason + '\''
                + ", tieneEntrevista=" + (interview != null)
                + '}';
    }
    public void checkApto() {
        int age = getAge();
        if (!this.city.equalsIgnoreCase("bogota") || age < 18) {
            this.apto = false;
            if(!this.city.equalsIgnoreCase("bogota") && age < 18) this.reason = "No cumple ninguno de los dos requisitos";
            else if(!this.city.equalsIgnoreCase("bogota"))this.reason = "No cumple con la ciudad de residencia";
            else this.reason ="No cumple con la edad";
            //this.reason = "No eres mayor de edad o no eres de bogota.";
        } else {
            this.apto = true;
            this.reason = "Cumple ambas condiciones para ser apto para la entrevista.";
        }
    }
    public Boolean assignInterview(Interview interview) {
        if (!this.apto) {           // no es apto
            return false;
        }
        if (this.interview != null) { // ya tiene entrevista
            return null;
        }
        this.interview = interview;
        return true;
    }
}
