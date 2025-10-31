import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class Encryption {

    public static SecretKey GetSecretKey(String secret) throws NoSuchAlgorithmException {

//  this is  a algo rithm to read byte from String
// if digest the message in SHA-256 algo 
       MessageDigest MD=MessageDigest.getInstance("SHA-256");

//   reading String to Byte using SHA-256  algo 
       byte[]bb=MD.digest(secret.getBytes());

//  ti generate key i am using ACE algi so AES algi uses 128 bits so i recreate 16 bytes array
       bb=Arrays.copyOf(bb,16);

// SecretKeyspac is used to conver it to secret Key in algo of AES
       return new SecretKeySpec(bb,"AES");
    //     please Understand my futere self
       
    }

    public static String Emcrypt(File file, File ef, SecretKey ss) throws Exception {
        //  it is a tool  used to lock encrypt and decrypt in specific format

        Cipher cipher=Cipher.getInstance("AES");
//  it represents mode Encryption or dcryption here Encryption
// ss is the key that give the key which will show the cipher ti how to do the encryption  you can say it is key to decrypt
        cipher.init(Cipher.ENCRYPT_MODE,ss);

        //  i am reading and writhing tfrom the file inpu for read in byte for mat and output for writinh format;

        try(FileInputStream fis=new FileInputStream(file);
        FileOutputStream fos=new FileOutputStream(ef)) {

            //  we know  for exemple there are file having more size like 3 mb for ex so it takes 4kbnormal speed   4*1024 ir 64 kk faster 64*1024 
            // at once and encryptit and store it the it continues 
            byte[] kb=new byte[65536];
            int byteRead;
            while((byteRead=fis.read(kb))!=-1){

                 //here   kb byte array 0 srating position on array how many to read      
                //     but as we know AES only take 16Byte it wlii take 16 byte  at once then another 16 continues
                // if the last is small for exemple 14 byte  it will store the 14 and wait for more 2 when it gets 2 it will process it 
                // when we send large byte it will divede in 16 byte blocks internally;

                byte[] out=cipher.update(kb,0,byteRead);
                if(out!=null)fos.write(out);
            }
            //  for exemple at the end 16 byte is not there so we need to call the method thai just process it no extra byte is comming 
            byte[]finalByte=cipher.doFinal();
            if (finalByte != null) fos.write(finalByte);
            return "File encrypted successfully";
            
        } 

        



        


         
    }
    
}
