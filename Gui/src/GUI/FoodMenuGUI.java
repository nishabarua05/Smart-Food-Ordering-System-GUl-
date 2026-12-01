
package GUI;

import javax.swing.*;
import java.awt.*;

public class FoodMenuGUI {

    public void showFoodMenu() {

        JFrame frame = new JFrame("Food Menu");
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        JLabel heading = new JLabel("FOOD MENU");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(new Color(20, 33, 61));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Choose Your Favorite Food");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] foods = {
            "Burger - Tk. 250",
            "Pizza - Tk. 500",
            "Sandwich - Tk. 150",
            "Pasta - Tk. 300",
            "Fried Chicken - Tk. 200"
        };

        JComboBox<String> foodList = new JComboBox<>(foods);
        foodList.setMaximumSize(new Dimension(350, 40));
        foodList.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton orderButton = new JButton("NEXT - ORDER");
        JButton backButton = new JButton("BACK");

        MainGUI.styleButton(orderButton, new Color(230, 126, 34));
        MainGUI.styleButton(backButton, new Color(41, 128, 185));

        panel.add(heading);
        panel.add(Box.createVerticalStrut(15));
        panel.add(subtitle);
        panel.add(Box.createVerticalStrut(35));
        panel.add(foodList);
        panel.add(Box.createVerticalStrut(35));
        panel.add(orderButton);
        panel.add(Box.createVerticalStrut(15));
        panel.add(backButton);

        orderButton.addActionListener(e -> {
            String selectedFood = (String) foodList.getSelectedItem();

            JOptionPane.showMessageDialog(frame,
                "Selected Food: " + selectedFood);

            new OrderingSystemGUI().showOrderingSystem();
        });

        backButton.addActionListener(e -> {
            frame.dispose();
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}

