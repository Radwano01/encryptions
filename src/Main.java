

public static void main(String[] args) {
    String message = "message";
    CaesarCipher caesarCipher = new CaesarCipher();
    String encryptedMessage = caesarCipher.encrypt(message);
    caesarCipher.decryptWithoutSALT(encryptedMessage);
}

