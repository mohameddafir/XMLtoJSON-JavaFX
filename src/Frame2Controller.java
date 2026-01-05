import java.io.File;
import java.io.FileWriter;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class Frame2Controller {

    @FXML
    private TextArea txtarea;
    private boolean isjson=false;

    void setData(List<String> lines) {
        txtarea.clear();
        for (String line : lines) {
            txtarea.appendText(line+"\n");
        }
    }


    @FXML
    void jsonbtn(ActionEvent event) {
        if (isjson==false) {
            XmlJson obj =new XmlJson();
            String xmlString=txtarea.getText();
            String jsoString=obj.auto_convert(xmlString);
            isjson=true;
            txtarea.clear();
            txtarea.setText(jsoString);
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Operation");
            alert.setHeaderText(null);
            alert.setContentText("The selected element is already a JSON file.");
            alert.showAndWait();
        }
        
    }

    @FXML
    void cancelbtn(ActionEvent event) {
        Stage window=(Stage)txtarea.getScene().getWindow();
        window.close();
    }

    @FXML
    void savebtn(ActionEvent event) {
        if (isjson==false) {
            XmlJson obj =new XmlJson();
            String xmlString=txtarea.getText();
            String jsoString=obj.auto_convert(xmlString);
            isjson=true;
            txtarea.clear();
            txtarea.setText(jsoString);
        }
        String filecont=txtarea.getText();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save JSON File");
        fileChooser.getExtensionFilters().add(
        new FileChooser.ExtensionFilter("JSON Files", "*.json"));
        Stage window=(Stage)txtarea.getScene().getWindow();
        File file = fileChooser.showSaveDialog(window);

        if (file != null) {
            try {
                FileWriter writer = new FileWriter(file);
                writer.write(filecont);
                writer.close();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText(null);
                alert.setContentText("File saved successfully!");
                alert.showAndWait();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    

}
