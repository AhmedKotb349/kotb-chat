package app.kotb;

import java.io.*;
import java.util.*;

public class FileStorageService {

    public static void saveChat(String msg) {
        write("chat.txt", msg);
    }

    public static void saveNote(String user, String note, String password) {
        write(user + "_notes.txt", note + "|" + password);
    }

    public static List<String> readNotes(String user, String password) {
        List<String> notes = new ArrayList<>();
        File file = new File(user + "_notes.txt");
        if (!file.exists()) return notes;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|", 2);
                if (parts.length == 1 || parts[1].isEmpty() ||
                        (password != null && password.equals(parts[1]))) {
                    notes.add(parts[0]);
                }
            }
        } catch (IOException ignored) {}
        return notes;
    }

    private static void write(String file, String data) {
        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(data + System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
