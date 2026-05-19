package View;

import DAO.UserDAO;
import Model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class LoginFrm extends JFrame implements ActionListener {
    private JTextField txtUsername = new JTextField(15);
    private JPasswordField txtPassword = new JPasswordField(15);
    private JButton btnLogin = new JButton("Đăng nhập");

    public LoginFrm() {
        setTitle("Chess Management - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Tạo container chính với Padding xung quanh là 20px
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Tạo khoảng cách lề

        // Panel chứa Username
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.add(new JLabel("Username:"));
        userPanel.add(txtUsername);

        // Panel chứa Password
        JPanel passPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        passPanel.add(new JLabel("Password:"));
        passPanel.add(txtPassword);

        // Panel chứa Button
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        // Thêm một chút khoảng trống phía trên nút bấm
        btnPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        btnLogin.setPreferredSize(new Dimension(100, 30));
        btnPanel.add(btnLogin);
        btnLogin.addActionListener(this);

        // Thêm các panel con vào mainPanel
        mainPanel.add(userPanel);
        mainPanel.add(passPanel);
        mainPanel.add(btnPanel);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
    }

    public String getUsername() { return txtUsername.getText(); }
    public String getPassword() { return new String(txtPassword.getPassword()); }

    public void btnLoginClick() {
        String username = getUsername();
        String password = getPassword();

        User user = new User(username, password);
        UserDAO userDAO = new UserDAO();

        boolean isSuccess = userDAO.checkLogin(user);
        if(isSuccess && user.getRole().equals("Trọng tài trưởng")) {
            ChiefArbiterHomeFrm homeFrm = new ChiefArbiterHomeFrm(user);
            homeFrm.setVisible(true);
            this.dispose();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnLogin) {
            btnLoginClick();
        }
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}