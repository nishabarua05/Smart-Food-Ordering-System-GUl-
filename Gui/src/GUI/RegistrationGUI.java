
package GUI;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class RegistrationGUI {

    public void showRegistration() {

        JFrame frame = new JFrame("User Registration");

        frame.setSize(450, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);

        JLabel title = new JLabel("Create New Account");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBounds(95, 30, 300, 35);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(55, 100, 100, 30);

        JTextField usernameField = new JTextField();
        usernameField.setBounds(160, 100, 220, 30);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(55, 150, 100, 30);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(160, 150, 220, 30);

        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setBounds(35, 200, 125, 30);

        JPasswordField confirmField = new JPasswordField();
        confirmField.setBounds(160, 200, 220, 30);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(90, 270, 120, 35);

        JButton backButton = new JButton("Back");
        backButton.setBounds(230, 270, 120, 35);

        title.setForeground(new Color(20, 33, 61));

        registerButton.setBackground(new Color(39, 174, 96));
        registerButton.setForeground(Color.WHITE);

        backButton.setBackground(new Color(41, 128, 185));
        backButton.setForeground(Color.WHITE);

        panel.add(title);
        panel.add(userLabel);
        panel.add(usernameField);
        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(confirmLabel);
        panel.add(confirmField);
        panel.add(registerButton);
        panel.add(backButton);

        // Registration button action
        registerButton.addActionListener(e -> {

            String username = usernameField.getText();

            String password =
                    new String(passwordField.getPassword());

            String confirmPassword =
                    new String(confirmField.getPassword());

            if (username.isEmpty() ||
                password.isEmpty() ||
                confirmPassword.isEmpty()) {

                JOptionPane.showMessageDialog(
                    frame, "Please fill all fields!"
                );

                return;
            }

            if (!password.equals(confirmPassword)) {

                JOptionPane.showMessageDialog(
                    frame, "Passwords do not match!"
                );

                return;
            }

            try {

                File file = new File("users.txt");

                if (file.exists()) {

                    Scanner reader = new Scanner(file);

                    while (reader.hasNextLine()) {

                        String line = reader.nextLine();

                        String[] data = line.split(":", 2);

                        if (data.length == 2 &&
                            data[0].equals(username)) {

                            reader.close();

                            JOptionPane.showMessageDialog(
                                frame, "Username already exists!"
                            );

                            return;
                        }
                    }

                    reader.close();
                }

                FileWriter writer =
                        new FileWriter("users.txt", true);

                writer.write(username + ":" + password + "\n");

                writer.close();

                JOptionPane.showMessageDialog(
                    frame, "Registration Successful!"
                );

                usernameField.setText("");
                passwordField.setText("");
                confirmField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                    frame, "Registration Failed!"
                );
            }
        });

        // Back button action
        backButton.addActionListener(e -> {
            frame.dispose();
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}

