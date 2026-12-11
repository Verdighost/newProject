// package Users;

// import com.password4j.Hash;
// import com.password4j.Password;

// public class PasswordChecker {
//     public static String hashPassword(String plainTextPassword) {
//         Hash hash = Password.hash(plainTextPassword)
//                             .addRandomSalt()
//                             .withArgon2();
//         return hash.getResult(); // Store this string in your database
//     }

//     // 2. Verifying a login attempt
//     public static boolean verifyPassword(String plainTextPassword, String storedHash) {
//         return Password.check(plainTextPassword, storedHash)
//                        .withArgon2();
//     }
// }
