package config;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtils {


    public static String hashPassword(String plainTextPassword) {
        // Gensalt padrão é 10 rodadas (log2(N)). Aumentar torna mais lento e mais seguro.
        return BCrypt.hashpw(plainTextPassword, BCrypt.gensalt());
    }

    public static boolean checkPassword(String plainTextPassword, String storedHash) {
        if (storedHash == null)
            throw new IllegalArgumentException("Hash inválido fornecido para verificação");

        return BCrypt.checkpw(plainTextPassword, storedHash);
    }
}
