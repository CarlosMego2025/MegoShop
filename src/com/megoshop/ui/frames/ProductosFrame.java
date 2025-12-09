package com.megoshop.ui.frames;

import com.megoshop.adapter.ProductoTableAdapter;
import com.megoshop.domain.Categoria;
import com.megoshop.domain.Producto;
import com.megoshop.repository.CategoriaRepository;
import com.megoshop.repository.ProductoRepository;
import com.megoshop.repository.MemoryCategoriaRepository;
import com.megoshop.repository.MemoryProductoRepository;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductosFrame extends JFrame {
    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;
    private JTable table;
    private ProductoTableAdapter tableModel;
    private JComboBox<Categoria> cmbCategoria;
    private DefaultComboBoxModel<Categoria> cmbModel;
    
    public ProductosFrame() {
        this.productoRepo = new MemoryProductoRepository();
        this.categoriaRepo = new MemoryCategoriaRepository();
        initComponents();
        cargarDatosIniciales(); // Cargar categorías y productos demo
        actualizarTabla();
    }
    
    private void initComponents() {
        setTitle("Gestión de Productos - MegoShop");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Título
        JLabel lblTitle = new JLabel("Registro de Productos", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formPanel.add(lblTitle, gbc);
        
        // Campos del formulario
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Nombre:*"), gbc);
        
        JTextField txtNombre = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(txtNombre, gbc);
        
        gbc.gridy = 2;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Descripción:"), gbc);
        
        JTextField txtDescripcion = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(txtDescripcion, gbc);
        
        gbc.gridy = 3;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Precio:*"), gbc);
        
        JTextField txtPrecio = new JTextField(10);
        txtPrecio.setText("0.00");
        gbc.gridx = 1;
        formPanel.add(txtPrecio, gbc);
        
        gbc.gridy = 4;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Stock:*"), gbc);
        
        JTextField txtStock = new JTextField(10);
        txtStock.setText("0");
        gbc.gridx = 1;
        formPanel.add(txtStock, gbc);
        
        gbc.gridy = 5;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Categoría:*"), gbc);
        
        cmbModel = new DefaultComboBoxModel<>();
        cmbCategoria = new JComboBox<>(cmbModel);
        cmbCategoria.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Categoria categoria) {
                    setText(categoria.getNombre());
                } else if (value == null) {
                    setText("Seleccione categoría");
                }
                return this;
            }
        });
        cmbCategoria.setPreferredSize(new Dimension(200, 25));
        gbc.gridx = 1;
        formPanel.add(cmbCategoria, gbc);
        
        // Botón para agregar nueva categoría
        JButton btnNuevaCategoria = new JButton("+ Nueva Categoría");
        btnNuevaCategoria.addActionListener(e -> {
            CategoriasFrame frame = new CategoriasFrame();
            frame.setVisible(true);
            // Actualizar combo después de cerrar
            frame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    cargarCategorias();
                }
            });
        });
        gbc.gridy = 6;
        gbc.gridx = 1;
        formPanel.add(btnNuevaCategoria, gbc);
        
        // Panel de botones del formulario
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnGuardar = new JButton("💾 Guardar Producto");
        JButton btnLimpiar = new JButton("🧹 Limpiar");
        JButton btnActualizar = new JButton("🔄 Actualizar Lista");
        
        btnGuardar.addActionListener(e -> {
            try {
                if (validarFormulario(txtNombre, txtPrecio, txtStock)) {
                    Producto producto = new Producto();
                    producto.setNombre(txtNombre.getText().trim());
                    producto.setDescripcion(txtDescripcion.getText().trim());
                    producto.setPrecio(Double.parseDouble(txtPrecio.getText()));
                    producto.setStock(Integer.parseInt(txtStock.getText()));
                    
                    Categoria categoriaSeleccionada = (Categoria) cmbCategoria.getSelectedItem();
                    if (categoriaSeleccionada != null) {
                        producto.setCategoria(categoriaSeleccionada);
                    }
                    
                    productoRepo.save(producto);
                    actualizarTabla();
                    limpiarFormulario(txtNombre, txtDescripcion, txtPrecio, txtStock);
                    
                    JOptionPane.showMessageDialog(this, 
                        "✅ Producto guardado exitosamente\nID: " + producto.getId(),
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "❌ Error: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
        
        btnLimpiar.addActionListener(e -> limpiarFormulario(txtNombre, txtDescripcion, txtPrecio, txtStock));
        
        btnActualizar.addActionListener(e -> {
            cargarCategorias();
            actualizarTabla();
        });
        
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnLimpiar);
        buttonPanel.add(btnActualizar);
        
        gbc.gridy = 7;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        // Tabla de productos
        table = new JTable();
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Productos"));
        
        // Panel de botones de tabla
        JPanel tableButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnEditar = new JButton("✏️ Editar Seleccionado");
        JButton btnEliminar = new JButton("🗑️ Eliminar Seleccionado");
        JButton btnExportar = new JButton("📤 Exportar");
        
        btnEditar.addActionListener(e -> editarProductoSeleccionado(txtNombre, txtDescripcion, txtPrecio, txtStock));
        btnEliminar.addActionListener(e -> eliminarProductoSeleccionado());
        btnExportar.addActionListener(e -> JOptionPane.showMessageDialog(this, 
            "Funcionalidad de exportación en desarrollo", 
            "Información", JOptionPane.INFORMATION_MESSAGE));
        
        tableButtonPanel.add(btnEditar);
        tableButtonPanel.add(btnEliminar);
        tableButtonPanel.add(btnExportar);
        
        // Organizar componentes
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(tableButtonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void cargarDatosIniciales() {
        // Cargar categorías si no existen
        if (categoriaRepo.findAll().isEmpty()) {
            cargarCategoriasDemo();
        }
        
        // Cargar productos si no existen
        if (productoRepo.findAll().isEmpty()) {
            cargarProductosDemo();
        }
        
        cargarCategorias();
    }
    
    private void cargarCategoriasDemo() {
        categoriaRepo.save(new Categoria(1, "Laptops", "Computadoras portátiles"));
        categoriaRepo.save(new Categoria(2, "Smartphones", "Teléfonos inteligentes"));
        categoriaRepo.save(new Categoria(3, "Accesorios", "Accesorios para computadora"));
        categoriaRepo.save(new Categoria(4, "Tablets", "Dispositivos tablet"));
        categoriaRepo.save(new Categoria(5, "Monitores", "Pantallas y monitores"));
        System.out.println("Categorías demo cargadas: " + categoriaRepo.findAll().size());
    }
    
    private void cargarProductosDemo() {
        List<Categoria> categorias = categoriaRepo.findAll();
        
        if (!categorias.isEmpty()) {
            productoRepo.save(new Producto(1, "Laptop Dell XPS 13", 
                "Laptop ultrabook con pantalla InfinityEdge", 4500.00, 15, categorias.get(0)));
            productoRepo.save(new Producto(2, "iPhone 15 Pro", 
                "Smartphone Apple con cámara triple", 5500.00, 25, categorias.get(1)));
            productoRepo.save(new Producto(3, "Mouse Logitech MX", 
                "Mouse inalámbrico ergonómico", 250.00, 50, categorias.get(2)));
            System.out.println("Productos demo cargados: " + productoRepo.findAll().size());
        }
    }
    
    private void cargarCategorias() {
        cmbModel.removeAllElements();
        List<Categoria> categorias = categoriaRepo.findAll();
        
        // Agregar elemento vacío
        cmbModel.addElement(null);
        
        // Agregar categorías
        for (Categoria categoria : categorias) {
            cmbModel.addElement(categoria);
        }
        
        if (categorias.isEmpty()) {
            System.out.println("⚠️ No hay categorías disponibles. Agregue categorías primero.");
        } else {
            System.out.println("✅ Categorías cargadas: " + categorias.size());
        }
    }
    
    private void actualizarTabla() {
        List<Producto> productos = productoRepo.findAll();
        tableModel = new ProductoTableAdapter(productos);
        table.setModel(tableModel);
        
        // Ajustar ancho de columnas
        table.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(200); // Nombre
        table.getColumnModel().getColumn(2).setPreferredWidth(300); // Descripción
        table.getColumnModel().getColumn(3).setPreferredWidth(80);  // Precio
        table.getColumnModel().getColumn(4).setPreferredWidth(60);  // Stock
        table.getColumnModel().getColumn(5).setPreferredWidth(100); // Categoría
        
        System.out.println("✅ Tabla actualizada. Productos: " + productos.size());
    }
    
    private boolean validarFormulario(JTextField txtNombre, JTextField txtPrecio, JTextField txtStock) {
        // Validar nombre
        if (txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return false;
        }
        
        // Validar precio
        try {
            double precio = Double.parseDouble(txtPrecio.getText());
            if (precio <= 0) {
                JOptionPane.showMessageDialog(this, "El precio debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                txtPrecio.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio inválido", "Error", JOptionPane.ERROR_MESSAGE);
            txtPrecio.requestFocus();
            return false;
        }
        
        // Validar stock
        try {
            int stock = Integer.parseInt(txtStock.getText());
            if (stock < 0) {
                JOptionPane.showMessageDialog(this, "El stock no puede ser negativo", "Error", JOptionPane.ERROR_MESSAGE);
                txtStock.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stock inválido", "Error", JOptionPane.ERROR_MESSAGE);
            txtStock.requestFocus();
            return false;
        }
        
        // Validar categoría
        if (cmbCategoria.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una categoría", "Error", JOptionPane.ERROR_MESSAGE);
            cmbCategoria.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void editarProductoSeleccionado(JTextField txtNombre, JTextField txtDescripcion, 
                                           JTextField txtPrecio, JTextField txtStock) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int id = (Integer) tableModel.getValueAt(selectedRow, 0);
                productoRepo.findById(id).ifPresent(producto -> {
                    // Cargar datos en el formulario
                    txtNombre.setText(producto.getNombre());
                    txtDescripcion.setText(producto.getDescripcion());
                    txtPrecio.setText(String.valueOf(producto.getPrecio()));
                    txtStock.setText(String.valueOf(producto.getStock()));
                    
                    // Seleccionar categoría
                    if (producto.getCategoria() != null) {
                        for (int i = 0; i < cmbModel.getSize(); i++) {
                            Categoria cat = cmbModel.getElementAt(i);
                            if (cat != null && cat.getId().equals(producto.getCategoria().getId())) {
                                cmbCategoria.setSelectedItem(cat);
                                break;
                            }
                        }
                    }
                    
                    // Cambiar texto del botón
                    for (Component comp : getContentPane().getComponents()) {
                        if (comp instanceof JPanel) {
                            for (Component btn : ((JPanel) comp).getComponents()) {
                                if (btn instanceof JButton && ((JButton) btn).getText().contains("Guardar")) {
                                    ((JButton) btn).setText("💾 Actualizar Producto");
                                    ((JButton) btn).setActionCommand("actualizar:" + id);
                                }
                            }
                        }
                    }
                });
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al cargar producto: " + e.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para editar", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void eliminarProductoSeleccionado() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int id = (Integer) tableModel.getValueAt(selectedRow, 0);
                String nombre = (String) tableModel.getValueAt(selectedRow, 1);
                
                int confirm = JOptionPane.showConfirmDialog(this, 
                    "¿Está seguro de eliminar el producto?\n" + nombre, 
                    "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    productoRepo.delete(id);
                    actualizarTabla();
                    JOptionPane.showMessageDialog(this, 
                        "✅ Producto eliminado exitosamente", 
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para eliminar", 
                "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void limpiarFormulario(JTextField... campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
      
        cmbCategoria.setSelectedIndex(0);
        
        // Restaurar botón
        for (Component comp : getContentPane().getComponents()) {
            if (comp instanceof JPanel) {
                for (Component btn : ((JPanel) comp).getComponents()) {
                    if (btn instanceof JButton && ((JButton) btn).getActionCommand() != null 
                        && ((JButton) btn).getActionCommand().startsWith("actualizar")) {
                        ((JButton) btn).setText("💾 Guardar Producto");
                        ((JButton) btn).setActionCommand(null);
                    }
                }
            }
        }
    }
}