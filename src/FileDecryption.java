import java.io.File;
import javax.crypto.SecretKey;
import javax.swing.*;
import java.awt.*;

public class FileDecryption {
    private String secret;

    public FileDecryption() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Select an encrypted (.enc) file:");
            int result = chooser.showOpenDialog(null);

            if (result != JFileChooser.APPROVE_OPTION) {
                JOptionPane.showMessageDialog(null, "No file selected.");
                return;
            }

            File encryptedFile = chooser.getSelectedFile();
            showPasswordDialog(encryptedFile);

            if (secret == null || secret.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Decryption cancelled — no password provided!");
                return;
            }

            SecretKey ss = Encryption.GetSecretKey(secret);
            String originalName = encryptedFile.getName().replaceFirst("\\.enc$", "");
            File decryptedFile = new File(encryptedFile.getParent(), originalName);

            try {
                String msg = Decryption.Decrypt(encryptedFile, decryptedFile, ss);
                JOptionPane.showMessageDialog(null, "✅ " + msg + "\nSaved as: " + decryptedFile.getAbsolutePath());

            } catch (javax.crypto.BadPaddingException e) {
                // Wrong password case
                decryptedFile.delete();
                JOptionPane.showMessageDialog(null, "Wrong password! Decryption failed.");

            } catch (Exception e) {
                decryptedFile.delete();
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unexpected error: " + e.getMessage());
        }
    }

    private void showPasswordDialog(File file) {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
        panel.setPreferredSize(new Dimension(300, 100));

        JLabel name = new JLabel("File: " + file.getName());
        name.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel password = new JLabel("Enter Password:");
        JPasswordField passwordField = new JPasswordField();

        panel.add(name);
        panel.add(password);
        panel.add(passwordField);

        int option = JOptionPane.showConfirmDialog(
                null, panel, "Enter Password",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {
            secret = new String(passwordField.getPassword());
            if (secret.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Password cannot be empty!");
            }
        } else {
            JOptionPane.showMessageDialog(null, " Operation cancelled.");
        }
    }
}
