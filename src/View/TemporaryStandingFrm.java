package View;

import DAO.PlayerStatDAO;
import Model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TemporaryStandingFrm extends JFrame implements ActionListener {
    private final JButton btnArrangePairing = new JButton("Sắp xếp cặp thi đấu");
    private final DefaultTableModel rankingTableModel;
    private final JScrollPane rankingScrollPane;

    private List<PlayerStat> playerList;
    private Round selectRound;
    private User user;
    public TemporaryStandingFrm(Round selectRound, User user) {
        this.selectRound = selectRound;
        this.user = user;

        setTitle("Bảng xếp hạng tạm thời");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        String titleText = "Bảng xếp hạng sau vòng đấu ";
        JLabel lblTitle = new JLabel(titleText, SwingConstants.CENTER);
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
        rankingScrollPane = new JScrollPane(rankingTable);
        rankingScrollPane.setBorder(BorderFactory.createTitledBorder("Bảng xếp hạng tạm thời"));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnArrangePairing.setPreferredSize(new Dimension(180, 34));
        bottomPanel.add(btnArrangePairing);
        btnArrangePairing.addActionListener(this);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(rankingScrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setPreferredSize(new Dimension(1080, 480));
        pack();
        setLocationRelativeTo(null);

        loadTemporaryStanding();
    }

    public void loadTemporaryStanding() {
        PlayerStatDAO playerStatDAO = new PlayerStatDAO();
        playerList = playerStatDAO.getPlayerList(selectRound);

        int n = playerList.size();
        Object[][] rows = new Object[n][7];

        for(int i = 0; i < n; i++) {
            PlayerStat playerStat = playerList.get(i);

            rows[i][0] = i + 1;
            rows[i][1] = playerStat.getName();
            rows[i][2] = playerStat.getYearOfBirth();
            rows[i][3] = playerStat.getNationality();
            rows[i][4] = playerStat.getTotalScore();
            rows[i][5] = playerStat.getTotalOpponentScore();
            rows[i][6] = playerStat.getInstantEloCoefficient();
        }

        for (Object[] row : rows) {
            rankingTableModel.addRow(row);
        }
    }

    public boolean hasMet(List<PlayerStat> opponents, Player p) {
        for(Player player : opponents) {
            if(player.getId() == p.getId()) return true;
        }
        return false;
    }

    public Round autoPairing() {
        PlayerStatDAO playerStatDAO = new PlayerStatDAO();
        Set<PlayerStat> paired = new HashSet<>();
        List<Match> matchList = new ArrayList<>();
        int tableNumber = 1;

        int n = playerList.size();
        for(int i = 0; i < n; i++) {
            PlayerStat player1 = playerList.get(i);
            if(paired.contains(player1)) continue;

            List<PlayerStat> player1Opponents = playerStatDAO.getMetOpponents(player1, selectRound);
            for(int j = i + 1; j < n; j++) {
                PlayerStat player2 = playerList.get(j);
                if(paired.contains(player2)) continue;
                if(hasMet(player1Opponents, player2)) continue;

                MatchPlayer matchPlayer1 = new MatchPlayer(player1, "White");
                MatchPlayer matchPlayer2 = new MatchPlayer(player2, "Black");
                List<MatchPlayer> matchPlayerList = new ArrayList<>();
                matchPlayerList.add(matchPlayer1);
                matchPlayerList.add(matchPlayer2);

                String tableName = String.format("Bàn %02d", tableNumber);
                Match match = new Match(tableName, matchPlayerList);
                matchList.add(match);

                paired.add(player1);
                paired.add(player2);
                tableNumber++;

                break;
            }
        }

        Round nextRound = new Round(selectRound.getRoundNumber() + 1, matchList, 1);

        return nextRound;
    }

    public void BtnArrangePairingClick() {
        Round nextRound = autoPairing();
        PairingResultFrm pairingResultFrm = new PairingResultFrm(nextRound, selectRound, user);
        pairingResultFrm.setVisible(true);
        this.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnArrangePairing) {
            BtnArrangePairingClick();
        }
    }
}


