
package GUI;

import javax.swing.*;
import java.awt.*;

public class MainGUI {

    public static void main(String[] args) {

        // Create the main window
        JFrame frame = new JFrame("Smart Food Ordering System");

        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        // Load background image
        ImageIcon backgroundImage =
                new ImageIcon("GUI/food-background.png");

        // Create background panel
        JPanel background = new JPanel() {

            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                if (backgroundImage.getIconWidth() > 0) {

                    g.drawImage(backgroundImage.getImage(),
                            0, 0, getWidth(), getHeight(), this);

                } else {

                    g.setColor(new Color(20, 33, 61));
                    g.fillRect(0, 0, getWidth(), getHeight());
                }

                // Dark overlay
                g.setColor(new Color(0, 0, 0, 110));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        background.setLayout(new GridBagLayout());

        // Create welcome card
        JPanel card = new JPanel();

        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(420, 400));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBorder(
                BorderFactory.createEmptyBorder(35, 40, 35, 40)
        );

        // Create heading
        JLabel heading = new JLabel("WELCOME!");

        heading.setFont(new Font("Arial", Font.BOLD, 36));
        heading.setForeground(new Color(20, 33, 61));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Create title
        JLabel title = new JLabel("Smart Food Ordering System");

        title.setFont(new Font("Arial", Font.BOLD, 19));
        title.setForeground(new Color(230, 126, 34));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Create message
        JLabel message = new JLabel(
                "Delicious Food, Happy Mood!"
        );

        message.setFont(new Font("Arial", Font.PLAIN, 15));
        message.setForeground(Color.GRAY);
        message.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Create buttons
        JButton loginButton = new JButton("LOGIN");

        JButton registerButton =
                new JButton("REGISTRATION");

        JButton orderButton =
                new JButton("FOOD ORDERING");

        JButton exitButton = new JButton("EXIT");

        // Set button designs
        styleButton(loginButton, new Color(41, 128, 185));

        styleButton(registerButton, new Color(39, 174, 96));

        styleButton(orderButton, new Color(230, 126, 34));

        styleButton(exitButton, new Color(192, 57, 43));

        // Add components to card
        card.add(heading);
        card.add(Box.createVerticalStrut(12));

        card.add(title);
        card.add(Box.createVerticalStrut(12));

        card.add(message);
        card.add(Box.createVerticalStrut(30));

        card.add(loginButton);
        card.add(Box.createVerticalStrut(15));

        card.add(registerButton);
        card.add(Box.createVerticalStrut(15));

        card.add(orderButton);
        card.add(Box.createVerticalStrut(15));

        card.add(exitButton);

        // Add card to background
        background.add(card);

        frame.add(background);

        // Login button action
        loginButton.addActionListener(e -> {
            new LoginGUI().showLogin();
        });

        // Registration button action
        registerButton.addActionListener(e -> {
            new RegistrationGUI().showRegistration();
        });

        // Food Ordering button action
        orderButton.addActionListener(e -> {
            new FoodMenuGUI().showFoodMenu();
        });

        // Exit button action
        exitButton.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to exit?",
                    "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        // Show window
        frame.setVisible(true);
    }

    // Button design method
    public static void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 14));

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setMaximumSize(new Dimension(320, 43));

        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);
    }
}
