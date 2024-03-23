package lab1;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class FXMLDocumentController implements Initializable {
        
    @FXML
    private TextField task_textField;
    
    @FXML
    private Label warning;
    
    @FXML
    private CheckBox checkButton;
        
    @FXML
    private ListView<Task> listTaskView;
        
    private ObservableList<Task> tasks = FXCollections.observableArrayList();
        
    public void initialize(){
        listTaskView.setItems(tasks);
    }
        
    @FXML
    public void addTask(ActionEvent event){
            String taskName = task_textField .getText();
           if(taskName.isEmpty()){
               warning.setText("No se puede agreagar una tarea en blanco...");
           }else{
               warning.setText("Ingrese la tarea");
               Task newTask = new Task(taskName);
               tasks.add(newTask);
               listTaskView.setItems(tasks);
               task_textField.clear();
           }  
    }
    
    
    public void checkTaskSelect(ActionEvent event){
                 System.out.println("xd");
     Task taskSelected = listTaskView.getSelectionModel().getSelectedItem();
     if (taskSelected != null) {
        taskSelected.setIsComplete(true);
        Alert alert = new Alert(Alert.AlertType.INFORMATION); // Cambiado a INFORMATION
        alert.setTitle("Informacion");
        alert.setContentText("Tarea completada");
        alert.showAndWait();
        checkButton.setSelected(false);
    }
}


        @FXML
        public void deleteTask(ActionEvent event){
        Task taskSelected = listTaskView.getSelectionModel().getSelectedItem();
            if (taskSelected != null) {
                tasks.remove(taskSelected);
            }
    }

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
