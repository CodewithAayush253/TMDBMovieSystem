import javax.swing.*;
import java.awt.*;

public class MovieUI extends JFrame {

    private JTextField genreField;
    private JTextArea resultArea;
    private JButton recommendButton;

    public MovieUI() {

        setTitle("TMDB Movie Recommendation System");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top panel with better layout
        JPanel topPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel label = new JLabel("Enter movie genre:");
        genreField = new JTextField(15);
        recommendButton = new JButton("Recommend");

        gbc.gridx = 0;
        gbc.gridy = 0;
        topPanel.add(label, gbc);

        gbc.gridx = 1;
        topPanel.add(genreField, gbc);

        gbc.gridx = 2;
        topPanel.add(recommendButton, gbc);

        // Result area
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button Action
        recommendButton.addActionListener(e -> {
            String genre = genreField.getText().trim();
            if (genre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a genre!");
                return;
            }
            resultArea.setText(TMDBService.getMovieRecommendations(genre));
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MovieUI().setVisible(true));
    }
}
