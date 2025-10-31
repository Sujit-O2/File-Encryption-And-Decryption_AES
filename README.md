🔒 Java File Encryption & Decryption App

A simple yet powerful Java Swing-based file encryption and decryption tool using AES (Advanced Encryption Standard).
It allows you to securely encrypt and decrypt any type of file (text, images, videos, documents, etc.) with a password of your choice.

🧠 Features

✅ Encrypt any file (text, image, video, etc.) using AES
✅ Decrypt encrypted files with the correct password
✅ Protects against wrong passwords during decryption
✅ User-friendly GUI (using JFileChooser and JOptionPane)
✅ Handles large files efficiently (reads in chunks)

🛠️ Tech Stack

Language: Java (JDK 25 recommended)

Libraries: javax.crypto, java.security, javax.swing

IDE Supported: Visual Studio Code, IntelliJ IDEA, Eclipse

Executable Format: Runnable JAR file (no setup needed)

🚀 How to Run

You don’t need to compile anything — just run the provided JAR file.

🧩 Steps:

Make sure Java (JDK 17 or higher) is installed on your system.
You can verify by running:

java -version


Download the provided file:

FileEncryptionApp.jar


Open a terminal (or Command Prompt) in the folder containing the JAR.

Run the app with:

java -jar FileEncryptionApp.jar


The GUI window will open — now you can encrypt or decrypt files easily.

💡 You can also double-click the JAR file on most systems if Java is properly installed.

🧩 Example Use Case

Select a file → enter password → encrypt 🔐

To decrypt, select the encrypted file → enter same password → decrypt 🔓

⚠️ Notes
Encrypted files can only be decrypted with the same password.
