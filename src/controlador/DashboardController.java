/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ElectrodomesticoDAO;
import dao.RegistroConsumoDAO;
import dao.TarifaDAO;
import dao.UsuarioDAO;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import modelo.Climatizacion;
import modelo.Electrodomestico;
import modelo.Electronica;
import modelo.LineaBlanca;
import modelo.RegistroConsumo;
import modelo.Tarifa;
import modelo.Usuario;
import servicio.CalculadoraConsumo;
import servicio.GestorArchivos;
import servicio.SimuladorTiempoReal;
import vista.LoginForm;
import vista.MainDashboard;
import vista.PanelElectrodomesticos;
import vista.PanelHistorial;
import vista.PanelMonitor;
import vista.PanelTarifas;

// Coordina las vistas del dashboard con los DAOs y los servicios de negocio
public class DashboardController {

    private final MainDashboard vista;
    private final PanelMonitor panelMonitor;
    private final PanelElectrodomesticos panelEquipos;
    private final PanelTarifas panelTarifas;
    private final PanelHistorial panelHistorial;
    private final Usuario usuarioActual;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ElectrodomesticoDAO electrodomesticoDAO = new ElectrodomesticoDAO();
    private final TarifaDAO tarifaDAO = new TarifaDAO();
    private final RegistroConsumoDAO registroDAO = new RegistroConsumoDAO();
    private final CalculadoraConsumo calculadora = new CalculadoraConsumo();
    private final GestorArchivos gestorArchivos = new GestorArchivos();
    private final SimuladorTiempoReal simulador;

    private DefaultTableModel modeloRecientes;
    private DefaultTableModel modeloEquipos;
    private DefaultTableModel modeloTarifas;
    private DefaultTableModel modeloHistorial;

    private List<Electrodomestico> listaEquipos = new ArrayList<>();
    private List<Tarifa> listaTarifas = new ArrayList<>();
    private List<RegistroConsumo> listaHistorial = new ArrayList<>();

    public DashboardController(MainDashboard vista, Usuario usuario) {
        this.vista = vista;
        this.usuarioActual = usuario;
        this.panelMonitor = vista.getPanelMonitor();
        this.panelEquipos = vista.getPanelElectrodomesticos();
        this.panelTarifas = vista.getPanelTarifas();
        this.panelHistorial = vista.getPanelHistorial();

        this.simulador = new SimuladorTiempoReal(
                () -> calculadora.calcularConsumoActivoPorHora(listaEquipos),
                this::actualizarEtiquetaSimulador);

        inicializarVista();
        configurarTablas();
        configurarEventos();
        cargarTodo();
    }

    private void inicializarVista() {
        panelMonitor.getLblSaludo().setText("¡Bienvenido, " + usuarioActual.getNombre() + "!");
        panelMonitor.getLblUsuarioBadge().setText(usuarioActual.getNombre() + " (" + usuarioActual.getRol() + ")");

        boolean esAdmin = usuarioActual.esAdmin();
        panelTarifas.getBtnTarifaEditar().setEnabled(esAdmin);
        if (!esAdmin) {
            panelTarifas.getBtnTarifaEditar().setToolTipText("Solo usuarios ADMIN pueden editar tarifas.");
        }
    }

    private void configurarTablas() {
        modeloRecientes = crearModeloSoloLectura(
                new String[]{"Fecha", "Período", "Consumo (kWh)", "Costo (RD$)", "Estado"});
        configurarTabla(panelMonitor.getTblRecientes(), modeloRecientes);

        modeloEquipos = crearModeloSoloLectura(
                new String[]{"ID", "Nombre", "Categoría", "Watts", "Horas/Día", "Cant.", "Estado", "kWh/Mes"});
        configurarTabla(panelEquipos.getTblElectrodomesticos(), modeloEquipos);

        modeloTarifas = crearModeloSoloLectura(
                new String[]{"ID", "Tramo", "Rango Min (kWh)", "Rango Max (kWh)", "Precio/kWh (RD$)", "Cargo Fijo (RD$)"});
        configurarTabla(panelTarifas.getTblTarifas(), modeloTarifas);

        modeloHistorial = crearModeloSoloLectura(
                new String[]{"ID", "Fecha", "Mes", "Año", "Consumo (kWh)", "Costo (RD$)", "Estado"});
        configurarTabla(panelHistorial.getTblHistorial(), modeloHistorial);
    }

    private void configurarTabla(JTable tabla, DefaultTableModel modelo) {
        tabla.setModel(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(26);
    }

    private DefaultTableModel crearModeloSoloLectura(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void configurarEventos() {
        // Navegación del menú lateral
        vista.getBtnNavMonitor().addActionListener(e -> vista.mostrarVista("MONITOR"));
        vista.getBtnNavEquipos().addActionListener(e -> vista.mostrarVista("EQUIPOS"));
        vista.getBtnNavTarifas().addActionListener(e -> vista.mostrarVista("TARIFAS"));
        vista.getBtnNavHistorial().addActionListener(e -> vista.mostrarVista("HISTORIAL"));
        vista.getBtnCerrarSesion().addActionListener(e -> cerrarSesion());

        vista.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                simulador.detener();
            }
        });

        // Monitor en Vivo
        panelMonitor.getBtnPresupuesto().addActionListener(e -> actualizarPresupuesto());
        panelMonitor.getBtnIniciarSimulador().addActionListener(e -> iniciarSimulador());
        panelMonitor.getBtnDetenerSimulador().addActionListener(e -> detenerSimulador());
        panelMonitor.getBtnCerrarMes().addActionListener(e -> cerrarMesYGuardar());
        panelMonitor.getBtnVerHistorial().addActionListener(e -> vista.mostrarVista("HISTORIAL"));

        // Electrodomésticos
        panelEquipos.getBtnEqAgregar().addActionListener(e -> agregarElectrodomestico());
        panelEquipos.getBtnEqEditar().addActionListener(e -> editarElectrodomestico());
        panelEquipos.getBtnEqEliminar().addActionListener(e -> eliminarElectrodomestico());
        panelEquipos.getBtnEqToggle().addActionListener(e -> alternarEstadoElectrodomestico());
        panelEquipos.getBtnEqImportar().addActionListener(e -> importarElectrodomesticos());

        // Tarifas
        panelTarifas.getBtnTarifaEditar().addActionListener(e -> editarTarifa());
        panelTarifas.getBtnCalcularRapido().addActionListener(e -> calcularConsumoRapido());

        // Historial
        panelHistorial.getBtnFiltrarHistorial().addActionListener(e -> filtrarHistorial());
        panelHistorial.getBtnMostrarTodo().addActionListener(e -> cargarHistorial(null, null));
        panelHistorial.getBtnExportarTXT().addActionListener(e -> exportarFacturaTXT());
        panelHistorial.getBtnExportarCSV().addActionListener(e -> exportarHistorialCSV());
    }

    private void cargarTodo() {
        cargarTarifas();
        cargarElectrodomesticos();
        cargarHistorial(null, null);
        actualizarMonitor();
    }

    private void cerrarSesion() {
        simulador.detener();
        new LoginForm().setVisible(true);
        vista.dispose();
    }

    // Actualiza las tarjetas KPI y la barra de presupuesto del monitor
    private void actualizarMonitor() {
        double kwhMensual = calculadora.calcularConsumoMensualTotal(listaEquipos);
        double costoMensual = calculadora.calcularCostoEscalonado(kwhMensual, listaTarifas);
        double presupuesto = usuarioActual.getPresupuestoMensual();
        int porcentaje = (int) Math.round(calculadora.calcularPorcentajePresupuesto(costoMensual, presupuesto));
        String estado = calculadora.evaluarEstadoPresupuesto(costoMensual, presupuesto);

        panelMonitor.getLblKwhMensual().setText(String.format(Locale.US, "%.2f kWh", kwhMensual));
        panelMonitor.getLblCostoEstimado().setText(String.format(Locale.US, "RD$ %,.2f", costoMensual));
        panelMonitor.getLblEstadoPresupuesto().setText(estado);

        panelMonitor.getBarPresupuesto().setValue(Math.min(porcentaje, 100));
        panelMonitor.getBarPresupuesto().setString(
                String.format(Locale.US, "%d%% de RD$ %,.2f", porcentaje, presupuesto));

        if ("EXCEDIDO".equals(estado)) {
            panelMonitor.getLblEstadoPresupuesto().setForeground(new Color(220, 38, 38));
        } else if (estado.startsWith("ALERTA")) {
            panelMonitor.getLblEstadoPresupuesto().setForeground(new Color(217, 119, 6));
        } else {
            panelMonitor.getLblEstadoPresupuesto().setForeground(new Color(22, 163, 74));
        }
    }

    private void actualizarEtiquetaSimulador(double kwhSimulados) {
        double costoSimulado = calculadora.calcularCostoEscalonado(kwhSimulados, listaTarifas);
        panelMonitor.getLblSimuladorKwh().setText(
                String.format(Locale.US, "Simulador: %.3f kWh | RD$ %,.2f", kwhSimulados, costoSimulado));
    }

    private void actualizarPresupuesto() {
        String entrada = JOptionPane.showInputDialog(vista, "Nuevo presupuesto mensual (RD$):",
                String.format(Locale.US, "%.2f", usuarioActual.getPresupuestoMensual()));
        if (entrada == null) {
            return;
        }
        try {
            double nuevoPresupuesto = Double.parseDouble(entrada.trim().replace(",", ""));
            usuarioActual.setPresupuestoMensual(nuevoPresupuesto);
            if (usuarioDAO.actualizarPresupuesto(usuarioActual.getId(), nuevoPresupuesto)) {
                actualizarMonitor();
                JOptionPane.showMessageDialog(vista, "Presupuesto actualizado.", "Listo", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            mostrarAviso("Ingresa un monto numérico válido mayor o igual a 0.");
        }
    }

    private void iniciarSimulador() {
        if (calculadora.calcularConsumoActivoPorHora(listaEquipos) <= 0) {
            mostrarAviso("No hay electrodomésticos encendidos para simular.");
            return;
        }
        simulador.iniciar();
        panelMonitor.getBtnIniciarSimulador().setEnabled(false);
        panelMonitor.getBtnDetenerSimulador().setEnabled(true);
    }

    private void detenerSimulador() {
        simulador.detener();
        panelMonitor.getBtnIniciarSimulador().setEnabled(true);
        panelMonitor.getBtnDetenerSimulador().setEnabled(false);
    }

    private void cerrarMesYGuardar() {
        double kwhFinal = calculadora.calcularConsumoMensualTotal(listaEquipos) + simulador.getKwhAcumulados();
        if (kwhFinal <= 0) {
            mostrarAviso("No hay consumo registrado para guardar el cierre de mes.");
            return;
        }

        double costoFinal = calculadora.calcularCostoEscalonado(kwhFinal, listaTarifas);
        String estado = calculadora.evaluarEstadoPresupuesto(costoFinal, usuarioActual.getPresupuestoMensual());
        LocalDate hoy = LocalDate.now();

        int confirm = JOptionPane.showConfirmDialog(vista,
                String.format(Locale.US, "¿Guardar cierre de %02d/%d por %.2f kWh (RD$ %,.2f)?",
                        hoy.getMonthValue(), hoy.getYear(), kwhFinal, costoFinal),
                "Confirmar cierre de mes", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            RegistroConsumo registro = new RegistroConsumo(
                    usuarioActual.getId(), hoy, hoy.getMonthValue(), hoy.getYear(), kwhFinal, costoFinal, estado);
            if (registroDAO.guardar(registro)) {
                simulador.reiniciar();
                panelMonitor.getBtnIniciarSimulador().setEnabled(true);
                panelMonitor.getBtnDetenerSimulador().setEnabled(false);
                panelMonitor.getLblSimuladorKwh().setText("Simulador: 0.000 kWh | RD$ 0.00");
                cargarHistorial(null, null);
                JOptionPane.showMessageDialog(vista, "Cierre mensual guardado en el historial.",
                        "Cierre exitoso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo guardar el registro en MySQL.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Gestión de electrodomésticos
    private void cargarElectrodomesticos() {
        listaEquipos = electrodomesticoDAO.listarPorUsuario(usuarioActual.getId());
        modeloEquipos.setRowCount(0);

        for (Electrodomestico eq : listaEquipos) {
            modeloEquipos.addRow(new Object[]{
                eq.getId(),
                eq.getNombre(),
                eq.getCategoria(),
                eq.getPotenciaWatts(),
                eq.getHorasUsoDiario(),
                eq.getCantidad(),
                eq.isEncendido() ? "Encendido" : "Apagado",
                String.format(Locale.US, "%.2f", eq.calcularConsumoMensualKwh())
            });
        }
        actualizarMonitor();
    }

    private Electrodomestico mostrarDialogoEquipo(Electrodomestico existente) {
        JTextField txtNombre = new JTextField(existente != null ? existente.getNombre() : "");
        JComboBox<String> cmbCategoria = new JComboBox<>(new String[]{"CLIMATIZACION", "LINEA_BLANCA", "ELECTRONICA"});
        if (existente != null) {
            cmbCategoria.setSelectedItem(existente.getCategoria());
        }
        JTextField txtWatts = new JTextField(existente != null ? String.valueOf(existente.getPotenciaWatts()) : "");
        JTextField txtHoras = new JTextField(existente != null ? String.valueOf(existente.getHorasUsoDiario()) : "");
        JTextField txtCantidad = new JTextField(existente != null ? String.valueOf(existente.getCantidad()) : "1");
        JCheckBox chkEncendido = new JCheckBox("Encendido", existente == null || existente.isEncendido());

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Categoría:"));
        panel.add(cmbCategoria);
        panel.add(new JLabel("Potencia (Watts):"));
        panel.add(txtWatts);
        panel.add(new JLabel("Horas/día (0-24):"));
        panel.add(txtHoras);
        panel.add(new JLabel("Cantidad:"));
        panel.add(txtCantidad);
        panel.add(new JLabel("Estado:"));
        panel.add(chkEncendido);

        String titulo = existente == null ? "Agregar Electrodoméstico" : "Editar Electrodoméstico";
        int opcion = JOptionPane.showConfirmDialog(vista, panel, titulo,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcion != JOptionPane.OK_OPTION) {
            return null;
        }

        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre del electrodoméstico es obligatorio.");
        }

        String categoria = String.valueOf(cmbCategoria.getSelectedItem());
        double watts = Double.parseDouble(txtWatts.getText().trim());
        double horas = Double.parseDouble(txtHoras.getText().trim());
        int cantidad = Integer.parseInt(txtCantidad.getText().trim());
        boolean encendido = chkEncendido.isSelected();
        int id = existente != null ? existente.getId() : 0;

        return crearInstanciaEquipo(id, nombre, categoria, watts, horas, cantidad, encendido);
    }

    private Electrodomestico crearInstanciaEquipo(int id, String nombre, String categoria,
            double watts, double horas, int cantidad, boolean encendido) {
        switch (categoria) {
            case "CLIMATIZACION":
                return id > 0
                        ? new Climatizacion(id, usuarioActual.getId(), nombre, watts, horas, cantidad, encendido)
                        : new Climatizacion(usuarioActual.getId(), nombre, watts, horas, cantidad, encendido);
            case "LINEA_BLANCA":
                return id > 0
                        ? new LineaBlanca(id, usuarioActual.getId(), nombre, watts, horas, cantidad, encendido)
                        : new LineaBlanca(usuarioActual.getId(), nombre, watts, horas, cantidad, encendido);
            default:
                return id > 0
                        ? new Electronica(id, usuarioActual.getId(), nombre, watts, horas, cantidad, encendido)
                        : new Electronica(usuarioActual.getId(), nombre, watts, horas, cantidad, encendido);
        }
    }

    private void agregarElectrodomestico() {
        try {
            Electrodomestico nuevo = mostrarDialogoEquipo(null);
            if (nuevo != null && electrodomesticoDAO.insertar(nuevo)) {
                cargarElectrodomesticos();
            }
        } catch (NumberFormatException ex) {
            mostrarAviso("Watts, Horas y Cantidad deben ser números válidos.");
        } catch (IllegalArgumentException ex) {
            mostrarAviso(ex.getMessage());
        }
    }

    private void editarElectrodomestico() {
        int fila = panelEquipos.getTblElectrodomesticos().getSelectedRow();
        if (fila < 0 || fila >= listaEquipos.size()) {
            mostrarAviso("Selecciona un electrodoméstico de la tabla para editar.");
            return;
        }
        try {
            Electrodomestico editado = mostrarDialogoEquipo(listaEquipos.get(fila));
            if (editado != null && electrodomesticoDAO.actualizar(editado)) {
                cargarElectrodomesticos();
            }
        } catch (NumberFormatException ex) {
            mostrarAviso("Watts, Horas y Cantidad deben ser números válidos.");
        } catch (IllegalArgumentException ex) {
            mostrarAviso(ex.getMessage());
        }
    }

    private void eliminarElectrodomestico() {
        int fila = panelEquipos.getTblElectrodomesticos().getSelectedRow();
        if (fila < 0 || fila >= listaEquipos.size()) {
            mostrarAviso("Selecciona un electrodoméstico de la tabla para eliminar.");
            return;
        }
        Electrodomestico eq = listaEquipos.get(fila);
        int confirm = JOptionPane.showConfirmDialog(vista, "¿Eliminar \"" + eq.getNombre() + "\"?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION && electrodomesticoDAO.eliminar(eq.getId())) {
            cargarElectrodomesticos();
        }
    }

    private void alternarEstadoElectrodomestico() {
        int fila = panelEquipos.getTblElectrodomesticos().getSelectedRow();
        if (fila < 0 || fila >= listaEquipos.size()) {
            mostrarAviso("Selecciona un electrodoméstico de la tabla.");
            return;
        }
        Electrodomestico eq = listaEquipos.get(fila);
        if (electrodomesticoDAO.cambiarEstadoEncendido(eq.getId(), !eq.isEncendido())) {
            cargarElectrodomesticos();
        }
    }

    private void importarElectrodomesticos() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Archivos CSV o TXT", "csv", "txt"));
        if (chooser.showOpenDialog(vista) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        try {
            List<Electrodomestico> lote = gestorArchivos.importarElectrodomesticos(
                    chooser.getSelectedFile(), usuarioActual.getId());
            if (lote.isEmpty()) {
                mostrarAviso("No se encontraron registros válidos en el archivo.");
                return;
            }
            int insertados = electrodomesticoDAO.insertarLote(lote);
            cargarElectrodomesticos();
            JOptionPane.showMessageDialog(vista, "Se importaron " + insertados + " electrodomésticos.",
                    "Importación completada", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(vista, "Error leyendo el archivo: " + ex.getMessage(),
                    "Error de importación", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Gestión de tarifas y calculadora rápida
    private void cargarTarifas() {
        listaTarifas = tarifaDAO.listarTodas();
        modeloTarifas.setRowCount(0);

        for (Tarifa t : listaTarifas) {
            String maxTexto = t.getRangoMax() != null
                    ? String.format(Locale.US, "%.0f", t.getRangoMax())
                    : "En adelante";
            modeloTarifas.addRow(new Object[]{
                t.getId(),
                t.getNombreTramo(),
                String.format(Locale.US, "%.0f", t.getRangoMin()),
                maxTexto,
                String.format(Locale.US, "%.2f", t.getPrecioKwh()),
                String.format(Locale.US, "%.2f", t.getCargoFijo())
            });
        }
    }

    private void editarTarifa() {
        int fila = panelTarifas.getTblTarifas().getSelectedRow();
        if (fila < 0 || fila >= listaTarifas.size()) {
            mostrarAviso("Selecciona un tramo de la tabla de tarifas.");
            return;
        }
        Tarifa t = listaTarifas.get(fila);

        JTextField txtNombre = new JTextField(t.getNombreTramo());
        JTextField txtPrecio = new JTextField(String.valueOf(t.getPrecioKwh()));
        JTextField txtCargoFijo = new JTextField(String.valueOf(t.getCargoFijo()));

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.add(new JLabel("Nombre del tramo:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Precio por kWh (RD$):"));
        panel.add(txtPrecio);
        panel.add(new JLabel("Cargo fijo (RD$):"));
        panel.add(txtCargoFijo);

        int opcion = JOptionPane.showConfirmDialog(vista, panel, "Editar Tarifa",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                t.setNombreTramo(txtNombre.getText().trim());
                t.setPrecioKwh(Double.parseDouble(txtPrecio.getText().trim()));
                t.setCargoFijo(Double.parseDouble(txtCargoFijo.getText().trim()));
                if (tarifaDAO.actualizar(t)) {
                    cargarTarifas();
                    actualizarMonitor();
                    JOptionPane.showMessageDialog(vista, "Tarifa actualizada.", "Listo", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (IllegalArgumentException ex) {
                mostrarAviso("Revisa los valores numéricos de la tarifa.");
            }
        }
    }

    private void calcularConsumoRapido() {
        String entrada = JOptionPane.showInputDialog(vista, "Ingresa el consumo a simular (kWh):", "250");
        if (entrada == null) {
            return;
        }
        try {
            double kwh = Double.parseDouble(entrada.trim());
            if (kwh < 0) {
                mostrarAviso("El consumo en kWh no puede ser negativo.");
                return;
            }
            JTextArea area = new JTextArea(calculadora.generarDesgloseTarifa(kwh, listaTarifas), 8, 65);
            area.setEditable(false);
            area.setFont(new Font("Consolas", Font.PLAIN, 12));
            JOptionPane.showMessageDialog(vista, new JScrollPane(area),
                    "Desglose para " + kwh + " kWh", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            mostrarAviso("Ingresa un valor numérico válido en kWh.");
        }
    }

    // Historial, cierres recientes y exportación
    private void cargarHistorial(Integer mes, Integer anio) {
        if (mes != null && anio != null) {
            listaHistorial = registroDAO.listarPorMesYAnio(usuarioActual.getId(), mes, anio);
        } else {
            List<RegistroConsumo> todos = registroDAO.listarPorUsuario(usuarioActual.getId());
            listaHistorial = new ArrayList<>();
            for (RegistroConsumo r : todos) {
                if (mes != null && r.getMes() != mes) {
                    continue;
                }
                if (anio != null && r.getAnio() != anio) {
                    continue;
                }
                listaHistorial.add(r);
            }
        }

        modeloHistorial.setRowCount(0);
        for (RegistroConsumo r : listaHistorial) {
            modeloHistorial.addRow(new Object[]{
                r.getId(),
                r.getFecha(),
                r.getMes(),
                r.getAnio(),
                String.format(Locale.US, "%.2f", r.getKwhConsumidos()),
                String.format(Locale.US, "%,.2f", r.getCostoCalculado()),
                r.getEstado()
            });
        }

        // Si no hay filtro activo, actualiza también los 5 cierres recientes en Monitor
        if (mes == null && anio == null) {
            modeloRecientes.setRowCount(0);
            int limite = Math.min(5, listaHistorial.size());
            for (int i = 0; i < limite; i++) {
                RegistroConsumo r = listaHistorial.get(i);
                modeloRecientes.addRow(new Object[]{
                    r.getFecha(),
                    String.format("%02d/%d", r.getMes(), r.getAnio()),
                    String.format(Locale.US, "%.2f", r.getKwhConsumidos()),
                    String.format(Locale.US, "%,.2f", r.getCostoCalculado()),
                    r.getEstado()
                });
            }
        }
    }

    private void filtrarHistorial() {
        JTextField txtMes = new JTextField();
        JTextField txtAnio = new JTextField(String.valueOf(LocalDate.now().getYear()));

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.add(new JLabel("Mes (1-12, opcional):"));
        panel.add(txtMes);
        panel.add(new JLabel("Año (opcional):"));
        panel.add(txtAnio);

        int opcion = JOptionPane.showConfirmDialog(vista, panel, "Filtrar Historial",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                String mesTxt = txtMes.getText().trim();
                String anioTxt = txtAnio.getText().trim();
                Integer mes = mesTxt.isEmpty() ? null : Integer.parseInt(mesTxt);
                Integer anio = anioTxt.isEmpty() ? null : Integer.parseInt(anioTxt);
                cargarHistorial(mes, anio);
            } catch (NumberFormatException ex) {
                mostrarAviso("Mes y Año deben ser números enteros.");
            }
        }
    }

    private void exportarFacturaTXT() {
        int fila = panelHistorial.getTblHistorial().getSelectedRow();
        if (fila < 0 || fila >= listaHistorial.size()) {
            mostrarAviso("Selecciona una factura del historial para exportar a .TXT.");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("factura_consumo.txt"));
        if (chooser.showSaveDialog(vista) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            gestorArchivos.exportarFacturaTXT(
                    chooser.getSelectedFile(), usuarioActual, listaEquipos, listaTarifas, listaHistorial.get(fila));
            JOptionPane.showMessageDialog(vista, "Factura .TXT exportada correctamente.",
                    "Exportación", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(vista, "Error al exportar factura: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportarHistorialCSV() {
        if (listaHistorial.isEmpty()) {
            mostrarAviso("No hay registros en el historial para exportar.");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("historial_consumo.csv"));
        if (chooser.showSaveDialog(vista) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            gestorArchivos.exportarHistorialCSV(chooser.getSelectedFile(), listaHistorial);
            JOptionPane.showMessageDialog(vista, "Historial .CSV exportado correctamente.",
                    "Exportación", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(vista, "Error al exportar historial: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }
}