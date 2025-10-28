package br.backend;

import javax.swing.*;
import java.rmi.Naming;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        ICalculadora calc = (ICalculadora) Naming.lookup("rmi://localhost:1099/calculadora");

        String acao = JOptionPane.showInputDialog("Informe o tipo de operação matematica: ");
        Double a = Double.parseDouble(JOptionPane.showInputDialog("Informe o primeiro valor: "));
        Double b = Double.parseDouble(JOptionPane.showInputDialog("Informe o primeiro valor: "));

        calc.setValorA(a);
        calc.setValorB(b);

        switch (acao){
            case "somar":
                double resultadoSoma = calc.somar();
                JOptionPane.showMessageDialog(null, "O valor é: " + resultadoSoma);
                break;

            case "subtrair":
                double resultadoSub = calc.subtrair();
                JOptionPane.showMessageDialog(null, "O valor é: " + resultadoSub);
                break;

            case "multiplicar":
                double resultadoMulti = calc.multiplicar();
                JOptionPane.showMessageDialog(null, "O valor é: " + resultadoMulti);
                break;

            case "dividir":
                double resultadoDivi = calc.dividir();
                JOptionPane.showMessageDialog(null, "O valor é: " + resultadoDivi);
                break;

            default:
                JOptionPane.showMessageDialog(null, "Não está funcionando");
        }







    }
}