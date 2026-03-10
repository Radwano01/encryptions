

public class CaesarCipher {

    private static final int SALT = 3;
    public String encrypt(String message){
        StringBuilder encryptedMessage = new StringBuilder();

        for(char c : message.toCharArray()){
            if(c >= 'A' && c <= 'Z'){
                encryptedMessage.append((char)((c - 'A' + SALT) % 26 + 'A'));
            } else if(c >= 'a' && c <= 'z'){
                encryptedMessage.append((char)((c - 'a' + SALT) % 26 + 'a'));
            } else {
                encryptedMessage.append(c);
            }
        }

        return encryptedMessage.toString();
    }

    public String decrypt(String message, int salt){
        if(salt == -1) {
            salt = SALT;
        }
        StringBuilder decryptedMessage = new StringBuilder();

        for(char c : message.toCharArray()){
            if(c >= 'A' && c <= 'Z'){
                decryptedMessage.append((char)((c - 'A' - salt + 26) % 26 + 'A'));
            } else if(c >= 'a' && c <= 'z'){
                decryptedMessage.append((char)((c - 'a' - salt + 26) % 26 + 'a'));
            } else {
                decryptedMessage.append(c);
            }
        }

        return decryptedMessage.toString();
    }

    public void decryptWithoutSALT(String message){
        for(int salt = 0; salt < 26; salt++){
            String decryptedMessage =  decrypt(message, salt);
            System.out.println("salt: " + salt + " message: " + decryptedMessage);
        }
    }
}
