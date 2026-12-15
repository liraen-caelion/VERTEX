package cl.duoc.vertex.controller;

import cl.duoc.vertex.exception.ReglaNegocioException;
import cl.duoc.vertex.model.Chaqueta;
import cl.duoc.vertex.model.Pantalon;
import cl.duoc.vertex.model.Polera;
import cl.duoc.vertex.model.Poleron;
import cl.duoc.vertex.model.Prenda;
import cl.duoc.vertex.model.Proveedor;
import cl.duoc.vertex.model.ShortPrenda;
import cl.duoc.vertex.model.enums.Estado;
import cl.duoc.vertex.model.enums.Talla;
import cl.duoc.vertex.repository.PrendaRepository;
import cl.duoc.vertex.repository.ProveedorRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.text.NumberFormat;
import java.time.LocalDate;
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
    @FXML private ComboBox<Talla> comboBoxTalla;
    @FXML private TextField textFieldPrecioBase;
    @FXML private DatePicker datePickerFechaIngreso;
    @FXML private ComboBox<Estado> comboBoxEstado;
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
    @FXML private Label labelTotalPrendas;
    @FXML private Label labelCantidadPrendas;
    @FXML private TextField textFieldBuscarCodigo;
    @FXML private TableView<Prenda> tableViewPrendas;
    @FXML private TableColumn<Prenda,String> tableColumnCodigo;
    @FXML private TableColumn<Prenda,String> tableColumnNombre;
    @FXML private TableColumn<Prenda,String> tableColumnMarca;
    @FXML private TableColumn<Prenda,String> tableColumnColor;
    @FXML private TableColumn<Prenda,Talla> tableColumnTalla;
    @FXML private TableColumn<Prenda,String> tableColumnTipo;
    @FXML private TableColumn<Prenda,String> tableColumnDetalle;
    @FXML private TableColumn<Prenda,Double> tableColumnPrecioBase;
    @FXML private TableColumn<Prenda,Double> tableColumnRecargo;
    @FXML private TableColumn<Prenda,Double> tableColumnPrecioVenta;
    @FXML private TableColumn<Prenda,LocalDate> tableColumnFechaIngreso;
    @FXML private TableColumn<Prenda,Estado> tableColumnEstado;
    @FXML private TableColumn<Prenda,String> tableColumnProveedor;

    private static final NumberFormat FORMATO_PESOS = NumberFormat.getCurrencyInstance(Locale.of("es", "CL"));

    @FXML
    public void initialize(){
        cargarTabla();
        comboBoxTalla.getItems().addAll(Talla.values());
        comboBoxEstado.getItems().addAll(Estado.values());
        comboBoxProveedor.getItems().addAll(new ProveedorRepository().obtenerProveedores());
        comboBoxTipo.getItems().addAll(Polera.TIPO, Pantalon.TIPO, ShortPrenda.TIPO, Poleron.TIPO, Chaqueta.TIPO);
        comboBoxTipoManga.getItems().addAll(Polera.MANGAS);
        comboBoxMaterial.getItems().addAll(Polera.MATERIALES);
        comboBoxCortePantalon.getItems().addAll(Pantalon.CORTES);
        comboBoxCintura.getItems().addAll(Pantalon.CINTURAS);
        comboBoxCorteShort.getItems().addAll(ShortPrenda.CORTES);
        comboBoxLargo.getItems().addAll(ShortPrenda.LARGOS);
        comboBoxDiseno.getItems().addAll(Poleron.DISENOS);
        comboBoxBolsillo.getItems().addAll(Poleron.BOLSILLOS);
        comboBoxCierre.getItems().addAll(Chaqueta.CIERRES);
        comboBoxCaracteristica.getItems().addAll(Chaqueta.CARACTERISTICAS);
        datePickerFechaIngreso.setValue(LocalDate.now());
        comboBoxEstado.setValue(Estado.DISPONIBLE);
        ocultarPaneles();
        comboBoxTipo.setOnAction(event -> {
            String tipo = comboBoxTipo.getValue();
            ocultarPaneles();
            if (Polera.TIPO.equals(tipo)) {
                mostrarPanel(vboxPolera);
            } else if (Pantalon.TIPO.equals(tipo)) {
                mostrarPanel(vboxPantalon);
            } else if (ShortPrenda.TIPO.equals(tipo)) {
                mostrarPanel(vboxShort);
            } else if (Poleron.TIPO.equals(tipo)) {
                mostrarPanel(vboxPoleron);
            } else if (Chaqueta.TIPO.equals(tipo)) {
                mostrarPanel(vboxChaqueta);
            }
        });
        tableViewPrendas.setRowFactory(tv -> new TableRow<Prenda>() {
            @Override
            protected void updateItem(Prenda prenda, boolean empty) {
                super.updateItem(prenda, empty);
                getStyleClass().removeAll("fila-disponible", "fila-reservado", "fila-vendido");
                if (empty || prenda == null) {
                    return;
                }
                switch (prenda.getEstado()) {
                    case DISPONIBLE -> getStyleClass().add("fila-disponible");
                    case RESERVADO -> getStyleClass().add("fila-reservado");
                    case VENDIDO -> getStyleClass().add("fila-vendido");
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
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
            tableColumnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
            tableColumnColor.setCellValueFactory(new PropertyValueFactory<>("color"));
            tableColumnTalla.setCellValueFactory(new PropertyValueFactory<>("talla"));
            tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
            tableColumnDetalle.setCellValueFactory(new PropertyValueFactory<>("detalle"));
            tableColumnPrecioBase.setCellValueFactory(new PropertyValueFactory<>("precioBase"));
            tableColumnRecargo.setCellValueFactory(new PropertyValueFactory<>("recargo"));
            tableColumnPrecioVenta.setCellValueFactory(new PropertyValueFactory<>("precioVenta"));
            tableColumnFechaIngreso.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            tableColumnProveedor.setCellValueFactory(new PropertyValueFactory<>("empresaProveedor"));
            formatoPesos(tableColumnPrecioBase);
            formatoPesos(tableColumnRecargo);
            formatoPesos(tableColumnPrecioVenta);
            ObservableList<Prenda> data = FXCollections.observableArrayList(new PrendaRepository().obtenerPrendas());
            tableViewPrendas.setItems(data);
            labelCantidadPrendas.setText(String.valueOf(data.size()));
        }catch (Exception ex){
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
        comboBoxEstado.setValue(Estado.DISPONIBLE);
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
        textFieldCodigo.setText( p.getCodigo() );
        textFieldNombre.setText( p.getNombre() );
        textFieldMarca.setText( p.getMarca() );
        textFieldColor.setText( p.getColor() );
        comboBoxTalla.setValue( p.getTalla() );
        textFieldPrecioBase.setText( (int) p.getPrecioBase()+"" );
        datePickerFechaIngreso.setValue( p.getFechaIngreso() );
        comboBoxEstado.setValue( p.getEstado() );
        comboBoxProveedor.setValue( p.getProveedor() );
        if(p instanceof Polera pl){
            comboBoxTipo.setValue(Polera.TIPO);
            comboBoxTipoManga.setValue( pl.getTipoManga() );
            comboBoxMaterial.setValue( pl.getMaterial() );
        }else if(p instanceof Pantalon pa){
            comboBoxTipo.setValue(Pantalon.TIPO);
            comboBoxCortePantalon.setValue( pa.getTipoCorte() );
            comboBoxCintura.setValue( pa.getTipoCintura() );
        }else if(p instanceof ShortPrenda sh){
            comboBoxTipo.setValue(ShortPrenda.TIPO);
            comboBoxCorteShort.setValue( sh.getTipoCorte() );
            comboBoxLargo.setValue( sh.getLargo() );
        }else if(p instanceof Poleron po){
            comboBoxTipo.setValue(Poleron.TIPO);
            comboBoxDiseno.setValue( po.getTipoDiseno() );
            comboBoxBolsillo.setValue( po.getTipoBolsillo() );
        }else if(p instanceof Chaqueta ch){
            comboBoxTipo.setValue(Chaqueta.TIPO);
            comboBoxCierre.setValue( ch.getTipoCierre() );
            comboBoxCaracteristica.setValue( ch.isImpermeable() ? Chaqueta.IMPERMEABLE : Chaqueta.NO_IMPERMEABLE );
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
        Talla talla = comboBoxTalla.getValue();
        int precioBase = Integer.parseInt(textFieldPrecioBase.getText().trim());
        LocalDate fechaIngreso = datePickerFechaIngreso.getValue();
        Estado estado = comboBoxEstado.getValue();
        Proveedor proveedor = comboBoxProveedor.getValue();

        String tipo = comboBoxTipo.getValue();
        if (precioBase <= 0) {
            labelMensaje.setText("El precio base debe ser mayor a cero");
            return null;
        }

        if (tipo.equals(Polera.TIPO)) {
            if (comboBoxTipoManga.getValue() == null || comboBoxMaterial.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de manga y el material");
                return null;
            }
            return new Polera(nombre, marca, color, talla, precioBase, fechaIngreso, estado, proveedor, comboBoxTipoManga.getValue(), comboBoxMaterial.getValue());
        } else if (tipo.equals(Pantalon.TIPO)) {
            if (comboBoxCortePantalon.getValue() == null || comboBoxCintura.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de corte y el tipo de cintura");
                return null;
            }
            return new Pantalon(nombre, marca, color, talla, precioBase, fechaIngreso, estado, proveedor, comboBoxCortePantalon.getValue(), comboBoxCintura.getValue());
        } else if (tipo.equals(ShortPrenda.TIPO)) {
            if (comboBoxCorteShort.getValue() == null || comboBoxLargo.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de corte y el largo");
                return null;
            }
            return new ShortPrenda(nombre, marca, color, talla, precioBase, fechaIngreso, estado, proveedor, comboBoxCorteShort.getValue(), comboBoxLargo.getValue());
        } else if (tipo.equals(Poleron.TIPO)) {
            if (comboBoxDiseno.getValue() == null || comboBoxBolsillo.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de diseño y el tipo de bolsillo");
                return null;
            }
            return new Poleron(nombre, marca, color, talla, precioBase, fechaIngreso, estado, proveedor, comboBoxDiseno.getValue(), comboBoxBolsillo.getValue());
        } else if (tipo.equals(Chaqueta.TIPO)) {
            if (comboBoxCierre.getValue() == null || comboBoxCaracteristica.getValue() == null) {
                labelMensaje.setText("Seleccione el tipo de cierre y la característica");
                return null;
            }
            boolean impermeable = comboBoxCaracteristica.getValue().equals(Chaqueta.IMPERMEABLE);
            return new Chaqueta(nombre, marca, color, talla, precioBase, fechaIngreso, estado, proveedor, comboBoxCierre.getValue(), impermeable);
        }
        labelMensaje.setText("Tipo de prenda no válido");
        return null;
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
        } catch (ReglaNegocioException ex) {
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
            prenda.asignarCodigo(textFieldCodigo.getText());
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
        } catch (ReglaNegocioException ex) {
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
        if (textFieldBuscarCodigo.getText().isBlank()) {
            labelMensaje.setText("Ingrese un código para buscar");
            return;
        }
        String codigo = textFieldBuscarCodigo.getText().trim().toUpperCase();
        try {
            Prenda p = new PrendaRepository().obtenerPrenda(codigo);
            if(p==null){
                mostrarMensaje("PRENDA NO EXISTE");
                return;
            }
            cargarFormulario(p);
        }catch (Exception ex){
            mostrarMensaje( ex.getMessage() );
        }
    }

    @FXML protected void listarTodoPrendas() {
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
                Proveedor proveedor = new Proveedor(rut.getText(), nombre.getText(), telefono.getText(), empresa.getText());
                new ProveedorRepository().agregarProveedor(proveedor);
                creado[0] = proveedor;
            } catch (Exception ex) {
                error.setText(ex.getMessage());
                evento.consume();
            }
        });
        dialogo.setResultConverter(boton -> boton == guardar ? creado[0] : null);

        dialogo.showAndWait().ifPresent(proveedor -> {
            comboBoxProveedor.getItems().setAll(new ProveedorRepository().obtenerProveedores());
            comboBoxProveedor.setValue(proveedor);
            labelMensaje.setText("Proveedor " + proveedor.getEmpresa() + " registrado");
        });
    }

}

