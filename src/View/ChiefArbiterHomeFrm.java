package View;

import Model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class ChiefArbiterHomeFrm extends JFrame implements ActionListener {
    private final JLabel lblFullName;
    private final JButton btnSchedule = new JButton("Schedule");
    private final JButton btnCancel = new JButton("Cancel");

    private User user;

    public ChiefArbiterHomeFrm(User user) {
        this.user = user;

        setTitle("Chief Arbiter Home");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel lblHeader = new JLabel("Chief Arbiter Home", SwingConstants.CENTER);
        lblHeader.setFont(lblHeader.getFont().deriveFont(Font.BOLD, 24f));

        lblFullName = new JLabel("Full name: " + user.getFullname(), SwingConstants.CENTER);
        lblFullName.setFont(lblFullName.getFont().deriveFont(Font.PLAIN, 16f));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        lblHeader.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblFullName.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(lblHeader);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(lblFullName);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnSchedule.setPreferredSize(new Dimension(120, 36));
        btnCancel.setPreferredSize(new Dimension(120, 36));
        buttonPanel.add(btnSchedule);
        btnSchedule.addActionListener(this);
        buttonPanel.add(btnCancel);
        btnCancel.addActionListener(this);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setPreferredSize(new Dimension(520, 300));
        pack();
        setLocationRelativeTo(null);
    }

    public void btnScheduleClick() {
        SelectRoundFrm selectRoundFrm = new SelectRoundFrm(user);
        selectRoundFrm.setVisible(true);
        this.dispose();
    }

    public void btnCancelClick() {
        LoginFrm loginFrm = new LoginFrm();
        loginFrm.setVisible(true);
        this.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnSchedule) {
            btnScheduleClick();
        } else if(e.getSource() == btnCancel) {
            btnCancelClick();
        }
    }
}
