
package GUI;

import javax.swing.*;
import java.awt.*;

public class BillGUI {

    public void showBill(int total) {

        JFrame frame = new JFrame("Order Bill");
        frame.setSize(450, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel heading = new JLabel("ORDER BILL");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(new Color(20, 33, 61));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        int discount = 0;

        if (total >= 1000) {
            discount = 100;
        }

        int finalAmount = total - discount;

        JLabel totalLabel = new JLabel(
            "Order Total: Tk. " + total
        );

        JLabel discountLabel = new JLabel(
            "Discount: Tk. " + discount
        );

        JLabel finalLabel = new JLabel(
            "Final Amount: Tk. " + finalAmount
        );

        totalLabel.setFont(new Font("Arial", Font.PLAIN, 17));
        discountLabel.setFont(new Font("Arial", Font.PLAIN, 17));

        finalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        finalLabel.setForeground(new Color(39, 174, 96));

        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        discountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton paymentButton = new JButton("PROCEED TO PAYMENT");
        JButton backButton = new JButton("BACK");

        MainGUI.styleButton(
            paymentButton, new Color(39, 174, 96)
        );

        MainGUI.styleButton(
            backButton, new Color(41, 128, 185)
        );

        paymentButton.addActionListener(e -> {
            new PaymentGUI().showPayment(finalAmount);
        });

        backButton.addActionListener(e -> {
            frame.dispose();
        });

        panel.add(heading);
        panel.add(Box.createVerticalStrut(35));
        panel.add(totalLabel);
        panel.add(Box.createVerticalStrut(15));
        panel.add(discountLabel);
        panel.add(Box.createVerticalStrut(25));
        panel.add(finalLabel);
        panel.add(Box.createVerticalStrut(35));
        panel.add(paymentButton);
        panel.add(Box.createVerticalStrut(15));
        panel.add(backButton);

        frame.add(panel);
        frame.setVisible(true);
    }
}

