/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modulo2;

/**
 *
 * @author sebsc
 */
interface Contract {
    //Aqui se definen los metodos que se usaran en todos los contratos para el calculo del salario
    double calcBaseSalary(int workedHours, double hourRate);
    double calcDeductions(double baseSalary);
    double calcBonus(double baseSalary);
    double calcNet(double baseSalary,double deductions, double bonus, double benefits);
    double calcBenefits(double baseSalary);
    String bonusExplanation();
}

