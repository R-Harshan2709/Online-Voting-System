import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

public class OnlineVotingSystem extends JFrame {

    // Predefined VoterID and Password
    private Map<String, String> voters = new HashMap<>();
    private Map<String, Boolean> hasVoted = new HashMap<>();

    // Candidates and vote count
    private Map<String, Integer> candidates = new HashMap<>();

    private String currentVoter = null;

    private CardLayout cardLayout;
    private JPanel mainPanel;

    public OnlineVotingSystem() {

        // Predefined Voters (VoterID → Password)
        voters.put("V1001", "111");
        voters.put("V1002", "222");
        voters.put("V1003", "333");

        hasVoted.put("V1001", false);
        hasVoted.put("V1002", false);
        hasVoted.put("V1003", false);

        // Candidates
        candidates.put("Candidate A", 0);
        candidates.put("Candidate B", 0);
        candidates.put("Candidate C", 0);

        setTitle("Online Voting System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginPanel(), "Login");
        mainPanel.add(createVotePanel(), "Vote");
        mainPanel.add(createResultPanel(), "Result");

        add(mainPanel);
        cardLayout.show(mainPanel, "Login");
    }

    private JPanel createLoginPanel() {

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel idLabel = new JLabel("Voter ID:");
        JTextField idField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        loginButton.setBackground(Color.GREEN);

        loginButton.addActionListener(e -> {

            String voterID = idField.getText();
            String password = new String(passField.getPassword());

            if (voters.containsKey(voterID) && voters.get(voterID).equals(password)) {

                if (hasVoted.get(voterID)) {
                    JOptionPane.showMessageDialog(this, "You have already voted!");
                } else {
                    currentVoter = voterID;
                    cardLayout.show(mainPanel, "Vote");
                }

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Voter ID or Password!");
            }
        });

        panel.add(idLabel);
        panel.add(idField);
        panel.add(passLabel);
        panel.add(passField);
        panel.add(new JLabel());
        panel.add(loginButton);

        return panel;
    }

    private JPanel createVotePanel() {

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        for (String name : candidates.keySet()) {

            JButton voteButton = new JButton("Vote for " + name);
            voteButton.setBackground(new Color((int)(Math.random() * 0x1000000)));

            voteButton.addActionListener(e -> {
                candidates.put(name, candidates.get(name) + 1);
                hasVoted.put(currentVoter, true);
                JOptionPane.showMessageDialog(this, "Vote Submitted Successfully!");
                cardLayout.show(mainPanel, "Result");
            });

            panel.add(voteButton);
        }

        return panel;
    }

    private JPanel createResultPanel() {

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);

        JButton showButton = new JButton("Show Results");
        showButton.setBackground(Color.ORANGE);

        showButton.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            for (String name : candidates.keySet()) {
                sb.append(name)
                        .append(" : ")
                        .append(candidates.get(name))
                        .append(" votes\n");
            }
            resultArea.setText(sb.toString());
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(Color.RED);
        logoutButton.addActionListener(e -> cardLayout.show(mainPanel, "Login"));

        panel.add(showButton);
        panel.add(new JScrollPane(resultArea));
        panel.add(logoutButton);

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            OnlineVotingSystem app = new OnlineVotingSystem();
            app.setVisible(true);
        });
    }
}
