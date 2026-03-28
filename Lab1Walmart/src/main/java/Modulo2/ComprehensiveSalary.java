package Modulo2;

public class ComprehensiveSalary implements Contract {

    @Override
    public double calcBaseSalary(int workedHours, double hourRate) {
        // salario mensual
        return workedHours * hourRate * 4;
    }

    @Override
    public double calcDeductions(double baseSalary) {
        // 4% salud + 4% pensión + otros (puedes dejar 10% como simplificación)
        return baseSalary * 0.10;
    }

    @Override
    public double calcBonus(double baseSalary) {
        return 0; // ❌ no aplica normalmente
    }

    // 🔥 OPCIONAL (recomendado para consistencia)
    public double calcBenefits(double baseSalary) {
        return 0; // ✔ ya están incluidas en salario integral
    }

    @Override
    public double calcNet(double baseSalary, double deductions, double bonus, double benefits) {
        return (baseSalary * 12)
             + (bonus * 12)
             - (deductions * 12);
    }

    @Override
    public String bonusExplanation() {
        return "No aplica bonificación adicional porque el salario integral ya incluye prestaciones sociales.";
    }
}