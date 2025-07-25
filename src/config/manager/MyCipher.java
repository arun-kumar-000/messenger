/**
 * Developed by Sukhpal Saini
 *
 * @MDI Production Planner
 */
package config.manager;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;

/**
 *
 * @author Amit
 */
public class MyCipher {

	/**
	 * This method is used to encrypt a String and returns the encrypted byte array
	 *
	 * @param toBeEncrypted String which is to be encrypted
	 * @return byte array which is encrypted
	 */
	public static byte[] encryptMyString(String toBeEncrypted) {
		byte[] textEncrypted = null;
		try {
			byte[] keyBytes = "1234567890amitkumar".getBytes("ASCII");
			DESedeKeySpec keySpec = new DESedeKeySpec(keyBytes);
			SecretKeyFactory factory = SecretKeyFactory.getInstance("DESede");
			SecretKey key = factory.generateSecret(keySpec);

			Cipher cipher = Cipher.getInstance("DESede");
			cipher.init(Cipher.ENCRYPT_MODE, key);

			// sensitive information
			byte[] byteArrayToBeEncrypted = toBeEncrypted.getBytes();

			// Encrypt the text
			textEncrypted = cipher.doFinal(byteArrayToBeEncrypted);
			return textEncrypted;
		} catch (Exception e) {
//            System.out.println("Error encrypting");
		}
		return textEncrypted;
	}

	/**
	 * This method is used to decrypt the encrypted byte array
	 *
	 * @param toBeDecrypted byte array which is to decrypted
	 * @return byte array which is decrypted
	 */
	public static byte[] decyptMyBytesToString(byte[] toBeDecrypted) {
		byte[] textDecrypted = null;
		try {
			byte[] keyBytes = "1234567890amitkumar".getBytes("ASCII");
			DESedeKeySpec keySpec = new DESedeKeySpec(keyBytes);
			SecretKeyFactory factory = SecretKeyFactory.getInstance("DESede");
			SecretKey key = factory.generateSecret(keySpec);

			Cipher cipher = Cipher.getInstance("DESede");

			// Initialize the same cipher for decryption
			cipher.init(Cipher.DECRYPT_MODE, key);

			// Decrypt the text
			textDecrypted = cipher.doFinal(toBeDecrypted);

//            System.out.println("Text Decryted : " + new String(textDecrypted));
			return textDecrypted;
		} catch (Exception ex) {
			Logger.getLogger(MyCipher.class.getName()).log(Level.SEVERE, null, ex);
		}
		return textDecrypted;
	}
}
