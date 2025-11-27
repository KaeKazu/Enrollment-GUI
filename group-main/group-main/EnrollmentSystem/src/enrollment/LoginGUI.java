/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enrollment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginGUI extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginBtn;

    private final String USER = "admin";
    private final String PASS = "admin";

    public LoginGUI() {
        setTitle("Log In - Enrollment System");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        BackgroundPanel bg = new BackgroundPanel();
        bg.setLayout(null);
        add(bg);

        JLabel title = new JLabel("LOG IN - ENROLLMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        title.setBounds(50, 20, 350, 30);
        title.setForeground(new Color(255, 180, 180));
        bg.add(title);

        JLabel userLbl = new JLabel("USERNAME :");
        userLbl.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        userLbl.setForeground(new Color(255, 140, 140));
        userLbl.setBounds(50, 80, 150, 30);
        bg.add(userLbl);

        userField = new RoundedTextField();
        userField.setBounds(200, 80, 200, 30);
        userField.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        bg.add(userField);

        JLabel passLbl = new JLabel("PASSWORD :");
        passLbl.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        passLbl.setForeground(new Color(255, 140, 140));
        passLbl.setBounds(50, 130, 150, 30);
        bg.add(passLbl);

        passField = new RoundedPasswordField();
        passField.setBounds(200, 130, 200, 30);
        passField.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        bg.add(passField);

        loginBtn = new JButton("LOGIN");
        loginBtn.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        loginBtn.setFocusPainted(false);
        loginBtn.setBounds(300, 190, 100, 35);
        loginBtn.setBackground(new Color(255, 200, 200));
        loginBtn.setBorder(BorderFactory.createLineBorder(new Color(255, 160, 160), 2, true));
        bg.add(loginBtn);

        loginBtn.addActionListener(e -> doLogin());
        passField.addActionListener(e -> doLogin());
    }

    private void doLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword());

        if (u.equals(USER) && p.equals(PASS)) {
            SwingUtilities.invokeLater(() -> {
                EnrollmentGUI gui = new EnrollmentGUI();
                gui.setVisible(true);
            });
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    class BackgroundPanel extends JPanel {
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setPaint(new GradientPaint(0, 0, new Color(255, 230, 230), 0, getHeight(), new Color(255, 200, 200)));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(new Color(255, 180, 180));
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(10, 10, getWidth() - 20, getHeight() - 20, 25, 25);
        }
    }

    class RoundedTextField extends JTextField {
        RoundedTextField() {
            setOpaque(false);
        }
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            super.paintComponent(g);
        }
        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(new Color(255, 140, 140));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
        }
    }

    class RoundedPasswordField extends JPasswordField {
        RoundedPasswordField() {
            setOpaque(false);
        }
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            super.paintComponent(g);
        }
        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(new Color(255, 140, 140));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginGUI gui = new LoginGUI();
            gui.setVisible(true);
        });
    }
}