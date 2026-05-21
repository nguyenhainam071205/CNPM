package View;

import DAO.MatchDAO;
import DAO.MatchPlayerDAO;
import DAO.RoundDAO;
import Model.Match;
import Model.MatchPlayer;
import Model.Round;
import Model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class PairingResultFrm extends JFrame implements ActionListener {
    private static final int EMPTY_ROW_COUNT = 8;
    private final JLabel lblRoundInfo = new JLabel();
    private final JLabel lblByePlayer = new JLabel("....");
    private final JButton btnSave = new JButton("Save");
    private final JButton btnCancel = new JButton("Cancel");
    private final DefaultTableModel pairingTableModel;

    private Round currentRound;
    private Round previousRound;
    private User user;

    public PairingResultFrm(Round currentRound, Round previousRound, User user) {
        this.currentRound = currentRound;
        this.previousRound = previousRound;
        this.user = user;
        
        setTitle("Kết quả sắp xếp cặp thi đấu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 16));
        mainPanel.setBorder(new EmptyBorder(16, 20, 16, 20));

        lblRoundInfo.setText("Lịch thi đấu của vòng thứ: " + currentRound.getRoundNumber());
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
        btnSave.addActionListener(this);
        btnCancel.addActionListener(this);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setPreferredSize(new Dimension(900, 700));
        pack();
        setLocationRelativeTo(null);

        loadPairingResult();
    }

    public void loadPairingResult() {
        List<Match> matchList = currentRound.getMatchList();
        int n = matchList.size();

        Object[][] rows = new Object[n][2];
        for(int i = 0; i < matchList.size(); i++) {
            Match match = matchList.get(i);
            rows[i][0] = match.getTableName();

            List<MatchPlayer> matchPlayerList = match.getMatchPlayerList();
            String player1Name = matchPlayerList.get(0).getPlayer().getName();
            String player2Name = matchPlayerList.get(1).getPlayer().getName();
            rows[i][1] = player1Name + " vs " + player2Name;
        }

        for (Object[] row : rows) {
            pairingTableModel.addRow(row);
        }
    }

    public void btnSaveClick() {
        RoundDAO roundDAO = new RoundDAO();
        roundDAO.addNewRound(currentRound);

        MatchDAO matchDAO = new MatchDAO();
        matchDAO.addNewMatchList(currentRound);

        MatchPlayerDAO matchPlayerDAO = new MatchPlayerDAO();
        for(Match match : currentRound.getMatchList()) {
            matchPlayerDAO.addNewMatchPlayerList(match);
        }

        JOptionPane.showMessageDialog(
            this,
            "Lưu thành công",
            "Thông báo",
            JOptionPane.INFORMATION_MESSAGE
        );

        ChiefArbiterHomeFrm chiefArbiterHomeFrm = new ChiefArbiterHomeFrm(user);
        chiefArbiterHomeFrm.setVisible(true);
        this.dispose();
    }

    public void btnCancelClick() {
        TemporaryStandingFrm temporaryStanding = new TemporaryStandingFrm(previousRound, user);
        temporaryStanding.setVisible(true);
        this.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnSave) {
            btnSaveClick();
        } else if(e.getSource() == btnCancel) {
            btnCancelClick();
        }
    }
}





