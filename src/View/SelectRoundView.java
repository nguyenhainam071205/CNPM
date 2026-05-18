package View;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class SelectRoundView extends JFrame {
    private final JComboBox<String> cbRound = new JComboBox<>();
    private final JButton btnOpenSchedule = new JButton("Tiếp tục");
    private final JButton btnCancel = new JButton("Cancel");

    public SelectRoundView() {
        setTitle("Chọn vòng đấu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 18));
        mainPanel.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel lblTitle = new JLabel("Chọn vòng đấu", SwingConstants.CENTER);
        lblTitle.setFont(lblTitle.getFont().deriveFont(Font.BOLD, 22f));

        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        selectionPanel.add(new JLabel("Vòng đấu:"));
        cbRound.setPreferredSize(new Dimension(260, 32));
        selectionPanel.add(cbRound);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        selectionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        centerPanel.add(lblTitle);
        centerPanel.add(Box.createVerticalStrut(18));
        centerPanel.add(selectionPanel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnOpenSchedule.setPreferredSize(new Dimension(120, 36));
        btnCancel.setPreferredSize(new Dimension(120, 36));
        buttonPanel.add(btnOpenSchedule);
        buttonPanel.add(btnCancel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setPreferredSize(new Dimension(520, 260));
        pack();
        setLocationRelativeTo(null);
    }

    public void setRounds(String[] rounds) {
        cbRound.setModel(new DefaultComboBoxModel<>(rounds));
    }

    public int getSelectedRound() {
        int selectedIndex = cbRound.getSelectedIndex();
        return Math.max(selectedIndex, 0);
    }

    public void addOpenScheduleListener(ActionListener listener) {
        btnOpenSchedule.addActionListener(listener);
    }

    public void addCancelListener(ActionListener listener) {
        btnCancel.addActionListener(listener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}

