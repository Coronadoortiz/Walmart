package Modulo2;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.text.NumberFormat;
import java.util.Locale;

public class UtilsMod {

    public static String formatMoney(double value) {
        NumberFormat formato = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        return formato.format(value);
    }

    public static JobOffer createOffer() {
        JobOffer offer = new JobOffer();
        offer.setPosition(createPosition());
        offer.setSalary(createSalary());
        offer.setWorkedHours(LecturaGUI.leerI("Ingrese la cantidad de horas a trabajar de manera mensual"));
        offer.setContract(createContract());
        return offer;
    }

    public static ArrayList<JobOffer> saveOffer(ArrayList<JobOffer> jobOffers) {
        jobOffers.add(calcSalary(createOffer()));
        System.out.println(jobOffers);
        return jobOffers;
    }

    public static Position createPosition() {
        Position position = new Position();
        position.setName(LecturaGUI.leerS("Envie el nombre del cargo"));
        position.setHourRate(LecturaGUI.leerD("Envie el valor de la hora"));
        return position;
    }

    public static Salary createSalary() {
        Salary salary = new Salary();
        return salary;
    }

    public static JobOffer calcSalary(JobOffer offer) {
        offer.getSalary().setBase(offer.getContract().calcBaseSalary(offer.getWorkedHours(), offer.getPosition().getHourRate()));
        offer.getSalary().setBonus(offer.getContract().calcBonus(offer.getSalary().getBase()));
        offer.getSalary().setDeductions(offer.getContract().calcDeductions(offer.getSalary().getBase()));
        offer.getSalary().setBenefits(offer.getContract().calcBenefits(offer.getSalary().getBase()));
        offer.getSalary().setNet(
                offer.getContract().calcNet(
                        offer.getSalary().getBase(),
                        offer.getSalary().getDeductions(),
                        offer.getSalary().getBonus(),
                        offer.getSalary().getBenefits()
                )
        );
        return offer;
    }

    public static Contract createContract() {
        int opt = LecturaGUI.leerI("""
                                                               Seleccione el tipo de contrato
                                                               1. Contrato a termino indefinido
                                                               2. Contrato a termino fijo
                                                               3. Salario integral
                                                               4. Prestacion de servicios
                                                               """);
        switch (opt) {
            case 1:
                IndefiniteContract contract = new IndefiniteContract();
                return contract;
            case 2:
                int length = LecturaGUI.leerI("Envie la duracion del contrato");
                FixedtermContract contract1 = new FixedtermContract();
                contract1.setLength(length);
                return contract1;
            case 3:
                ComprehensiveSalary contract2 = new ComprehensiveSalary();
                return contract2;
            case 4:
                ServiceProvision contract3 = new ServiceProvision();
                return contract3;
            default:
                return null;
        }
    }

    public static void printOffer(JobOffer offer) {

        String contractType = offer.getContract().getClass().getSimpleName();
        contractType = contractType.replace("Contract", "");

        String lengthStr = "N/A";

        if (offer.getContract() instanceof FixedtermContract) {
            FixedtermContract c = (FixedtermContract) offer.getContract();
            lengthStr = c.getLength() + " meses";
        }

        StringBuilder sb = new StringBuilder();

        sb.append("=== Oferta Laboral ===\n")
                .append("Cargo: ").append(offer.getPosition().getName()).append("\n")
                .append("Tipo de contrato: ").append(contractType).append("\n")
                .append("Duración: ").append(lengthStr).append("\n")
                .append("Horas a trabajar: ").append(offer.getWorkedHours()).append("\n")
                .append("Valor de hora: ").append(formatMoney(offer.getPosition().getHourRate())).append("\n")
                .append("Salario base: ").append(formatMoney(offer.getSalary().getBase())).append("\n")
                .append("Bonificaciones: ").append(formatMoney(offer.getSalary().getBonus())).append("\n")
                .append("Prestaciones sociales: ").append(formatMoney(offer.getSalary().getBenefits())).append("\n")
                .append("Deduccion mensual: ").append(formatMoney(offer.getSalary().getDeductions())).append("\n")
                .append("Salario neto: ").append(formatMoney(offer.getSalary().getNet())).append("\n");

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public static void printOffers(ArrayList<JobOffer> offers) {
        for (JobOffer o : offers) {
            printOffer(o);
        }
    }

    public static void menu(ArrayList<JobOffer> jobOffers) {
        int opt;
        do {
            opt = Integer.parseInt(JOptionPane.showInputDialog("""
                                                               ---Gestor de ofertas de empleo--- 
                                                               1. Crear un nuevo cargo
                                                               2. Revisar cargos disponibles y sus detalles
                                                               3.Salir"""));
            switch (opt) {
                case 1:
                    saveOffer(jobOffers);
                    break;
                case 2:
                    printOffers(jobOffers);
                    break;
                case 3:
                    opt = 3;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Esta opcion no esta entre las elegibles, escoge otra... ");
                    break;
            }
        } while (opt != 3);
    }
}
