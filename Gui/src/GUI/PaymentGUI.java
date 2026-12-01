
package GUI;

import javax.swing.*;
import java.awt.*;

public class PaymentGUI {

    public void showPayment(int amount) {

        JFrame frame = new JFrame("Payment");
        frame.setSize(450, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel heading = new JLabel("PAYMENT");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(new Color(20, 33, 61));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel amountLabel = new JLabel(
            "Total Payable: Tk. " + amount
        );

        amountLabel.setFont(new Font("Arial", Font.BOLD, 19));
        amountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel methodLabel = new JLabel("Select Payment Method:");

        methodLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] methods = {"Cash", "Card"};

        JComboBox<String> paymentMethod =
            new JComboBox<>(methods);

        paymentMethod.setMaximumSize(new Dimension(300, 40));

        JButton payButton = new JButton("CONFIRM PAYMENT");
        JButton backButton = new JButton("BACK");

        MainGUI.styleButton(
            payButton, new Color(39, 174, 96)
        );

        MainGUI.styleButton(
            backButton, new Color(41, 128, 185)
        );

        payButton.addActionListener(e -> {

            String method =
                (String) paymentMethod.getSelectedItem();

            JOptionPane.showMessageDialog(
                frame,
                "Payment Successful!\n" +
                "Payment Method: " + method +
                "\nPaid Amount: Tk. " + amount
            );

            frame.dispose();
        });

        backButton.addActionListener(e -> {
            frame.dispose();
        });

        panel.add(heading);
        panel.add(Box.createVerticalStrut(30));
        panel.add(amountLabel);
        panel.add(Box.createVerticalStrut(30));
        panel.add(methodLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(paymentMethod);
        panel.add(Box.createVerticalStrut(30));
        panel.add(payButton);
        panel.add(Box.createVerticalStrut(15));
        panel.add(backButton);

        frame.add(panel);
        frame.setVisible(true);
    }
}

