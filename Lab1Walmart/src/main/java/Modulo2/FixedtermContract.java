package Modulo2;

public class FixedtermContract implements Contract {

    private int length; // en meses

    public FixedtermContract() {
    }

    public void setLength(int length) {
        this.length = length;
    }
    

    public int getLength() {
        return length;
    }
    

    @Override
    public double calcBaseSalary(int workedHours, double hourRate) {
        // salario mensual
        return workedHours * hourRate * 4;
    }
    
    @Override
    public double calcDeductions(double baseSalary) {
        // 4% salud + 4% pensión
        return baseSalary * 0.08;
    }

    @Override
    public double calcBonus(double baseSalary) {
        return baseSalary * 0.05;
    }

    public double calcBenefits(double baseSalary) {
        int days = length * 30;

        double cesantias = (baseSalary * days) / 360.0;
        double prima = (baseSalary * days) / 360.0;
        double vacaciones = (baseSalary * days) / 720.0;
        double intereses = cesantias * 0.12;

        return cesantias + prima + vacaciones + intereses;
    }

    @Override
    public double calcNet(double baseSalary, double deductions, double bonus, double benefits) {
        return (baseSalary * length) + benefits + (bonus * length) - (deductions * length);
    }

    @Override
    public String bonusExplanation() {
        return "Bonificación del 5% debido a beneficios limitados por duración del contrato.";
    }
}