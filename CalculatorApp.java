
import javafx.application.Application;
//import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
//import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.event.*;


public class CalculatorApp extends Application {

    double firstNumber;
    String operator;

    public static void main(String[] args)
    {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage)
    {
        primaryStage.setTitle("calculator");

        //buttons
        Button b1 = new Button("1");
        Button b2 = new Button("2");
        Button b3 = new Button("3");
        Button b4 = new Button("4");
        Button b5 = new Button("5");
        Button b6 = new Button("6");
        Button b7 = new Button("7");
        Button b8 = new Button("8");
        Button b9 = new Button("9");
        Button b0 = new Button("0");


        //other buttons for symbols
        Button bp = new Button("+");
        Button bs = new Button("-");
        Button bm = new Button("*");
        Button bd = new Button("/");
        Button be = new Button("=");
        Button bc = new Button("clear");

        //grid to space out buttons
        //grid/scene
        GridPane grid = new GridPane();
        //Scene scene = new Scene(grid, 400, 300);
        grid.setHgap(10);
        grid.setVgap(10);

        //text fields
        TextField textFieldO = new TextField();
        TextField textFieldA = new TextField();
        textFieldA.setEditable(false);

        //button placements (x,y)

        grid.add(b1, 0, 0);
        grid.add(b2, 1, 0);
        grid.add(b3, 2, 0);
        grid.add(b4, 3, 0);
        grid.add(b5, 4, 0);
        grid.add(b6, 5, 0);
        grid.add(b7, 6, 0);
        grid.add(b8, 7, 0);
        grid.add(b9, 8, 0);
        grid.add(b0, 9, 0);

        //symbol buttons, under
        grid.add(bp, 0, 1);
        grid.add(bs, 1, 1);
        grid.add(bm, 2, 1);
        grid.add(bd, 3, 1);
        grid.add(be, 5, 1);
        grid.add(bc, 9, 1);

        //output for equation, under is answer
        //another grid for equation and answer
        HBox bbox = new HBox(10,textFieldO, textFieldA);

        VBox root = new VBox(20, grid, bbox);

        Scene scene = new Scene(root, 400, 150);

        // code that reads all the digits and puts them into one string

        scene.addEventFilter(ActionEvent.ACTION, event -> {

            if (event.getTarget() instanceof Button) {

                Button pressed = (Button) event.getTarget();
                String value = pressed.getText();

                if (value.equals("clear")) {
                    textFieldO.clear();
                    textFieldA.clear();
                    firstNumber = 0;
                    operator = "";
                }

                else if (value.equals("=")) {

                    String equation = textFieldO.getText();
                    int operatorIndex = -1;

                    for (int i = 1; i < equation.length(); i++) {
                        char c = equation.charAt(i);

                        if (c == '+' || c == '-' || c == '*' || c == '/') {
                            operatorIndex = i;
                            break;
                        }
                    }

                    if (operatorIndex != -1) {

                        firstNumber = Double.parseDouble(
                            equation.substring(0, operatorIndex).trim()
                        );

                        operator = equation.substring(
                            operatorIndex, operatorIndex + 1
                        );

                        double secondNumber = Double.parseDouble(
                            equation.substring(operatorIndex + 1).trim()
                        );

                        double answer = 0;

                        if (operator.equals("+")) {
                            answer = firstNumber + secondNumber;
                        }
                        else if (operator.equals("-")) {
                            answer = firstNumber - secondNumber;
                        }
                        else if (operator.equals("*")) {
                            answer = firstNumber * secondNumber;
                        }
                        else if (operator.equals("/")) {

                            if (secondNumber == 0) {
                                textFieldA.setText("Cannot divide by zero");
                                return;
                            }

                            answer = firstNumber / secondNumber;
                        }

                        textFieldA.setText(String.valueOf(answer));
                    }
                }

                else {
                    textFieldO.appendText(value);
                }
            }
        });

        primaryStage.setScene(scene);

        primaryStage.show();
    }
}
