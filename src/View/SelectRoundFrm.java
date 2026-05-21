package View;

import DAO.RoundDAO;
import Model.Round;
import Model.User;

import java.awt.event.ActionEvent;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class SelectRoundFrm extends JFrame implements ActionListener {
    private final JComboBox<String> cbRound = new JComboBox<>();
    private final JButton btnNext = new JButton("Tiếp tục");
    private final JButton btnCancel = new JButton("Cancel");

    private User user;
    private List<Round> roundList;

    public SelectRoundFrm(User user) {
        this.user = user;

        setTitle("Chọn vòng đấu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 18));
        mainPanel.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel lblTitle = new JLabel("Chọn vòng đấu", SwingConstants.CENTER);
        lblTitle.setFont(lblTitle.getFont().deriveFont(Font.BOLD, 22f));

        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        selectionPanel.add(new JLabel("Vòng đấu:"));
        cbRound.setPreferredSize(new Dimension(260, 32));
        selectionPanel.add(cbRound);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        selectionPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(lblTitle);
        centerPanel.add(Box.createVerticalStrut(18));
        centerPanel.add(selectionPanel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnNext.setPreferredSize(new Dimension(120, 36));
        btnCancel.setPreferredSize(new Dimension(120, 36));
        buttonPanel.add(btnNext);
        btnNext.addActionListener(this);
        buttonPanel.add(btnCancel);
        btnCancel.addActionListener(this);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setPreferredSize(new Dimension(520, 260));
        pack();
        setLocationRelativeTo(null);

        loadRoundList();
    }

    public void loadRoundList() {
        RoundDAO roundDAO = new RoundDAO();
        roundList = roundDAO.getRoundList();

        int n = roundList.size();
        String[] roundNames = new String[n + 1];
        roundNames[0] = "Chưa có vòng đấu nào";
        for(int i = 1; i <= n; i++) {
            String roundName = "Vòng đấu " + roundList.get(i - 1).getRoundNumber();
            roundNames[i] = roundName;
        }

        this.cbRound.setModel(new DefaultComboBoxModel<>(roundNames));
    }
    
    public void btnNextClick() {
        int selectedIndex = this.cbRound.getSelectedIndex();
        Round selectedRound = roundList.get(selectedIndex - 1);

        TemporaryStandingFrm temporaryStandingFrm = new TemporaryStandingFrm(selectedRound, user);
        temporaryStandingFrm.setVisible(true);
        this.dispose();
    }

    public void btnCancelClick() {
        ChiefArbiterHomeFrm chiefArbiterHomeFrm = new ChiefArbiterHomeFrm(user);
        chiefArbiterHomeFrm.setVisible(false);
        this.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnNext) {
            btnNextClick();
        } else if(e.getSource() == btnCancel) {
            btnCancelClick();
        }
    }
}

