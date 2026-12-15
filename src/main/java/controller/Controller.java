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
            Prenda seleccionada = tableViewPrendas.getSelectionModel().getSelectedItem();

            if (seleccionada == null) {
                labelMensaje.setText("Seleccione una prenda para eliminar");
                return;
            }

            String codigo = seleccionada.getCodigo();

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
