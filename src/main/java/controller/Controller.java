package cl.duoc.vertex.controller;

import cl.duoc.vertex.model.Chaqueta;
import cl.duoc.vertex.model.Pantalon;
import cl.duoc.vertex.model.Polera;
import cl.duoc.vertex.model.Poleron;
import cl.duoc.vertex.model.Prenda;
import cl.duoc.vertex.model.Proveedor;
import cl.duoc.vertex.model.ShortPrenda;
import cl.duoc.vertex.repository.PrendaRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PrendaController {
    @FXML private VBox vboxPolera;
    @FXML private VBox vboxPantalon;
    @FXML private VBox vboxShort;
    @FXML private VBox vboxPoleron;
    @FXML private VBox vboxChaqueta;
    @FXML private Label labelTitulo;
    @FXML private Label labelCodigo;
    @FXML private Label labelNombre;
    @FXML private Label labelMarca;
    @FXML private Label labelColor;
    @FXML private Label labelTalla;
    @FXML private Label labelPrecioBase;
    @FXML private Label labelFechaIngreso;
    @FXML private Label labelEstado;
    @FXML private Label labelProveedor;
    @FXML private Label labelTipo;
    @FXML private Label labelTipoManga;
    @FXML private Label labelMaterial;
    @FXML private Label labelCortePantalon;
    @FXML private Label labelCintura;
    @FXML private Label labelCorteShort;
    @FXML private Label labelLargo;
    @FXML private Label labelDiseno;
    @FXML private Label labelBolsillo;
    @FXML private Label labelCierre;
    @FXML private Label labelCaracteristica;
    @FXML private TextField textFieldCodigo;
    @FXML private TextField textFieldNombre;
    @FXML private TextField textFieldMarca;
    @FXML private TextField textFieldColor;
    @FXML private ComboBox<String> comboBoxTalla;
    @FXML private TextField textFieldPrecioBase;
    @FXML private DatePicker datePickerFechaIngreso;
    @FXML private ComboBox<String> comboBoxEstado;
    @FXML private ComboBox<Proveedor> comboBoxProveedor;
    @FXML private Button buttonNuevoProveedor;
    @FXML private ComboBox<String> comboBoxTipo;
    @FXML private ComboBox<String> comboBoxTipoManga;
    @FXML private ComboBox<String> comboBoxMaterial;
    @FXML private ComboBox<String> comboBoxCortePantalon;
    @FXML private ComboBox<String> comboBoxCintura;
    @FXML private ComboBox<String> comboBoxCorteShort;
    @FXML private ComboBox<String> comboBoxLargo;
    @FXML private ComboBox<String> comboBoxDiseno;
    @FXML private ComboBox<String> comboBoxBolsillo;
    @FXML private ComboBox<String> comboBoxCierre;
    @FXML private ComboBox<String> comboBoxCaracteristica;
    @FXML private Button buttonRegistrar;
    @FXML private Button buttonModificar;
    @FXML private Button buttonEliminar;
    @FXML private Button buttonLimpiar;
    @FXML private Button buttonBuscar;
    @FXML private Button buttonListar;
    @FXML private Label labelListadoPrendas;
    @FXML private Label labelBuscarCodigo;
    @FXML private Label labelMensaje;
    @FXML private TextField textFieldBuscarCodigo;
    @FXML private TableView<Prenda> tableViewPrendas;
    @FXML private TableColumn<Prenda,String> tableColumnCodigo;
    @FXML private TableColumn<Prenda,String> tableColumnNombre;
    @FXML private TableColumn<Prenda,String> tableColumnMarca;
    @FXML private TableColumn<Prenda,String> tableColumnColor;
    @FXML private TableColumn<Prenda,String> tableColumnTalla;
    @FXML private TableColumn<Prenda,String> tableColumnTipo;
    @FXML private TableColumn<Prenda,String> tableColumnDetalle;
    @FXML private TableColumn<Prenda,Double> tableColumnPrecioBase;
    @FXML private TableColumn<Prenda,Double> tableColumnRecargo;
    @FXML private TableColumn<Prenda,Double> tableColumnPrecioVenta;
    @FXML private TableColumn<Prenda,Date> tableColumnFechaIngreso;
    @FXML private TableColumn<Prenda,String> tableColumnEstado;
    @FXML private TableColumn<Prenda,String> tableColumnProveedor;

    private static final NumberFormat FORMATO_PESOS = NumberFormat.getCurrencyInstance(Locale.of("es", "CL"));
    private static final String DISPONIBLE = "Disponible";
    private static final String RESERVADO = "Reservado";
    private static final String VENDIDO = "Vendido";
    private ObservableList<Prenda> prendasOriginales = FXCollections.observableArrayList();
    private FilteredList<Prenda> prendasFiltradas;

    @FXML
    public void initialize(){
        cargarTabla();
        comboBoxTalla.getItems().addAll("XS", "S", "M", "L", "XL", "XXL");
        comboBoxEstado.getItems().addAll(DISPONIBLE, RESERVADO, VENDIDO);
        cargarProveedores();
        comboBoxTipo.getItems().addAll("POLERA", "PANTALON", "SHORT", "POLERON", "CHAQUETA");
        comboBoxTipoManga.getItems().addAll("Corta", "Larga", "Sin mangas");
        comboBoxMaterial.getItems().addAll("Algodón", "Poliéster", "Lino", "Mixto");
        comboBoxCortePantalon.getItems().addAll("Skinny", "Slim", "Recto", "Wide leg");
        comboBoxCintura.getItems().addAll("Baja", "Media", "Alta");
        comboBoxCorteShort.getItems().addAll("Deportivo", "Casual", "Cargo");
        comboBoxLargo.getItems().addAll("Corto", "Medio", "Largo");
        comboBoxDiseno.getItems().addAll("Liso", "Estampado", "Bordado");
        comboBoxBolsillo.getItems().addAll("Canguro", "Laterales", "Sin bolsillos");
        comboBoxCierre.getItems().addAll("Cremallera", "Botones", "Broches");
        comboBoxCaracteristica.getItems().addAll("Impermeable", "No impermeable");
        datePickerFechaIngreso.setValue(LocalDate.now());
        comboBoxEstado.setValue(DISPONIBLE);
        ocultarPaneles();
        vboxPolera.setDisable(true);
        vboxPantalon.setDisable(true);
        vboxShort.setDisable(true);
        vboxPoleron.setDisable(true);
        vboxChaqueta.setDisable(true);
        comboBoxTipo.setOnAction(event -> {
            String tipo = comboBoxTipo.getValue();
            ocultarPaneles();
            vboxPolera.setDisable(!"POLERA".equals(tipo));
            vboxPantalon.setDisable(!"PANTALON".equals(tipo));
            vboxShort.setDisable(!"SHORT".equals(tipo));
            vboxPoleron.setDisable(!"POLERON".equals(tipo));
            vboxChaqueta.setDisable(!"CHAQUETA".equals(tipo));
            if ("POLERA".equals(tipo)) {
                mostrarPanel(vboxPolera);
            } else if ("PANTALON".equals(tipo)) {
                mostrarPanel(vboxPantalon);
            } else if ("SHORT".equals(tipo)) {
                mostrarPanel(vboxShort);
            } else if ("POLERON".equals(tipo)) {
                mostrarPanel(vboxPoleron);
            } else if ("CHAQUETA".equals(tipo)) {
                mostrarPanel(vboxChaqueta);
            }
        });
        tableViewPrendas.setRowFactory(tv -> new TableRow<Prenda>() {
            @Override
            protected void updateItem(Prenda prenda, boolean empty) {
                super.updateItem(prenda, empty);
                setStyle("");
                if (empty || prenda == null) return;
                if (DISPONIBLE.equals(prenda.getEstado())) {
                    setStyle("-fx-background-color: #e8f5e9;");
                } else if (RESERVADO.equals(prenda.getEstado())) {
                    setStyle("-fx-background-color: #fff8e1;");
                } else if (VENDIDO.equals(prenda.getEstado())) {
                    setStyle("-fx-background-color: #ffebee;");
                }
            }
        });
        tableViewPrendas.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionada) -> {
            if (seleccionada != null) {
                cargarFormulario(seleccionada);
            }
        });
    }

    public void cargarTabla(){
        try {
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoIdentificador"));
            tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombrePrenda"));
            tableColumnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
            tableColumnColor.setCellValueFactory(new PropertyValueFactory<>("color"));
            tableColumnTalla.setCellValueFactory(new PropertyValueFactory<>("talla"));
            tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
            tableColumnDetalle.setCellValueFactory(celda -> new SimpleStringProperty(obtenerDetalle(celda.getValue())));
            tableColumnPrecioBase.setCellValueFactory(new PropertyValueFactory<>("precioBase"));
            tableColumnRecargo.setCellValueFactory(new PropertyValueFactory<>("recargo"));
            tableColumnPrecioVenta.setCellValueFactory(new PropertyValueFactory<>("precioVenta"));
            tableColumnFechaIngreso.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
            tableColumnEstado.setCellValueFactory(celda -> {
                return new SimpleStringProperty(celda.getValue().getEstado());
            });
            tableColumnProveedor.setCellValueFactory(new PropertyValueFactory<>("empresaProveedor"));
            formatoPesos(tableColumnPrecioBase);
            formatoPesos(tableColumnRecargo);
            formatoPesos(tableColumnPrecioVenta);
            formatoFecha(tableColumnFechaIngreso);
            prendasOriginales.setAll(new PrendaRepository().obtenerPrendas());
            if (prendasFiltradas == null) {
                prendasFiltradas = new FilteredList<>(prendasOriginales, p -> true);
                tableViewPrendas.setItems(prendasFiltradas);
                textFieldBuscarCodigo.textProperty().addListener((obs, anterior, nuevo) -> aplicarFiltro(nuevo));
            }
            aplicarFiltro(textFieldBuscarCodigo.getText());
        }catch (Exception ex){
            mostrarMensaje( ex.getMessage() );
        }
    }

    private void aplicarFiltro(String textoBusqueda) {
        if (prendasFiltradas == null) return;
        final String texto = textoBusqueda == null ? "" : textoBusqueda.trim().toLowerCase(Locale.ROOT);
        prendasFiltradas.setPredicate(prenda -> {
            if (texto.isEmpty()) return true;
            Proveedor proveedor = prenda.getProveedor();
            return contiene(prenda.getCodigoIdentificador(), texto)
                    || (proveedor != null && contiene(proveedor.getNombreProveedor(), texto))
                    || (proveedor != null && contiene(proveedor.getEmpresa(), texto))
                    || (proveedor != null && contiene(proveedor.getRut(), texto));
        });
    }

    private boolean contiene(String valor, String texto) {
        return valor != null && valor.toLowerCase(Locale.ROOT).contains(texto);
    }

    private void cargarProveedores(){
        try {
            comboBoxProveedor.getItems().setAll(new PrendaRepository().obtenerProveedores());
        } catch (Exception ex){
            mostrarMensaje( ex.getMessage() );
        }
    }

    private void formatoPesos(TableColumn<Prenda,Double> columna){
        columna.setCellFactory(col -> new TableCell<Prenda,Double>() {
            @Override
            protected void updateItem(Double valor, boolean empty) {
                super.updateItem(valor, empty);
                setText(empty || valor == null ? null : FORMATO_PESOS.format(valor));
            }
        });
    }

    private void formatoFecha(TableColumn<Prenda,Date> columna){
        columna.setCellFactory(col -> new TableCell<Prenda,Date>() {
            @Override
            protected void updateItem(Date valor, boolean empty) {
                super.updateItem(valor, empty);
                setText(empty || valor == null ? null : new SimpleDateFormat("dd-MM-yyyy").format(valor));
            }
        });
    }

    private String obtenerDetalle(Prenda p){
        List<String> datos = List.of();
        if (p instanceof Polera pl) {
            datos = List.of(pl.getTipoManga(), pl.getMaterial());
        } else if (p instanceof Pantalon pa) {
            datos = List.of(pa.getTipoCorte(), "cintura " + pa.getTipoCintura());
        } else if (p instanceof ShortPrenda sh) {
            datos = List.of(sh.getTipoCorte(), sh.getLargo());
        } else if (p instanceof Poleron po) {
            datos = List.of(po.getTipoDiseno(), po.getTipoBolsillo());
        } else if (p instanceof Chaqueta ch) {
            datos = List.of(ch.getTipoCierre(), ch.getCaracteristica());
        }
        return String.join(", ", datos);
    }

    private void ocultarPaneles(){
        vboxPolera.setVisible(false);
        vboxPolera.setManaged(false);
        vboxPantalon.setVisible(false);
        vboxPantalon.setManaged(false);
        vboxShort.setVisible(false);
        vboxShort.setManaged(false);
        vboxPoleron.setVisible(false);
        vboxPoleron.setManaged(false);
        vboxChaqueta.setVisible(false);
        vboxChaqueta.setManaged(false);
        comboBoxTipoManga.setValue(null);
        comboBoxMaterial.setValue(null);
        comboBoxCortePantalon.setValue(null);
        comboBoxCintura.setValue(null);
        comboBoxCorteShort.setValue(null);
        comboBoxLargo.setValue(null);
        comboBoxDiseno.setValue(null);
        comboBoxBolsillo.setValue(null);
        comboBoxCierre.setValue(null);
        comboBoxCaracteristica.setValue(null);
    }

    private void mostrarPanel(VBox panel){
        panel.setVisible(true);
        panel.setManaged(true);
    }

    public void limpiarFormulario(){
        textFieldCodigo.clear();
        textFieldNombre.clear();
        textFieldMarca.clear();
        textFieldColor.clear();
        comboBoxTalla.getSelectionModel().clearSelection();
        textFieldPrecioBase.clear();
        datePickerFechaIngreso.setValue(LocalDate.now());
        comboBoxEstado.setValue(DISPONIBLE);
        comboBoxProveedor.getSelectionModel().clearSelection();

        comboBoxTipo.getSelectionModel().clearSelection();
        ocultarPaneles();

        textFieldBuscarCodigo.clear();

        tableViewPrendas.getSelectionModel().clearSelection();

        labelMensaje.setText("");

        textFieldNombre.requestFocus();
    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    private void cargarFormulario(Prenda p){
        textFieldCodigo.setText( p.getCodigoIdentificador() );
        textFieldNombre.setText( p.getNombrePrenda() );
        textFieldMarca.setText( p.getMarca() );
        textFieldColor.setText( p.getColor() );
        comboBoxTalla.setValue( p.getTalla() );
        textFieldPrecioBase.setText( String.valueOf(p.getPrecioBase().intValue()) );
        datePickerFechaIngreso.setValue( p.getFechaIngreso().toInstant().atZone(ZoneId.systemDefault()).toLocalDate() );
        comboBoxEstado.setValue(p.getEstado());
        comboBoxProveedor.getItems().stream()
                .filter(pr -> pr.getRut().equals(p.getProveedor().getRut()))
                .findFirst()
                .ifPresent(comboBoxProveedor::setValue);
        if(p instanceof Polera pl){
            comboBoxTipo.setValue("POLERA");
            comboBoxTipoManga.setValue( pl.getTipoManga() );
            comboBoxMaterial.setValue( pl.getMaterial() );
        }else if(p instanceof Pantalon pa){
            comboBoxTipo.setValue("PANTALON");
            comboBoxCortePantalon.setValue( pa.getTipoCorte() );
            comboBoxCintura.setValue( pa.getTipoCintura() );
        }else if(p instanceof ShortPrenda sh){
            comboBoxTipo.setValue("SHORT");
            comboBoxCorteShort.setValue( sh.getTipoCorte() );
            comboBoxLargo.setValue( sh.getLargo() );
        }else if(p instanceof Poleron po){
            comboBoxTipo.setValue("POLERON");
            comboBoxDiseno.setValue( po.getTipoDiseno() );
            comboBoxBolsillo.setValue( po.getTipoBolsillo() );
        }else if(p instanceof Chaqueta ch){
            comboBoxTipo.setValue("CHAQUETA");
            comboBoxCierre.setValue( ch.getTipoCierre() );
            comboBoxCaracteristica.setValue( ch.getCaracteristica() );
        }
    }

    private Prenda crearPrendaDesdeFormulario(){
        if (textFieldNombre.getText().isBlank() || textFieldMarca.getText().isBlank() || textFieldColor.getText().isBlank() || comboBoxTalla.getValue() == null || textFieldPrecioBase.getText().isBlank() || datePickerFechaIngreso.getValue() == null || comboBoxEstado.getValue() == null || comboBoxProveedor.getValue() == null || comboBoxTipo.getValue() == null) {
            labelMensaje.setText("Complete todos los campos obligatorios");
            return null;
        }

        String nombre = textFieldNombre.getText().trim();
        String marca = textFieldMarca.getText().trim();
        String color = textFieldColor.getText().trim();
        String talla = comboBoxTalla.getValue();
        double precioBase;
        try {
            precioBase = Double.parseDouble(textFieldPrecioBase.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            labelMensaje.setText("El precio base debe ser un número válido");
            return null;
        }
        if (!Double.isFinite(precioBase) || precioBase <= 0) {
            labelMensaje.setText("El precio base debe ser mayor a cero");
            return null;
        }
        if (datePickerFechaIngreso.getValue().isAfter(LocalDate.now())) {
            labelMensaje.setText("La fecha de ingreso no puede ser futura");
            return null;
        }
        if (!List.of("XS", "S", "M", "L", "XL", "XXL").contains(talla)) {
            labelMensaje.setText("Seleccione una talla válida");
            return null;
        }
        String estado = comboBoxEstado.getValue();
        if (!List.of(DISPONIBLE, RESERVADO, VENDIDO).contains(estado)) {
            labelMensaje.setText("Seleccione un estado válido");
            return null;
        }
        Date fechaIngreso = Date.from(datePickerFechaIngreso.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant());
        Proveedor proveedor = comboBoxProveedor.getValue();

        String tipo = comboBoxTipo.getValue();
        if (precioBase <= 0) {
            labelMensaje.setText("El precio base debe ser mayor a cero");
            return null;
        }

        Prenda prenda;
        if (tipo.equals("POLERA")) {
            if (comboBoxTipoManga.getValue() == null || comboBoxMaterial.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de manga y el material");
                return null;
            }
            prenda = new Polera(null, nombre, marca, color, talla, precioBase, fechaIngreso, estado, comboBoxTipoManga.getValue(), comboBoxMaterial.getValue());
        } else if (tipo.equals("PANTALON")) {
            if (comboBoxCortePantalon.getValue() == null || comboBoxCintura.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de corte y el tipo de cintura");
                return null;
            }
            prenda = new Pantalon(null, nombre, marca, color, talla, precioBase, fechaIngreso, estado, comboBoxCortePantalon.getValue(), comboBoxCintura.getValue());
        } else if (tipo.equals("SHORT")) {
            if (comboBoxCorteShort.getValue() == null || comboBoxLargo.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de corte y el largo");
                return null;
            }
            prenda = new ShortPrenda(null, nombre, marca, color, talla, precioBase, fechaIngreso, estado, comboBoxCorteShort.getValue(), comboBoxLargo.getValue());
        } else if (tipo.equals("POLERON")) {
            if (comboBoxDiseno.getValue() == null || comboBoxBolsillo.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de diseño y el tipo de bolsillo");
                return null;
            }
            prenda = new Poleron(null, nombre, marca, color, talla, precioBase, fechaIngreso, estado, comboBoxDiseno.getValue(), comboBoxBolsillo.getValue());
        } else if (tipo.equals("CHAQUETA")) {
            if (comboBoxCierre.getValue() == null || comboBoxCaracteristica.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de cierre y la característica");
                return null;
            }
            prenda = new Chaqueta(null, nombre, marca, color, talla, precioBase, fechaIngreso, estado, comboBoxCierre.getValue(), comboBoxCaracteristica.getValue());
        } else {
            labelMensaje.setText("Tipo de prenda no válido");
            return null;
        }
        prenda.setProveedor(proveedor);
        return prenda;
    }

    @FXML protected void registrarPrenda() {
        try {
            Prenda prenda = crearPrendaDesdeFormulario();
            if (prenda == null) {
                return;
            }
            boolean resp = new PrendaRepository().agregarPrenda(prenda);
            if(resp){
                mostrarMensaje("PRENDA REGISTRADA");
                limpiarFormulario();
                cargarTabla();
            }else{
                mostrarMensaje("PRENDA NO REGISTRADA");
            }
        } catch (NumberFormatException e) {
            labelMensaje.setText("Ingrese valores numéricos válidos");
        } catch (IllegalArgumentException ex) {
            labelMensaje.setText(ex.getMessage());
            mostrarMensaje(ex.getMessage());
        } catch (Exception ex){
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML protected void modificarPrenda() {
        try {
            if (textFieldCodigo.getText().isBlank()) {
                labelMensaje.setText("Seleccione una prenda y complete los campos");
                return;
            }

            Prenda prenda = crearPrendaDesdeFormulario();
            if (prenda == null) {
                return;
            }
            prenda.setCodigoIdentificador(textFieldCodigo.getText());
            boolean resp = new PrendaRepository().modificarPrenda(prenda);
            if(resp){
                mostrarMensaje("PRENDA MODIFICADA");
                limpiarFormulario();
                cargarTabla();
            }else{
                mostrarMensaje("PRENDA NO MODIFICADA");
            }
        } catch (NumberFormatException e) {
            labelMensaje.setText("Ingrese valores numéricos válidos");
        } catch (IllegalArgumentException ex) {
            labelMensaje.setText(ex.getMessage());
            mostrarMensaje(ex.getMessage());
        } catch (Exception ex){
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML protected void eliminarPrenda() {
        try {
            if (textFieldCodigo.getText().isBlank()) {
                labelMensaje.setText("Seleccione una prenda para eliminar");
                return;
            }

            String codigo = textFieldCodigo.getText();
            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Confirmar eliminación");
            confirmacion.setHeaderText("¿Está seguro de eliminar esta prenda?");
            confirmacion.setContentText("Se eliminará el producto " + codigo + ".");
            if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
                return;
            }
            boolean resp = new PrendaRepository().eliminarPrenda(codigo);
            if(resp){
                mostrarMensaje("PRENDA ELIMINADA");
                limpiarFormulario();
                cargarTabla();
            }else{
                mostrarMensaje("PRENDA NO ELIMINADA");
            }
        } catch (Exception ex){
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML protected void buscarPrenda() {
        aplicarFiltro(textFieldBuscarCodigo.getText());
        if (prendasFiltradas != null && prendasFiltradas.isEmpty()) {
            labelMensaje.setText("No se encontraron prendas para ese código o proveedor");
        } else {
            labelMensaje.setText("Resultados actualizados");
        }
    }

    @FXML protected void listarTodoPrendas() {
        textFieldBuscarCodigo.clear();
        aplicarFiltro("");
        cargarTabla();
    }

    @FXML protected void limpiar() {
        limpiarFormulario();
    }

    @FXML protected void nuevoProveedor() {
        TextField rut = new TextField();
        rut.setPromptText("12345678-9");
        TextField nombre = new TextField();
        TextField telefono = new TextField();
        telefono.setPromptText("912345678");
        TextField empresa = new TextField();
        Label error = new Label();
        error.setStyle("-fx-text-fill: #b00020;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(15));
        grid.addRow(0, new Label("RUT (ficticio)"), rut);
        grid.addRow(1, new Label("Nombre"), nombre);
        grid.addRow(2, new Label("Teléfono"), telefono);
        grid.addRow(3, new Label("Empresa"), empresa);
        grid.add(error, 0, 4, 2, 1);

        Dialog<Proveedor> dialogo = new Dialog<>();
        dialogo.setTitle("Nuevo proveedor");
        dialogo.setHeaderText(null);
        ButtonType guardar = new ButtonType("Guardar", ButtonBar.ButtonData.OK_DONE);
        dialogo.getDialogPane().getButtonTypes().addAll(guardar, ButtonType.CANCEL);
        dialogo.getDialogPane().setContent(grid);

        Proveedor[] creado = new Proveedor[1];
        Button botonGuardar = (Button) dialogo.getDialogPane().lookupButton(guardar);
        botonGuardar.addEventFilter(ActionEvent.ACTION, evento -> {
            try {
                Proveedor proveedor = new Proveedor(rut.getText().trim(), nombre.getText().trim(), telefono.getText().trim(), empresa.getText().trim());
                new PrendaRepository().agregarProveedor(proveedor);
                creado[0] = proveedor;
            } catch (Exception ex) {
                error.setText(ex.getMessage());
                evento.consume();
            }
        });
        dialogo.setResultConverter(boton -> boton == guardar ? creado[0] : null);

        dialogo.showAndWait().ifPresent(proveedor -> {
            cargarProveedores();
            comboBoxProveedor.setValue(proveedor);
            labelMensaje.setText("Proveedor " + proveedor.getEmpresa() + " registrado");
        });
    }

}
