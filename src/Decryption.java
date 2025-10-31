import java.io.File;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class Decryption{
    public static String Decrypt(File inputFile, File outputFile, SecretKey key) throws Exception {
        Cipher cipher = javax.crypto.Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);

        try (java.io.FileInputStream fis = new java.io.FileInputStream(inputFile);
             java.io.FileOutputStream fos = new java.io.FileOutputStream(outputFile)) {

            byte[] buffer = new byte[65536];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null) fos.write(output);
            }
            byte[] outputBytes = cipher.doFinal();
            if (outputBytes != null) fos.write(outputBytes);
        }
        return "File decrypted successfully";
    }
}