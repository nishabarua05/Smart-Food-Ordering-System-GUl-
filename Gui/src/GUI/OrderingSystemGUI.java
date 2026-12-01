
package GUI;

import javax.swing.*;
import java.awt.*;

public class OrderingSystemGUI {

    public void showOrderingSystem() {

        JFrame frame = new JFrame("Smart Food Ordering System");
        frame.setSize(550, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel heading = new JLabel("FOOD ORDERING SYSTEM");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(20, 33, 61));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel foodLabel = new JLabel("Select Your Food:");

        String[] foods = {
            "Burger - 250",
            "Pizza - 500",
            "Sandwich - 150",
            "Pasta - 300",
            "Fried Chicken - 200"
        };

        JComboBox<String> foodList = new JComboBox<>(foods);
        foodList.setMaximumSize(new Dimension(400, 40));

        JLabel quantityLabel = new JLabel("Enter Quantity:");

        JTextField quantityField = new JTextField();
        quantityField.setMaximumSize(new Dimension(400, 40));

        JButton addButton = new JButton("ADD TO CART");
        JButton billButton = new JButton("GENERATE BILL");
        JButton backButton = new JButton("BACK");

        MainGUI.styleButton(addButton, new Color(39, 174, 96));
        MainGUI.styleButton(billButton, new Color(230, 126, 34));
        MainGUI.styleButton(backButton, new Color(41, 128, 185));

        JLabel totalLabel = new JLabel("Total Amount: Tk. 0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 17));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        final int[] total = {0};

        addButton.addActionListener(e -> {

            try {

                String selectedFood =
                    (String) foodList.getSelectedItem();

                int price = Integer.parseInt(
                    selectedFood.substring(
                        selectedFood.lastIndexOf("-") + 1
                    ).trim()
                );

                int quantity = Integer.parseInt(
                    quantityField.getText()
                );

                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(
                        frame, "Quantity must be greater than zero!"
                    );
                    return;
                }

                int amount = price * quantity;

                total[0] += amount;

                totalLabel.setText(
                    "Total Amount: Tk. " + total[0]
                );

                JOptionPane.showMessageDialog(
                    frame, "Food Added Successfully!"
                );

                quantityField.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    frame, "Please enter a valid quantity!"
                );
            }
        });

        billButton.addActionListener(e -> {

            if (total[0] == 0) {

                JOptionPane.showMessageDialog(
                    frame, "Please add food to cart first!"
                );

            } else {

                new BillGUI().showBill(total[0]);
            }
        });

        backButton.addActionListener(e -> {
            frame.dispose();
        });

        panel.add(heading);
        panel.add(Box.createVerticalStrut(30));

        panel.add(foodLabel);
        panel.add(foodList);
        panel.add(Box.createVerticalStrut(20));

        panel.add(quantityLabel);
        panel.add(quantityField);
        panel.add(Box.createVerticalStrut(25));

        panel.add(addButton);
        panel.add(Box.createVerticalStrut(20));

        panel.add(totalLabel);
        panel.add(Box.createVerticalStrut(20));

        panel.add(billButton);
        panel.add(Box.createVerticalStrut(15));

        panel.add(backButton);

        frame.add(panel);
        frame.setVisible(true);
    }
}

