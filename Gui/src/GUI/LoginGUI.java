
package GUI;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Scanner;

public class LoginGUI {

    public void showLogin() {

        JFrame frame = new JFrame("User Login");

        frame.setSize(450, 350);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);
        panel.setLayout(null);

        JLabel title = new JLabel("User Login");

        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(20, 33, 61));
        title.setBounds(145, 25, 200, 40);

        JLabel userLabel = new JLabel("Username:");

        userLabel.setBounds(55, 100, 100, 30);

        JTextField usernameField = new JTextField();

        usernameField.setBounds(155, 100, 220, 30);

        JLabel passLabel = new JLabel("Password:");

        passLabel.setBounds(55, 155, 100, 30);

        JPasswordField passwordField = new JPasswordField();

        passwordField.setBounds(155, 155, 220, 30);

        JButton loginButton = new JButton("Login");

        loginButton.setBounds(55, 225, 100, 35);

        JButton forgotButton = new JButton("Forgot Password");

        forgotButton.setBounds(165, 225, 145, 35);

        JButton backButton = new JButton("Back");

        backButton.setBounds(320, 225, 80, 35);

        loginButton.setBackground(new Color(41, 128, 185));
        loginButton.setForeground(Color.WHITE);

        forgotButton.setBackground(new Color(230, 126, 34));
        forgotButton.setForeground(Color.WHITE);

        backButton.setBackground(new Color(192, 57, 43));
        backButton.setForeground(Color.WHITE);

        panel.add(title);
        panel.add(userLabel);
        panel.add(usernameField);
        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(forgotButton);
        panel.add(backButton);

        // Login Button Action
        loginButton.addActionListener(e -> {

            String username = usernameField.getText();

            String password =
                    new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    frame, "Please enter username and password!"
                );

                return;
            }

            try {

                File file = new File("users.txt");

                if (!file.exists()) {

                    JOptionPane.showMessageDialog(
                        frame, "No registered user found!"
                    );

                    return;
                }

                Scanner reader = new Scanner(file);

                boolean loginSuccess = false;

                while (reader.hasNextLine()) {

                    String line = reader.nextLine();

                    String[] data = line.split(":", 2);

                    if (data.length == 2 &&
                        data[0].equals(username) &&
                        data[1].equals(password)) {

                        loginSuccess = true;
                        break;
                    }
                }

                reader.close();

                if (loginSuccess) {

                    JOptionPane.showMessageDialog(
                        frame, "Login Successful!"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        frame, "Invalid Username or Password!"
                    );
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                    frame, "Login Failed!"
                );
            }
        });

        // Forgot Password Button
        forgotButton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                frame,
                "Forgot Password feature will be added soon!"
            );
        });

        // Back Button
        backButton.addActionListener(e -> {

            frame.dispose();
        });

        frame.add(panel);

        frame.setVisible(true);
    }
}

