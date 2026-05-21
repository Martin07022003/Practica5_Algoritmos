import javafx.application.Application;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.*;
import java.io.*;

public class SortingApp extends Application {
    private TableView<Videojuego> tabla = new TableView<>();
    private BarChart<String, Number> grafica;
    private ComboBox<String> selectorColumna = new ComboBox<>();
    private ComboBox<String> selectorAlgoritmo = new ComboBox<>();
    private TextArea areaResultados = new TextArea();
    private List<Videojuego> registrosDatos = new ArrayList<>();

    @Override
    public void start(Stage stage) {
        cargarDatosCSV("games.csv");

        TableColumn<Videojuego, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        TableColumn<Videojuego, String> colTit = new TableColumn<>("Titulo");
        colTit.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        TableColumn<Videojuego, String> colFech = new TableColumn<>("Release Date");
        colFech.setCellValueFactory(new PropertyValueFactory<>("fechaLanzamiento"));
        TableColumn<Videojuego, String> colEq = new TableColumn<>("Team");
        colEq.setCellValueFactory(new PropertyValueFactory<>("equipo"));
        TableColumn<Videojuego, Double> colRat = new TableColumn<>("Rating");
        colRat.setCellValueFactory(new PropertyValueFactory<>("rating"));
        TableColumn<Videojuego, String> colList = new TableColumn<>("Times Listed");
        colList.setCellValueFactory(new PropertyValueFactory<>("timesListed"));
        TableColumn<Videojuego, String> colRevN = new TableColumn<>("Num reviews");
        colRevN.setCellValueFactory(new PropertyValueFactory<>("numeroReviews"));
        TableColumn<Videojuego, String> colGen = new TableColumn<>("Generos");
        colGen.setCellValueFactory(new PropertyValueFactory<>("generos"));
        TableColumn<Videojuego, Integer> colPl = new TableColumn<>("Plays");
        colPl.setCellValueFactory(new PropertyValueFactory<>("plays"));
        TableColumn<Videojuego, Integer> colPla = new TableColumn<>("Playing");
        colPla.setCellValueFactory(new PropertyValueFactory<>("playing"));
        TableColumn<Videojuego, Integer> colBack = new TableColumn<>("Backlogs");
        colBack.setCellValueFactory(new PropertyValueFactory<>("backlogs"));
        TableColumn<Videojuego, Integer> colWish = new TableColumn<>("Wishlist");
        colWish.setCellValueFactory(new PropertyValueFactory<>("wishlist"));

        tabla.getColumns().addAll(colId, colTit, colFech, colEq, colRat, colList, colRevN, colGen, colPl, colPla, colBack, colWish);
        tabla.setItems(FXCollections.observableArrayList(registrosDatos));
        tabla.setPrefHeight(260);

        selectorColumna.getItems().addAll("ID", "Titulo", "Release Date", "Team", "Rating", "Times Listed", "Num reviews", "Generos", "Plays", "Playing", "Backlogs", "Wishlist");
        selectorColumna.setValue("Plays");
        selectorAlgoritmo.getItems().addAll("QuickSort", "MergeSort", "ShellSort", "SelectionSort", "RadixSort", "Arrays.sort()", "Arrays.parallelSort()");
        selectorAlgoritmo.setValue("QuickSort");

        Button btnOrdenar = new Button("Ordenar Individual");
        Button btnCompararTodo = new Button("Comparar Todos");

        btnOrdenar.setOnAction(e -> realizarOrdenamiento());
        btnCompararTodo.setOnAction(e -> compararTodosLosAlgoritmos());

        HBox barraControl = new HBox(15, new Label("Columna:"), selectorColumna, new Label("Algoritmo:"), selectorAlgoritmo, btnOrdenar, btnCompararTodo);

        barraControl.setPadding(new Insets(10));
        barraControl.setStyle("-fx-background-color: #bbdefb; -fx-alignment: center-left;");

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        grafica = new BarChart<>(xAxis, yAxis);
        grafica.setTitle("Rendimiento de Algoritmos");
        grafica.setAnimated(false);
        grafica.setLegendVisible(false);

        areaResultados.setEditable(false);
        areaResultados.setPrefHeight(150);
        areaResultados.setStyle("-fx-font-family: 'Courier New';");

        VBox root = new VBox(10, barraControl, new Label("Registros de Videojuegos:"), tabla, grafica, areaResultados);

        root.setPadding(new Insets(15));
        root.setStyle("-fx-background-color: #e3f2fd;");

        btnOrdenar.setStyle("-fx-background-color: #0d47a1; -fx-text-fill: white; -fx-font-weight: bold;");
        btnCompararTodo.setStyle("-fx-background-color: #1565c0; -fx-text-fill: white; -fx-font-weight: bold;");

        stage.setScene(new Scene(root, 1150, 880));
        stage.setTitle("Practica 5");
        stage.show();
    }

    private void realizarOrdenamiento() {
        if (registrosDatos.isEmpty()) return;
        String columna = selectorColumna.getValue();
        String algoritmo = selectorAlgoritmo.getValue();

        Videojuego[] arreglo = registrosDatos.toArray(new Videojuego[0]);
        for (Videojuego v : arreglo) v.establecerCampoOrdenamiento(columna);

        // Restriccion para Radix Sort
        if (algoritmo.equals("RadixSort") && (columna.equals("Titulo") || columna.equals("Release Date") || columna.equals("Team") || columna.equals("Times Listed") || columna.equals("Num reviews") || columna.equals("Generos"))) {
            areaResultados.setText(" RadixSort solo funciona con columnas numericas (ID, Rating, Plays, Playing, Backlogs, Wishlist)");
            return;
        }

        // Captura del tiempo de ejecucion individual
        long tiempoInicio = System.nanoTime();
        switch (algoritmo) {
            case "QuickSort": QuickSort.sort(arreglo); break;
            case "MergeSort": MergeSort.sort(arreglo); break;
            case "ShellSort": ShellSort.sort(arreglo); break;
            case "SelectionSort": SeleccionDirecta.sort(arreglo); break;
            case "RadixSort": RadixSort.sort(arreglo, columna); break;
            case "Arrays.sort()": Arrays.sort(arreglo, Videojuego::compararCon); break;
            case "Arrays.parallelSort()": Arrays.parallelSort(arreglo, Videojuego::compararCon); break;
        }
        long tiempoFin = System.nanoTime();
        double duracion = (tiempoFin - tiempoInicio) / 1000000.0;

        ObservableList<Videojuego> listaSegura = FXCollections.observableArrayList(Arrays.asList(arreglo));
        javafx.application.Platform.runLater(() -> {
            tabla.setItems(listaSegura);
        });

        grafica.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Tiempo Registrado en ms");
        XYChart.Data<String, Number> barNode = new XYChart.Data<>(algoritmo, duracion);
        series.getData().add(barNode);
        grafica.getData().add(series);

        javafx.application.Platform.runLater(() -> {
            if (barNode.getNode() != null) {
                barNode.getNode().setStyle("-fx-bar-fill: #0d47a1;");
            }
        });

        areaResultados.setText(String.format(
                " ORDENAMIENTO INDIVIDUAL COMPLETADO\n" +
                        "========================================\n" +
                        "Algoritmo: %s | Columna: %s | Registros: %d\n" +
                        "Duracion: %.4f ms (%.6f segundos)",
                algoritmo, columna, arreglo.length, duracion, duracion / 1000.0
        ));
    }

    private void compararTodosLosAlgoritmos() {
        if (registrosDatos.isEmpty()) return;
        String columna = selectorColumna.getValue();
        StringBuilder resultados = new StringBuilder();
        resultados.append(" COMPARACION GLOBAL DE TIEMPOS\n");
        resultados.append("=========================================\n");

        String[] algoritmos = {"QuickSort", "MergeSort", "ShellSort", "SelectionSort", "Arrays.sort()", "Arrays.parallelSort()"};
        Map<String, Double> tiemposMap = new LinkedHashMap<>();

        for (String algo : algoritmos) {
            Videojuego[] arreglo = registrosDatos.toArray(new Videojuego[0]);
            for (Videojuego v : arreglo) v.establecerCampoOrdenamiento(columna);

            long tInicio = System.nanoTime();
            switch (algo) {
                case "QuickSort": QuickSort.sort(arreglo); break;
                case "MergeSort": MergeSort.sort(arreglo); break;
                case "ShellSort": ShellSort.sort(arreglo); break;
                case "SelectionSort": SeleccionDirecta.sort(arreglo); break;
                case "Arrays.sort()": Arrays.sort(arreglo, Videojuego::compararCon); break;
                case "Arrays.parallelSort()": Arrays.parallelSort(arreglo, Videojuego::compararCon); break;
            }
            double duracion = (System.nanoTime() - tInicio) / 1000000.0;
            tiemposMap.put(algo, duracion);
            resultados.append(String.format("%-25s: %8.4f ms\n", algo, duracion));
        }

        if (!columna.equals("Titulo") && !columna.equals("Release Date") && !columna.equals("Team") && !columna.equals("Times Listed") && !columna.equals("Num reviews") && !columna.equals("Generos")) {
            Videojuego[] arregloRadix = registrosDatos.toArray(new Videojuego[0]);
            long tInicio = System.nanoTime();
            RadixSort.sort(arregloRadix, columna);
            double duracion = (System.nanoTime() - tInicio) / 1000000.0;
            tiemposMap.put("RadixSort", duracion);
            resultados.append(String.format("%-25s: %8.4f ms\n", "RadixSort", duracion));
        }

        grafica.getData().clear();
        XYChart.Series<String, Number> seriesCompleta = new XYChart.Series<>();
        seriesCompleta.setName("Tiempo Registrado en ms");

        for (Map.Entry<String, Double> entry : tiemposMap.entrySet()) {
            seriesCompleta.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }
        grafica.getData().add(seriesCompleta);

        javafx.application.Platform.runLater(() -> {
            for (XYChart.Data<String, Number> data : seriesCompleta.getData()) {
                if (data.getNode() != null) {
                    data.getNode().setStyle("-fx-bar-fill: #0d47a1;");
                }
            }
        });

        areaResultados.setText(resultados.toString());
    }

    private void cargarDatosCSV(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String linea = br.readLine();
            while ((linea = br.readLine()) != null) {
                try {
                    String[] campos = linea.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                    if (campos.length >= 14) {
                        int id = Integer.parseInt(campos[0].trim());
                        String titulo = campos[1].replace("\"", "").trim();
                        String fecha = campos[2].replace("\"", "").trim();
                        String equipo = campos[3].replace("\"", "").trim();
                        double rating = campos[4].isEmpty() ? 0.0 : Double.parseDouble(campos[4].trim());
                        String timesListed = campos[5].replace("\"", "").trim();
                        String numReviews = campos[6].replace("\"", "").trim();
                        String genres = campos[7].replace("\"", "").trim();
                        int plays = parseKValue(campos[10]);
                        int playing = parseKValue(campos[11]);
                        int backlogs = parseKValue(campos[12]);
                        int wishlist = parseKValue(campos[13]);

                        registrosDatos.add(new Videojuego(id, titulo, fecha, equipo, rating, timesListed, numReviews, genres, plays, playing, backlogs, wishlist));
                    }
                } catch (Exception ex) {
                }
            }
        } catch (Exception e) {
            System.out.println("Error al abrir el archivo CSV: " + e.getMessage());
        }
    }

    private int parseKValue(String val) {
        if (val == null || val.isEmpty()) return 0;
        try {
            val = val.replace("\"", "").trim();
            if (val.contains("K")) {
                return (int) (Double.parseDouble(val.replace("K", "")) * 1000);
            }
            return Integer.parseInt(val);
        } catch (Exception e) { return 0; }
    }

    public static void main(String[] args) { launch(args); }
}