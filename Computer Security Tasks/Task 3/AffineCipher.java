import java.util.Scanner;

public class AffineCipher {

    // --------------------------
    // 1. Calculate GCD
    // --------------------------
    public int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // --------------------------
    // 2. Check if 'a' is coprime with 26
    // --------------------------
    public boolean isCoprime(int a) {
        return gcd(a, 26) == 1;
    }

    // --------------------------
    // 3. Find modular inverse of (a mod 26) in range [1, 25]
    // --------------------------
    public int modInverse(int a) {
        int aMod = ((a % 26) + 26) % 26;
        for (int x = 1; x < 26; x++) {
            if ((aMod * x) % 26 == 1) {
                return x;
            }
        }
        return -1;
    }

    // --------------------------
    // 4. Encrypt text using C = (a * P + b) % 26
    // --------------------------
    public String encrypt(String text, int a, int b) {
        String cipher = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            int p = ch - 'A'; // Convert letter (A=0, B=1, ..., Z=25)
            int c = (a * p + b) % 26;
            cipher += (char) (c + 'A');
        }

        return cipher;
    }

    // --------------------------
    // 5. Decrypt text using P = (a^-1 * (C - b + 26)) % 26
    // --------------------------
    public String decrypt(String text, int a, int b) {
        int aInv = modInverse(a);
        String plainText = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            int c = ch - 'A'; // Convert cipher letter (A=0, B=1, ..., Z=25)
            // Add +26 after (c - b) to avoid negative values before modulo 26
            int p = (aInv * ((c - b) + 26)) % 26;
            plainText += (char) (p + 'A');
        }

        return plainText;
    }

    // --------------------------
    // Main / Run
    // --------------------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AffineCipher ac = new AffineCipher();

        // Step 1: Choose Encryption or Decryption
        System.out.print("Enter 1 for Encryption, 2 for Decryption: ");
        int choice = sc.nextInt();

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid choice!");
            sc.close();
            return;
        }

        // Step 2: Enter keys and check if 'a' is coprime with 26 before encryption/decryption
        System.out.println("Enter The two keys (a,b) each in a new line:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (!ac.isCoprime(a)) {
            System.out.println("Error: 'a' is not coprime with 26 (not valid)");
            sc.close();
            return;
        }

        // Step 3: Run Encryption or Decryption
        if (choice == 1) {
            System.out.print("Enter UpperCase text to encrypt, without spaces: ");
            String plainText = sc.next();
            String encrypted = ac.encrypt(plainText, a, b);
            System.out.println("Encrypted = " + encrypted);
        } else if (choice == 2) {
            System.out.print("Enter UpperCase text to decrypt, without spaces: ");
            String cipherText = sc.next();
            String decrypted = ac.decrypt(cipherText, a, b);
            System.out.println("Decrypted = " + decrypted);
        }

        sc.close();
    }
}