package app.kotb;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class TertiaryController {

    @FXML private TextArea notesArea;
    @FXML private TextArea noteInput;
    @FXML private PasswordField passwordField;
    @FXML private TextField otherUserField;
    @FXML private TextField otherPasswordField;
    @FXML private ToggleButton darkToggle;

    
    @FXML
    public void initialize() {
        loadMyNotes();
        darkToggle.setSelected(App.isDarkMode());
    }

    @FXML
    private void saveNote() {
        FileStorageService.saveNote(
                UserSession.username,
                noteInput.getText(),
                passwordField.getText()
        );
        noteInput.clear();
        passwordField.clear();
        loadMyNotes();
    }

    private void loadMyNotes() {
        List<String> notes = FileStorageService.readNotes(
                UserSession.username, null);
        notesArea.setText(String.join("\n", notes));
    }

    @FXML
    private void loadNotes() {
        List<String> notes = FileStorageService.readNotes(
                otherUserField.getText(),
                otherPasswordField.getText());
        notesArea.setText(String.join("\n", notes));
    }

    @FXML
    private void back() throws Exception {
        App.setRoot("secondary");
    }
    
    @FXML
    private void toggleDark() {
        App.toggleDarkMode();
        darkToggle.setSelected(App.isDarkMode());
    }
}
