package app.kotb;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class SecondaryController {

    @FXML private TextArea chatArea;
    @FXML private TextField messageField;
    @FXML private ToggleButton darkToggle;

    private ClientThread client;

    @FXML
    public void initialize() {
        // Start client thread
        client = new ClientThread(chatArea);
        new Thread(client).start();

        // Initialize dark toggle
        darkToggle.setSelected(App.isDarkMode());
    }

    @FXML
    private void sendMessage() {
        if(messageField.getText().isEmpty()) return;
        String msg = UserSession.username + ": " + messageField.getText();
        client.send(msg);
        FileStorageService.saveChat(msg);
        messageField.clear();
    }

    @FXML
    private void openNotes() throws Exception {
        App.setRoot("tertiary");
    }

    @FXML
    private void toggleDark() {
        App.toggleDarkMode();
        darkToggle.setSelected(App.isDarkMode());
    }
}
