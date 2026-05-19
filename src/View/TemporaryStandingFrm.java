package View;

import DAO.PlayerDAO;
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

    private Round selectedRound;

    public TemporaryStandingFrm(Round selectedRound) {
        this.selectedRound = selectedRound;

        setTitle("Bảng xếp hạng tạm thời");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        String titleText = "Bảng xếp hạng sau vòng đấu " + selectedRound.getRoundNumber();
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
        loadLeaderboard(selectedRound);
        pack();
        setLocationRelativeTo(null);
    }

    private void loadLeaderboard(Round selectedRound) {
        PlayerStatDAO playerStatDAO = new PlayerStatDAO();
        List<PlayerStat> playerStats = playerStatDAO.getPlayerList(selectedRound);

        Object[][] rows = new Object[playerStats.size()][7];
        for (int i = 0; i < playerStats.size(); i++) {
            PlayerStat ps = playerStats.get(i);
            rows[i][0] = i + 1;
            rows[i][1] = ps.getName();
            rows[i][2] = ps.getYearOfBirth();
            rows[i][3] = ps.getNationality();
            rows[i][4] = ps.getTotalScore();
            rows[i][5] = ps.getTotalOpponentScore();
            rows[i][6] = ps.getInstantEloCoefficient();
        }
        setRankingData(rows);
    }

    public void setRankingData(Object[][] rows) {
        for (Object[] row : rows) {
            rankingTableModel.addRow(row);
        }
    }

    public boolean hasMet(List<Player> opponents, Player p) {
        for(Player player : opponents) {
            if(player.getId() == p.getId()) return true;
        }
        return false;
    }

    public Round autoPairing(Round selectedRound) {
        PlayerDAO playerDAO = new PlayerDAO();
        PlayerStatDAO playerStatDAO = new PlayerStatDAO();
        List<PlayerStat> temporaryStanding = playerStatDAO.getPlayerList(selectedRound);

        Set<Player> paired = new HashSet<Player>();
        List<Match> newMatchList = new ArrayList<Match>();
        int tableName = 1;
        
        int n = temporaryStanding.size();
        for(int i = 0; i < n; i++) {
            PlayerStat player1 = temporaryStanding.get(i);
            if(paired.contains(player1)) continue;

            List<Player> player1Opponents = playerDAO.getMetOpponents(player1, selectedRound);
            for(int j = i + 1; j < n; j++) {
                PlayerStat player2 = temporaryStanding.get(j);
                if(paired.contains(player2)) continue;
                if(hasMet(player1Opponents, player2)) continue;

                MatchPlayer mp1 = new MatchPlayer(player1, "White");
                MatchPlayer mp2 = new MatchPlayer(player2, "Black");
                List<MatchPlayer> matchPlayerList = new ArrayList<MatchPlayer>();
                matchPlayerList.add(mp1);
                matchPlayerList.add(mp2);

                Match match = new Match();
                match.setTableName("Bàn " + tableName);
                tableName++;
                match.setMatchPlayerList(matchPlayerList);

                newMatchList.add(match);
                paired.add(player1);
                paired.add(player2);
                break;
            }
        }

        Round nextRound = new Round();
        nextRound.setRoundNumber(selectedRound.getRoundNumber() + 1);
        nextRound.setSeasonID(selectedRound.getSeasonID());
        nextRound.setMatchList(newMatchList);

        return nextRound;
    }

    public void BtnArrangePairingClick() {
        Round nextRound = autoPairing(selectedRound);
        PairingResultFrm pairingResultFrm = new PairingResultFrm(selectedRound, nextRound);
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


