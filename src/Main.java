import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    //our frame for our java gui
    private JFrame frame;
    //our button pannel for gui
    private JPanel buttonPanel;
    private JTextArea outputArea;
    private JButton displayBtn, searchBtn, exitBtn;

    private final String states;

    public Main() {
        // Initialize states string with all 50 states
        states =
                "Alabama, Alaska, Arizona, Arkansas, California, Colorado, Connecticut, Delaware, Florida, Georgia, "
                        + "Hawaii, Idaho, Illinois, Indiana, Iowa, Kansas, Kentucky, Louisiana, Maine, Maryland, "
                        + "Massachusetts, Michigan, Minnesota, Mississippi, Missouri, Montana, Nebraska, Nevada, "
                        + "New Hampshire, New Jersey, New Mexico, New York, North Carolina, North Dakota, Ohio, "
                        + "Oklahoma, Oregon, Pennsylvania, Rhode Island, South Carolina, South Dakota, Tennessee, "
                        + "Texas, Utah, Vermont, Virginia, Washington, West Virginia, Wisconsin, Wyoming";

        // Build GUI
        frame = new JFrame("US States Text Search");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Buttons
        buttonPanel = new JPanel();
        displayBtn = new JButton("Display the text");
        searchBtn = new JButton("Search");
        exitBtn = new JButton("Exit program");

        buttonPanel.add(displayBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(exitBtn);

        // Output area
        outputArea = new JTextArea(15, 60);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        frame.add(buttonPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Listeners
        addListeners();

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addListeners() {

        // If they pick “Display the text”, show all states
        displayBtn.addActionListener((ActionEvent e) -> outputArea.setText(states));

        // Search button logic
        searchBtn.addActionListener((ActionEvent e) -> {

            // Ask the user what they want to look for
            String pattern = JOptionPane.showInputDialog(
                    frame,
                    "Enter part of a state name to search for:"
            );

            // If they canceled or typed nothing, just stop here
            if (pattern == null || pattern.isBlank()) {
                return;
            }

            // Create the BoyerMoore searcher using our full states string
            BoyerMoore bm = new BoyerMoore(states);

            // Run the search and get every matching starting index
            List<Integer> matches = bm.findAllMatchesBadCharacter(pattern);

            // No matches showed up
            if (matches.isEmpty()) {
                outputArea.setText(
                        "Pattern: \"" + pattern + "\"\nNo matches found."
                );
            }
            // At least one match, show all the positions
            else {
                outputArea.setText(
                        "Pattern: \"" + pattern + "\"\nMatches at indices (0-based):\n"
                                + matches
                );
            }
        });

        // 3) Exit program
        exitBtn.addActionListener(e -> {
            // User clicked “Exit”, close the app
            System.exit(0);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
