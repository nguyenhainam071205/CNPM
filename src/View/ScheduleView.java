package View;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class ScheduleView extends JFrame {
    private static final int EMPTY_ROW_COUNT = 8;
    private final JButton btnArrangePairing = new JButton("Sắp xếp cặp thi đấu");
    private final DefaultTableModel rankingTableModel;

    public ScheduleView() {
        setTitle("Sắp xếp cặp thi đấu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel("Trang sắp xếp cặp thi đấu", SwingConstants.CENTER);
        lblTitle.setFont(lblTitle.getFont().deriveFont(Font.BOLD, 22f));

        JPanel headerPanel = new JPanel(new BorderLayout(0, 12));
        headerPanel.add(lblTitle, BorderLayout.CENTER);

        rankingTableModel = new DefaultTableModel(new Object[]{
                "Số thứ tự",
                "Tên kỳ thủ",
                "Năm sinh",
                "Quốc tịch",
                "Tổng điểm",
                "Tổng điểm đối thủ đã gặp",
                "Hệ số Elo tức thời"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable rankingTable = new JTable(rankingTableModel);
        rankingTable.setRowHeight(24);
        JScrollPane rankingScrollPane = new JScrollPane(rankingTable);
        rankingScrollPane.setBorder(BorderFactory.createTitledBorder("Bảng xếp hạng tạm thời"));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnArrangePairing.setPreferredSize(new Dimension(180, 34));
        bottomPanel.add(btnArrangePairing);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(rankingScrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setPreferredSize(new Dimension(1080, 480));
        setRankingData(new Object[0][0]);
        pack();
        setLocationRelativeTo(null);
    }


    public void addArrangePairingListener(ActionListener listener) {
        btnArrangePairing.addActionListener(listener);
    }

    public void setRankingData(Object[][] rows) {
        rankingTableModel.setRowCount(0);
        if (rows == null || rows.length == 0) {
            for (int i = 0; i < EMPTY_ROW_COUNT; i++) {
                rankingTableModel.addRow(new Object[rankingTableModel.getColumnCount()]);
            }
            return;
        }
        for (Object[] row : rows) {
            rankingTableModel.addRow(row);
        }
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}


