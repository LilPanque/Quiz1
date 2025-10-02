/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quiz1;

import javax.swing.JOptionPane;

/**
 *
 * @author Gamer
 */
public class Quiz1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int payment;
        String name;
        String surname;
        String paymentStr = JOptionPane.showInputDialog("Cuanto gana al mes: ");
        double SEM = 0.0925;
        double IVM = 0.0508;
        int firstPayment = 922000;
        int secondPayment = 1352000;
        int thirdPayment = 2373000;
        payment = Integer.parseInt(paymentStr);
        if (payment <= firstPayment) {
            double resultIVM = payment * IVM;
            double resultSEM = payment * SEM;

            JOptionPane.showConfirmDialog(null, "Seguro de Enfermedad y Maternidad (SEM) CCSS: " + resultSEM + "Invalidez, Vejez y Muerte (IVM) CCSS" + resultIVM);
        } else if (payment >= secondPayment) {
            double resultIVM = secondPayment * IVM;
            double resultSEM = secondPayment * SEM;
            JOptionPane.showConfirmDialog(null, "Seguro de Enfermedad y Maternidad (SEM) CCSS: " + resultSEM + "Invalidez, Vejez y Muerte (IVM) CCSS" + resultIVM);
        }

        // TODO code application logic here
    }
}
