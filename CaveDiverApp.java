/*
 * Alexander Morey
 * 2217 Java Software Dev 2
 * Midterm Project - Cave Diver
 * March 15, 2026
 */

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Main application class for the game.
 */
public class CaveDiverApp
{
    /**
     * Main method to start the game.
     * @param args command line arguments
     */
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Cave Diver");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Cave cave = new Cave();
        CavePanel panel = new CavePanel(cave);
        frame.add(panel, BorderLayout.CENTER);

        JLabel label = new JLabel("Enter diver depth rating and press Escape");
        frame.add(label, BorderLayout.NORTH);

        JPanel controls = new JPanel();

        JLabel depthLabel = new JLabel("Depth Rating:");
        JTextField depthField = new JTextField(5);

        JButton escapeButton = new JButton("Escape");
        JButton newCaveButton = new JButton("New Cave");

        controls.add(depthLabel);
        controls.add(depthField);
        controls.add(escapeButton);
        controls.add(newCaveButton);
        frame.add(controls, BorderLayout.SOUTH);

        /**
         * Action listener for the escape button.
         */
        escapeButton.addActionListener(e -> 
        {
            try
            {
                int depth = Integer.parseInt(depthField.getText());

                boolean success = cave.findEscapeRoute(depth);
                if (!success)
                {
                    JOptionPane.showMessageDialog(frame, "No escape route found.");
                }
                panel.repaint();
                depthField.setText("");
            }
            catch (NumberFormatException ex)
            {
                JOptionPane.showMessageDialog(frame, "Please enter a valid integer for depth rating.");
                depthField.setText("");
            }
        });

        /**
         * Action listener for the new cave button.
         */
        newCaveButton.addActionListener(e -> 
        {
            cave.newCave();
            panel.repaint();
            depthField.setText("");
        });

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}