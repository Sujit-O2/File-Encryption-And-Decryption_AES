import javax.swing.*;
import java.awt.*;
public class ChoseDialog extends JFrame {

    public ChoseDialog() {
        setTitle("Choose Option");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);
        setResizable(false);
        

        // Background panel
        JPanel panel = new JPanel();
        panel.setBackground(new Color(40, 44, 52));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        // Title Label
        JLabel title = new JLabel("Choose an Option", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        gbc.gridy = 0;
        panel.add(title, gbc);

        // Encrypt Button
        JButton btnEncrypt = createButton("Encrypt File", new Color(52, 152, 219));
        gbc.gridy = 1;
        panel.add(btnEncrypt, gbc);

        // Decrypt Button
        JButton btnDecrypt = createButton("Decrypt File", new Color(46, 204, 113));
        gbc.gridy = 2;
        panel.add(btnDecrypt, gbc);

        // Button actions
        btnEncrypt.addActionListener(e ->{
            try {
                new FileEncryption();
                
            } catch (Exception e1) {

                e1.printStackTrace();
            }
        });
        btnDecrypt.addActionListener(e -> {
            try {
                new FileDecryption();

            } catch (Exception e1) {

                e1.printStackTrace();
            }
        });

        add(panel);
        setVisible(true);
    }

    // Helper method to create styled buttons
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createLineBorder(color.darker(), 2, true)); // rounded border
        return button;
    }

}
