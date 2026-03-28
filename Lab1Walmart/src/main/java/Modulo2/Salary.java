/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modulo2;

/**
 *
 * @author sebsc
 */
public class Salary {
    private double base;
    private double deductions;
    private double bonus;
    private double net;
    private double benefits;
    private String bonusInfo;
    
    

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getBonus() {
        return bonus;
    }
    
   

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double getDeductions() {
        return deductions;
    }

    public void setDeductions(double deductions) {
        this.deductions = deductions;
    }

   
    public double getNet() {
        return net;
    }

    public void setNet(double net) {
        this.net = net;
    }
    
    public String getBonusInfo() {
        return bonusInfo;
    }

    public void setBonusInfo(String bonusInfo) {
        this.bonusInfo = bonusInfo;
    }

    public double getBenefits() {
        return benefits;
    }

    public void setBenefits(double benefits) {
        this.benefits = benefits;
    }
    

    public Salary() {
    }

    public Salary(double base, double deductions, double bonus, double net, String bonusInfo) {
        this.base = base;
        this.deductions = deductions;
        this.bonus = bonus;
        this.net = net;
        this.bonusInfo= bonusInfo;
    }

    @Override
    public String toString() {
        return "Salary{" + "base=" + base + ", deductions=" + deductions + ", bonus=" + bonus + ", net=" + net + ", bonusInfo=" + bonusInfo + '}';
    }

    

   
   
    

    
    
}

