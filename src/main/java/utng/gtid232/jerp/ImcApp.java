package utng.gtid232.jerp;

// Importamos todo lo que vamos a usar de JavaFX
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Heredamos de Application porque es una aplicación JavaFX
public class ImcApp extends Application {

    // Campos donde el usuario escribirá datos
    private TextField txtNombre;
    private TextField txtPeso;
    private TextField txtAltura;

    // Labels para mostrar resultados
    private Label lblImc;
    private Label lblCategoria;

    // Barra que mostrará visualmente el IMC
    private ProgressBar pbImc;

    // Este método se ejecuta cuando inicia la aplicación
    @Override
    public void start(Stage stage) {

        // Título principal de la aplicación
        Label lblTitulo = new Label("Calculadora de IMC — UTNG");

        // Le aplicamos la clase CSS llamada lbl-titulo
        lblTitulo.getStyleClass().add("lbl-titulo");

        // Campo para escribir el nombre
        txtNombre = new TextField();
        txtNombre.getStyleClass().add("text-field");

        // Campo para escribir el peso
        txtPeso = new TextField();
        txtPeso.getStyleClass().add("text-field");

        // Campo para escribir la altura
        txtAltura = new TextField();
        txtAltura.getStyleClass().add("text-field");

        // GridPane = una especie de tabla para acomodar controles
        GridPane grid = new GridPane();

        // Espacio horizontal entre elementos
        grid.setHgap(10);

        // Espacio vertical entre elementos
        grid.setVgap(10);

        // Fila 0
        grid.add(new Label("Nombre:"), 0, 0);
        grid.add(txtNombre, 1, 0);

        // Fila 1
        grid.add(new Label("Peso (kg):"), 0, 1);
        grid.add(txtPeso, 1, 1);

        // Fila 2
        grid.add(new Label("Altura (m):"), 0, 2);
        grid.add(txtAltura, 1, 2);

        // Botón para calcular IMC
        Button btnCalcular = new Button("Calcular IMC");

        // Hace que el botón pueda crecer
        btnCalcular.setMaxWidth(Double.MAX_VALUE);

        // Clase CSS
        btnCalcular.getStyleClass().add("btn-primary");

        // Cuando se haga clic ejecuta calcularImc()
        btnCalcular.setOnAction(e -> calcularImc());

        // Botón para limpiar
        Button btnLimpiar = new Button("Limpiar");

        btnLimpiar.setMaxWidth(Double.MAX_VALUE);

        // Clase CSS
        btnLimpiar.getStyleClass().add("btn-secondary");

        // Cuando se haga clic ejecuta limpiarCampos()
        btnLimpiar.setOnAction(e -> limpiarCampos());

        // HBox = acomoda elementos horizontalmente
        HBox hbBotones = new HBox(8, btnCalcular, btnLimpiar);

        // Permite que los botones ocupen espacio disponible
        HBox.setHgrow(btnCalcular, Priority.ALWAYS);
        HBox.setHgrow(btnLimpiar, Priority.ALWAYS);

        // Label donde aparecerá el resultado del IMC
        lblImc = new Label("IMC: --");

        // Clase CSS
        lblImc.getStyleClass().add("lbl-resultado");

        // Label donde aparecerá la categoría
        lblCategoria = new Label("");

        // Barra de progreso iniciando en 0
        pbImc = new ProgressBar(0.0);

        // VBox = acomoda elementos verticalmente
        VBox root = new VBox(
                12,          // separación entre elementos
                lblTitulo,
                grid,
                hbBotones,
                lblImc,
                lblCategoria,
                pbImc
        );

        // Margen interno de 24 píxeles
        root.setPadding(new Insets(24));

        // Creamos la ventana de 400x480
        Scene scene = new Scene(root, 400, 480);

        // Cargamos el archivo CSS
        scene.getStylesheets().add(
                getClass().getResource("/styles.css").toExternalForm()
        );

        // Título de la ventana
        stage.setTitle("UTNG — Calculadora IMC");

        // Colocamos la escena dentro de la ventana
        stage.setScene(scene);

        // Mostramos la ventana
        stage.show();
    }

    // Método que calcula el IMC
    private void calcularImc() {

        // Obtenemos lo que escribió el usuario
        String nombre = txtNombre.getText();
        String pesoTexto = txtPeso.getText();
        String alturaTexto = txtAltura.getText();

        // Validamos que no estén vacíos
        if (nombre.isEmpty() || pesoTexto.isEmpty() || alturaTexto.isEmpty()) {

            // Mostramos alerta
            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Advertencia");
            alerta.setHeaderText(null);
            alerta.setContentText("Todos los campos son obligatorios.");

            alerta.showAndWait();

            // Salimos del método
            return;
        }

        // Convertimos texto a número decimal
        double peso = Double.parseDouble(pesoTexto);
        double altura = Double.parseDouble(alturaTexto);

        // Fórmula del IMC
        double imc = peso / (altura * altura);

        // Mostramos el resultado con 2 decimales
        lblImc.setText(String.format("IMC: %.2f", imc));

        // Clasificación del IMC
        if (imc < 18.5) {

            lblCategoria.setText("Bajo peso");
            lblCategoria.setStyle("-fx-text-fill: blue;");

        } else if (imc < 25.0) {

            lblCategoria.setText("Normal");
            lblCategoria.setStyle("-fx-text-fill: green;");

        } else if (imc < 30.0) {

            lblCategoria.setText("Sobrepeso");
            lblCategoria.setStyle("-fx-text-fill: orange;");

        } else {

            lblCategoria.setText("Obesidad");
            lblCategoria.setStyle("-fx-text-fill: red;");
        }

        // Actualizamos la barra de progreso
        pbImc.setProgress(Math.min(imc / 40.0, 1.0));
    }

    // Método que limpia todos los controles
    private void limpiarCampos() {

        // Borra los TextField
        txtNombre.clear();
        txtPeso.clear();
        txtAltura.clear();

        // Reinicia etiquetas
        lblImc.setText("IMC: --");
        lblCategoria.setText("");

        // Reinicia barra
        pbImc.setProgress(0.0);
    }

    // Punto de inicio del programa
    public static void main(String[] args) {

        // Lanza la aplicación JavaFX
        launch(args);
    }
}