package com.example.course;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MainController {
    public TabPane tabs;
    public Tab lab3;
    public Tab lab2;
    public Tab lab1;
    public Tab lab4;
    public TextArea result_lab1;
    public Button calculateBtn;
    public Button calculateBtn2;
    public ComboBox movementChoice;
    public TextField fromField;
    public TextField toField;
    public TextArea textAreaSource;
    public Label pathToDictLabel;
    public Button calculateBtn3;
    public TextArea lab3ResultArea;
    public Button selectPathBtn;
    public Button calculateBtn4;
    public TextArea lab4ResultArea;
    private String pathToDict;
    private Boolean dictLoaded = false;
    @FXML
    private void onClickLab1Btn() {
        String from = fromField.getText().trim();
        String to = toField.getText().trim();
        String movement = movementChoice.getValue().toString();

        if (from.isEmpty() || to.isEmpty()) {
            result_lab1.setText("Пожалуйста, заполните оба поля: 'Откуда' и 'Куда'.");
            return;
        }

        int choice = switch (movement) {
            case "Пешком" -> 1;
            case "На лошади" -> 2;
            case "Полет" -> 3;
            case "Ползать" -> 4;
            case "Плыть" -> 5;
            default -> 1;
        };

        String result = lab01.move(choice, from, to);
        result_lab1.setText(result);
    }

    private final Lab1 lab01 = new Lab1();

    @FXML
    public void initialize() {
        movementChoice.getItems().addAll(
                "Пешком",
                "На лошади",
                "Полет",
                "Ползать",
                "Плыть"
        );

        movementChoice.setValue("Пешком");
    }
    @FXML
    private TextField processorNameField;

    @FXML
    private TextArea lab2ResultArea;

    Translator translator = new Translator();

    @FXML
    private void onExecuteLab2Click() {
        lab2ResultArea.clear();
        String name = processorNameField.getText().trim();

        if (name.isEmpty()) {
            lab2ResultArea.setText("Введите имя процессора!");
            return;
        }
        Executor.execute(name, msg -> lab2ResultArea.appendText(msg + "\n"));
    }
    @FXML
    private void onClickSelectFile() {
        lab3ResultArea.clear();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Выберите файл словаря");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );

        Window window = tabs.getScene().getWindow();
        File selectedFile = fileChooser.showOpenDialog(window);

        if (selectedFile != null) {
         pathToDict = selectedFile.getAbsolutePath();
         pathToDictLabel.setText("Выбран словарь: " + pathToDict);
         try {
             translator.loadDictionary(pathToDict);
             dictLoaded = true;
         }
         catch (Translator.InvalidFileFormatException | Translator.FileReadException e) {
             lab3ResultArea.setText(e.getMessage());
             dictLoaded = false;
         }
        } else {
            pathToDictLabel.setText("Файл не выбран.");
        }
    }
    public void onClickLab3Btn(){
        if(dictLoaded){
            lab3ResultArea.setText(translator.translate(textAreaSource.getText()));
        }else{
            lab3ResultArea.setText("Словарь не загружен!");
        }

    }

    public void onExecuteLab4Click() {
        lab4ResultArea.clear();

        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<String> strings = Arrays.asList("hello", "world", "java");
        int[] array = {1, 3, 4, 6, 7, 8};
        List<String> emptyStrings = Collections.emptyList();
        List<Integer> emptyNumbers = Collections.emptyList();

        StringBuilder sb = new StringBuilder();

        sb.append("Среднее значение списка ").append(numbers)
                .append(": ").append(StreamApiMethods.average(numbers)).append("\n");
        sb.append("Среднее значение пустого списка: ")
                .append(StreamApiMethods.average(emptyNumbers)).append("\n\n");

        sb.append("Верхний регистр с префиксом для ").append(strings)
                .append(": ").append(StreamApiMethods.toUpperCaseWithPrefix(strings)).append("\n");
        sb.append("Верхний регистр с префиксом для пустого списка: ")
                .append(StreamApiMethods.toUpperCaseWithPrefix(emptyStrings)).append("\n\n");

        sb.append("Квадраты уникальных элементов в ").append(numbers)
                .append(": ").append(StreamApiMethods.squaresOfUniqueElements(numbers)).append("\n");
        sb.append("Квадраты уникальных элементов в пустом списке: ")
                .append(StreamApiMethods.squaresOfUniqueElements(emptyNumbers)).append("\n\n");

        try {
            sb.append("Последний элемент коллекции ").append(strings)
                    .append(": ").append(StreamApiMethods.lastElement(strings)).append("\n");
            sb.append("Последний элемент пустой коллекции: ")
                    .append(StreamApiMethods.lastElement(emptyStrings)).append("\n");
        } catch (EmptyCollectionException e) {
            sb.append("Ошибка: ").append(e.getMessage()).append("\n");
        }

        sb.append("\nСумма чётных чисел в ").append(Arrays.toString(array))
                .append(": ").append(StreamApiMethods.sumOfEvenNumbers(array)).append("\n");
        sb.append("Сумма чётных чисел в пустом массиве: ")
                .append(StreamApiMethods.sumOfEvenNumbers(new int[]{})).append("\n\n");

        sb.append("Преобразование строк в map из ").append(strings)
                .append(": ").append(StreamApiMethods.stringsToMap(strings)).append("\n");
        sb.append("Преобразование строк в map из пустого списка: ")
                .append(StreamApiMethods.stringsToMap(emptyStrings)).append("\n");

        lab4ResultArea.setText(sb.toString());
    }
}
