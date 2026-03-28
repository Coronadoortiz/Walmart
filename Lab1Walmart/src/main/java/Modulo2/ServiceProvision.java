package Modulo2;

public class ServiceProvision implements Contract {

    @Override
    public double calcBaseSalary(int workedHours, double hourRate) {
        // salario mensual
        return workedHours * hourRate * 4;
    }

    @Override
    public double calcDeductions(double baseSalary) {
        return baseSalary * 0.16;
    }

    @Override
    public double calcBonus(double baseSalary) {
        return 0; // no aplica
    }

    public double calcBenefits(double baseSalary) {
        return 0; // no hay prestaciones
    }

    @Override
    public double calcNet(double baseSalary, double deductions, double bonus, double benefits) {
        return (baseSalary * 12)
             + (bonus * 12)
             + benefits
             - (deductions * 12);
    }

    @Override
    public String bonusExplanation() {
        return "No aplica bonificación, ya que es un contrato civil sin prestaciones sociales.";
    }
}