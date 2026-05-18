package View;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class ChiefArbiterHomeFrm extends JFrame {
    private final JLabel lblFullName;
    private final JButton btnSchedule = new JButton("Schedule");
    private final JButton btnCancel = new JButton("Cancel");

    public ChiefArbiterHomeFrm(String fullName) {
        setTitle("Chief Arbiter Home");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel lblHeader = new JLabel("Chief Arbiter Home", SwingConstants.CENTER);
        lblHeader.setFont(lblHeader.getFont().deriveFont(Font.BOLD, 24f));

        lblFullName = new JLabel("Full name: " + fullName, SwingConstants.CENTER);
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
        buttonPanel.add(btnCancel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setPreferredSize(new Dimension(520, 300));
        pack();
        setLocationRelativeTo(null);
    }

    public void addScheduleListener(ActionListener listener) {
        btnSchedule.addActionListener(listener);
    }

    public void addCancelListener(ActionListener listener) {
        btnCancel.addActionListener(listener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
