import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Classe principal que implementa a calculadora.
 * Possui as quatro operações básicas e interface gráfica.
 */
public class Calculadora extends JFrame implements ActionListener {

    private JTextField display;
    private double numero1, numero2;
    private String operador;

    /**
     * Construtor da calculadora. Inicializa a interface gráfica.
     */
    public Calculadora() {
        setTitle("Calculadora");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Campo de texto
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.GREEN);
        add(display, BorderLayout.NORTH);

        // Botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridLayout(4, 4, 5, 5));

        String[] botoes = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String texto : botoes) {
            JButton botao = new JButton(texto);
            botao.setFont(new Font("Arial", Font.BOLD, 20));
            botao.setBackground(Color.DARK_GRAY);
            botao.setForeground(Color.WHITE);
            botao.addActionListener(this);
            painelBotoes.add(botao);
        }

        add(painelBotoes, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        if (comando.matches("\\d")) { // Números
            display.setText(display.getText() + comando);
        } else if (comando.matches("[+\\-*/]")) { // Operadores
            numero1 = Double.parseDouble(display.getText());
            operador = comando;
            display.setText("");
        } else if (comando.equals("=")) { // Resultado
            numero2 = Double.parseDouble(display.getText());
            double resultado = calcular(numero1, numero2, operador);
            display.setText(String.valueOf(resultado));
        } else if (comando.equals("C")) { // Limpar
            display.setText("");
            numero1 = numero2 = 0;
        }
    }

    /**
     * Executa a operação matemática desejada.
     *
     * @param n1 primeiro número
     * @param n2 segundo número
     * @param op operador (+, -, *, /)
     * @return resultado da operação
     */
    public double calcular(double n1, double n2, String op) {
        switch (op) {
            case "+": return n1 + n2;
            case "-": return n1 - n2;
            case "*": return n1 * n2;
            case "/":
                if (n2 == 0) throw new ArithmeticException("Divisão por zero");
                return n1 / n2;
            default: return 0;
        }
    }

    public static void main(String[] args) {
        new Calculadora();
    }
}
