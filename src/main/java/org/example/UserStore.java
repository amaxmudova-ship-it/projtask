package org.example;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class UserStore {

    private static final String FILE_PATH = "users.txt";
    private static final String SEPARATOR = "|";

    public static List<String[]> readAllUsers() {
        List<String[]> users = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return users;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("\\|");
                    if (parts.length == 3) {
                        users.add(new String[]{
                                parts[0].trim(),
                                parts[1].trim(),
                                parts[2].trim()
                        });
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    public static String validateLogin(String username, String password) {
        for (String[] user : readAllUsers()) {
            if (user[0].equalsIgnoreCase(username) && user[1].equals(password)) {
                return user[0]; // return actual stored username (preserves case)
            }
        }
        return null;
    }

    public static boolean usernameExists(String username) {
        for (String[] user : readAllUsers()) {
            if (user[0].equalsIgnoreCase(username)) return true;
        }
        return false;
    }

    public static boolean emailExists(String email) {
        for (String[] user : readAllUsers()) {
            if (user[2].equalsIgnoreCase(email)) return true;
        }
        return false;
    }

    public static void saveUser(String username, String password, String email) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(username + " | " + password + " | " + email);
            writer.newLine();
        }
    }
}
