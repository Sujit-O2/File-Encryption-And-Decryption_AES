import java.io.File;
import javax.crypto.SecretKey;
import javax.swing.*;
import java.awt.*;

public class FileEncryption {
    private String secret;

    public FileEncryption() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Select a file to encrypt:");
            int result = chooser.showOpenDialog(null);

            if (result != JFileChooser.APPROVE_OPTION) {
                JOptionPane.showMessageDialog(null, "No file selected.");
                return;
            }

            File file = chooser.getSelectedFile();
            showPasswordDialog(file);

            if (secret == null || secret.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Encryption cancelled — no password provided!");
                return;
            }

            SecretKey ss = Encryption.GetSecretKey(secret);
            File encryptedFile = new File(file.getParent(), file.getName() + ".enc");

            String resultMsg = Encryption.Emcrypt(file, encryptedFile, ss);
            JOptionPane.showMessageDialog(null,resultMsg + "\nSaved as: " + encryptedFile.getAbsolutePath());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error during encryption: " + e.getMessage());
        }
    }

    private void showPasswordDialog(File file) {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
        panel.setPreferredSize(new Dimension(300, 100));

        JLabel nameLabel = new JLabel("File: " + file.getName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel passwordLabel = new JLabel("Enter Password:");
        JPasswordField passwordField = new JPasswordField();

        panel.add(nameLabel);
        panel.add(passwordLabel);
        panel.add(passwordField);

        int option = JOptionPane.showConfirmDialog(
                null, panel, "Enter Password",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {
            secret = new String(passwordField.getPassword()).trim();
            if (secret.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Password cannot be empty!");
            } else {
                JOptionPane.showMessageDialog(null, "Password set successfully!");
                System.out.println("Selected File: " + file.getAbsolutePath());
                System.out.println("Password: " + secret);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Operation cancelled.");
        }
    }
}
