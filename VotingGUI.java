
package votingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class VotingGUI extends JFrame {
    private HashMap<String, Integer> votes = new HashMap<>();
    private boolean hasVoted = false;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextArea resultArea;

    public VotingGUI() {
        votes.put("Shehbaz Sharif", 0);
        votes.put("Bilawal Bhutto", 0);
        votes.put("Imran Khan", 0);
        votes.put("Fazlu Diesel", 0);

        setTitle("Vote for Better Pakistan");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel votingPanel = new JPanel();
        votingPanel.setLayout(new GridLayout(6, 1, 10, 10));
        votingPanel.setBackground(Color.BLACK);

        JLabel title = new JLabel("Vote for Better Pakistan", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        votingPanel.add(title);

        String[] candidates = {"Shehbaz Sharif", "Bilawal Bhutto", "Imran Khan", "Fazlu Diesel"};
        for (String candidate : candidates) {
            JButton btn = new JButton(candidate);
            btn.setBackground(Color.DARK_GRAY);
            btn.setForeground(Color.WHITE);
            btn.addActionListener(e -> vote(candidate));
            votingPanel.add(btn);
        }

        JLabel messageLabel = new JLabel("You can vote only once", SwingConstants.CENTER);
        messageLabel.setForeground(Color.LIGHT_GRAY);
        votingPanel.add(messageLabel);

        add(votingPanel, BorderLayout.NORTH);

        JPanel adminPanel = new JPanel();
        adminPanel.setLayout(new GridLayout(5, 1, 5, 5));
        adminPanel.setBackground(Color.BLACK);

        JLabel userLabel = new JLabel("Admin Username:");
        userLabel.setForeground(Color.WHITE);
        adminPanel.add(userLabel);
        usernameField = new JTextField();
        adminPanel.add(usernameField);

        JLabel passLabel = new JLabel("Admin Password:");
        passLabel.setForeground(Color.WHITE);
        adminPanel.add(passLabel);
        passwordField = new JPasswordField();
        adminPanel.add(passwordField);

        JButton closeVoteBtn = new JButton("Close Voting & Show Results");
        closeVoteBtn.setBackground(Color.GRAY);
        closeVoteBtn.setForeground(Color.BLACK);
        closeVoteBtn.addActionListener(e -> showResults());
        adminPanel.add(closeVoteBtn);

        add(adminPanel, BorderLayout.CENTER);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setBackground(Color.BLACK);
        resultArea.setForeground(Color.GREEN);
        add(resultArea, BorderLayout.SOUTH);
    }

    private void vote(String candidate) {
        if (hasVoted) {
            JOptionPane.showMessageDialog(this, "You have already voted!");
            return;
        }
        votes.put(candidate, votes.get(candidate) + 1);
        hasVoted = true;
        JOptionPane.showMessageDialog(this, "Your vote has been cast!");
    }

    private void showResults() {
        String username = usernameField.getText().trim().toLowerCase();
        String password = new String(passwordField.getPassword());

        if (!((username.equals("ahsan1") || username.equals("eeshan")) && password.equals("admin"))) {
            JOptionPane.showMessageDialog(this, "Invalid admin credentials!");
            return;
        }

        StringBuilder sb = new StringBuilder("Voting Results:\n\n");
        int maxVotes = 0;
        String winner = "";

        for (String candidate : votes.keySet()) {
            int v = votes.get(candidate);
            sb.append(candidate).append(": ").append(v).append(" votes\n");
            if (v > maxVotes) {
                maxVotes = v;
                winner = candidate;
            } else if (v == maxVotes && !winner.equals(candidate)) {
                winner += " & " + candidate;
            }
        }

        sb.append("\nWinner: ").append(winner);
        resultArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VotingGUI().setVisible(true));
    }
}
