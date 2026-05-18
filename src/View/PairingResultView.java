package View;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class PairingResultView extends JFrame {
    private static final int EMPTY_ROW_COUNT = 8;
    private final JLabel lblRoundInfo = new JLabel();
    private final JLabel lblByePlayer = new JLabel("....");
    private final JButton btnSave = new JButton("Save");
    private final JButton btnCancel = new JButton("Cancel");
    private final DefaultTableModel pairingTableModel;

    public PairingResultView() {
        setTitle("Kết quả sắp xếp cặp thi đấu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 16));
        mainPanel.setBorder(new EmptyBorder(16, 20, 16, 20));

        lblRoundInfo.setText("Lịch thi đấu của vòng thứ: ....");
        lblRoundInfo.setFont(new Font("Serif", Font.PLAIN, 30));

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        lblRoundInfo.setAlignmentX(Component.LEFT_ALIGNMENT);
        headerPanel.add(lblRoundInfo);

        pairingTableModel = new DefaultTableModel(new Object[]{"Số bàn", "Tên cặp đấu"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tblPairing = new JTable(pairingTableModel);
        Font tableFont = tblPairing.getFont();
        tblPairing.setRowHeight(24);
        tblPairing.getColumnModel().getColumn(0).setPreferredWidth(120);
        tblPairing.getColumnModel().getColumn(1).setPreferredWidth(620);

        JScrollPane pairingScrollPane = new JScrollPane(tblPairing);
        pairingScrollPane.setPreferredSize(new Dimension(760, 180));

        JPanel byePanel = new JPanel(new GridLayout(1, 2));
        byePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JLabel lblByeTitle = new JLabel("Người được nghỉ vòng này:");
        lblByeTitle.setBorder(new EmptyBorder(10, 12, 10, 12));
        lblByeTitle.setFont(tableFont);
        lblByePlayer.setBorder(new EmptyBorder(10, 12, 10, 12));
        lblByePlayer.setFont(tableFont);

        byePanel.add(lblByeTitle);
        byePanel.add(lblByePlayer);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 10));
        centerPanel.add(pairingScrollPane, BorderLayout.CENTER);
        centerPanel.add(byePanel, BorderLayout.SOUTH);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnSave.setPreferredSize(new Dimension(110, 36));
        btnSave.setFont(new Font("Serif", Font.PLAIN, 18));
        btnCancel.setPreferredSize(new Dimension(110, 36));
        btnCancel.setFont(new Font("Serif", Font.PLAIN, 18));
        footerPanel.add(btnSave);
        footerPanel.add(btnCancel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setPreferredSize(new Dimension(900, 700));
        pack();
        setLocationRelativeTo(null);
    }

    public void setRoundInfo(int round) {
        lblRoundInfo.setText("Lịch thi đấu của vòng thứ: " + round);
    }

    public void setPairings(Object[][] rows) {
        pairingTableModel.setRowCount(0);
        if (rows == null || rows.length == 0) {
            for (int i = 0; i < EMPTY_ROW_COUNT; i++) {
                pairingTableModel.addRow(new Object[pairingTableModel.getColumnCount()]);
            }
            return;
        }
        for (Object[] row : rows) {
            pairingTableModel.addRow(row);
        }
    }

    public void setByePlayer(String byePlayer) {
        lblByePlayer.setText(byePlayer);
    }

    public void addSaveListener(ActionListener listener) {
        btnSave.addActionListener(listener);
    }

    public void addCancelListener(ActionListener listener) {
        btnCancel.addActionListener(listener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}





