/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modulo2;

/**
 *
 * @author sebsc
 */
public  class JobOffer {
         
    protected int workedHours;
    protected Position position;
    protected Salary salary;
    protected Contract contract;

    public JobOffer( int workedHours) {
        this.workedHours = workedHours;
    }

    public JobOffer() {
    }

    public Contract getContract() {
        return contract;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public Position getPosition() {
        return position;
    }

    public Salary getSalary() {
        return salary;
    }

    public int getWorkedHours() {
        return workedHours;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void setSalary(Salary salary) {
        this.salary = salary;
    }

    public void setWorkedHours(int workedHours) {
        this.workedHours = workedHours;
    }

    public JobOffer( int workedHours, Position position, Salary salary, Contract contract) {
        this.workedHours = workedHours;
        this.position = position;
        this.salary = salary;
        this.contract = contract;
    }

    @Override
    public String toString() {
        return "JobOffer{"  + ", workedHours=" + workedHours + ", position=" + position + ", salary=" + salary + ", contract=" + contract + '}';
    }
    
}

