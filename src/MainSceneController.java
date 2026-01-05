import java.io.File;
import java.nio.file.Files;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class MainSceneController {

    @FXML
    private Button btnuplod;


    @FXML
    void btnUploadFile(ActionEvent event) {
        try {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select XML File");
            fileChooser.getExtensionFilters().add( new FileChooser.ExtensionFilter("XML Files", "*.xml") );
            Stage stage = (Stage) btnuplod.getScene().getWindow();
            File file = fileChooser.showOpenDialog(stage);
            if (file!=null) {
                List<String> lines = Files.readAllLines(file.toPath());
                
                FXMLLoader loader = new FXMLLoader(getClass().getResource("Frame2.fxml"));
                Parent root = loader.load();
                
                Frame2Controller controller =loader.getController();
                controller.setData(lines);
                
                Stage filewindow = new Stage();
                filewindow.setTitle(file.getName());
                filewindow.setScene(new Scene(root));
                filewindow.setResizable(false);
                filewindow.show();
            } else {
                System.out.println("you need to select a file");
            }
            } catch (Exception e) {
                System.out.println("catch :" +e.getMessage());
            }
    }

    @FXML
    void txtjsonbtn(ActionEvent event)throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Frame2.fxml"));
        Parent root = loader.load();
        Stage Textwindow = new Stage();
        Textwindow.setTitle("Text To Json");
        Textwindow.setScene(new Scene(root));
        Textwindow.setResizable(false);
        Textwindow.show();
    }
}
