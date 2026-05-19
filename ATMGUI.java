package util.scanner;

import javax.swing.*;
import java.awt.event.*;

public class ATMGUI extends JFrame implements ActionListener {

    double balance = 1000;

    JLabel balanceLabel, messageLabel;
    JTextField amountField;

    JButton checkButton, depositButton, withdrawButton, exitButton;

    ATMGUI() {

        setTitle("ATM Simulation");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        balanceLabel = new JLabel("Balance: ₹1000");
        balanceLabel.setBounds(120, 30, 200, 30);
        add(balanceLabel);

        amountField = new JTextField();
        amountField.setBounds(100, 70, 180, 30);
        add(amountField);

        checkButton = new JButton("Check Balance");
        checkButton.setBounds(30, 120, 140, 30);
        add(checkButton);

        depositButton = new JButton("Deposit");
        depositButton.setBounds(200, 120, 120, 30);
        add(depositButton);

        withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(30, 170, 140, 30);
        add(withdrawButton);

        exitButton = new JButton("Exit");
        exitButton.setBounds(200, 170, 120, 30);
        add(exitButton);

        messageLabel = new JLabel("");
        messageLabel.setBounds(80, 220, 250, 30);
        add(messageLabel);

        checkButton.addActionListener(this);
        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        exitButton.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String input = amountField.getText();

        double amount = 0;

        if (!input.isEmpty()) {
            amount = Double.parseDouble(input);
        }

        if (e.getSource() == checkButton) {

            balanceLabel.setText("Balance: ₹" + balance);
            messageLabel.setText("Balance Checked");

        } else if (e.getSource() == depositButton) {

            balance += amount;

            balanceLabel.setText("Balance: ₹" + balance);
            messageLabel.setText("₹" + amount + " Deposited");

        } else if (e.getSource() == withdrawButton) {

            if (amount > balance) {

                messageLabel.setText("Insufficient Balance");

            } else {

                balance -= amount;

                balanceLabel.setText("Balance: ₹" + balance);
                messageLabel.setText("₹" + amount + " Withdrawn");
            }

        } else if (e.getSource() == exitButton) {

            System.exit(0);
        }
    }

    public static void main(String[] args) {

        new ATMGUI();
    }
}