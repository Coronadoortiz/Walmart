package Modulo2;

public class IndefiniteContract implements Contract {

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
        return baseSalary * 0.10;
    }

    @Override
    public double calcBenefits(double baseSalary) {
        // 🔥 prestaciones ANUALES
        double cesantias = baseSalary;
        double intereses = cesantias * 0.12;
        double prima = baseSalary;
        double vacaciones = baseSalary / 2;

        return cesantias + intereses + prima + vacaciones;
    }

    @Override
    public double calcNet(double baseSalary, double deductions, double bonus, double benefits) {

        double salarioAnual = baseSalary * 12;
        double deduccionesAnuales = deductions * 12;
        double bonusAnual = bonus * 12;

        return salarioAnual + bonusAnual + benefits - deduccionesAnuales;
    }

    @Override
    public String bonusExplanation() {
        return "Bonificación del 10% por estabilidad laboral y beneficios del contrato indefinido según normativa laboral colombiana.";
    }
}