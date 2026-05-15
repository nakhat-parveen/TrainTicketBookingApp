package ticketbooking.util;


import org.mindrot.jbcrypt.BCrypt;

public class UserServiceUtil {
    public static boolean checkPassword(String plainPassword, String hashPassword) {
        return BCrypt.checkpw(plainPassword, hashPassword);
    }

    public static String hashPassword(String plainPassword){
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }
}
