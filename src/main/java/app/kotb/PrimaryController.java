package app.kotb;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PrimaryController {

    @FXML private TextField usernameField;
    @FXML private TextField serverField;
    @FXML private ToggleButton darkToggle;

    @FXML
    private void initialize() {
        darkToggle.setSelected(App.isDarkMode());
    }

    @FXML
    private void connect() {
        if(usernameField.getText().isEmpty()) return;
        UserSession.username = usernameField.getText();
        try {
            App.setRoot("secondary");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void toggleDark() {
        App.toggleDarkMode();
        darkToggle.setSelected(App.isDarkMode());
    }
}
