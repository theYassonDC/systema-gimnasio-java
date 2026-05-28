package interfaces;
import javax.swing.*;
import javax.swing.border.TitledBorder;
// import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;

import libs.FileManager;

import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.awt.*;

public class DashboardGym extends JFrame implements ActionListener {
    private String urlIcon;
    private JButton addButton, delButton;
    private JTextField name = new JTextField();
    private JTextField idenField = new JTextField();
    private JTextField stateField = new JTextField();
    private JTextField dateField = new JTextField();
    private JTable table;
    private JScrollPane scrollTable;
    private String data[][] = {};
    private DefaultTableModel model;
    // Menu
    private JMenuBar menu;
    private JMenu files, config, about;
    // files
    private JMenuItem conectArchive, importArchive;
    // config 
    private JMenuItem black, white, blue;
    // about
    private JMenuItem personal, contacto, exit;;

    public DashboardGym (String urlIcon) {
        this.urlIcon = urlIcon;
    }

    private void createTitle(String text, int fontSize, int posY,int width, int height) {
        JLabel label = new JLabel(text);
        label.setBounds(15, posY, width, height);
        label.setFont(new Font("Andale Mono", Font.BOLD, fontSize));
        label.setForeground(new Color(255, 255, 255));
        label.setHorizontalAlignment(SwingConstants.LEFT);
        add(label);
    }
    public void createTable() {
        String columNames[] = {"Cliente", "N° Identificacion", "Estado", "Fecha de pago"};
        model = new DefaultTableModel(data, columNames);
        table = new JTable(model);
        scrollTable = new JScrollPane(table);
        scrollTable.setBounds(115, 150, 850, 400);
        add(scrollTable);
    }

    public void createMenu() {
        menu = new JMenuBar();
        menu.setBackground(new Color(81,81,81));
        setJMenuBar(menu);

        files = new JMenu("Archivos");
        files.setForeground(new Color(255,255,255));
        conectArchive = new JMenuItem("Exportar tabla");
        importArchive = new JMenuItem("Importar tabla");
        importArchive.addActionListener(this);
        conectArchive.addActionListener(this);
        files.add(conectArchive);
        files.add(importArchive);


        config = new JMenu("Configuracion");
        config.setForeground(new Color(255,255,255));
        JMenu newBackground = new JMenu("Personalizar fondo");
        config.add(newBackground);
        black = new JMenuItem("Negro");
        white = new JMenuItem("Blanco");
        blue = new JMenuItem("Azul claro");
        black.addActionListener(this);
        white.addActionListener(this);
        blue.addActionListener(this);
        newBackground.add(black);
        newBackground.add(white);
        newBackground.add(blue);


        about = new JMenu("Sobre el gimnasio");
        about.setForeground(new Color(255,255,255));
        personal = new JMenuItem("Personal gimnasio");
        personal.addActionListener(this);
        contacto = new JMenuItem("Contactos");
        contacto.addActionListener(this);
        about.add(personal);
        about.add(contacto);

        exit = new JMenuItem("Exit");
        exit.setForeground(new Color(0,0,0));
	exit.addActionListener(this);

        menu.add(files);
        menu.add(config);
        menu.add(about);
        menu.add(exit);
    }

    public void createField(JTextField field, JPanel parent, String title) {
        field.setFont(new Font("Andale Mono", Font.PLAIN, 14));
        field.setForeground(new Color(255, 255, 255));
        field.setBackground(new Color(45,45,45));
        field.setCaretColor(new Color(255,255,255));
        TitledBorder border1 = BorderFactory.createTitledBorder(title);
        border1.setTitleColor(new Color(255, 255, 255));
        field.setBorder(border1);
        parent.add(field);
    }
    
    public void ventana() {
        setTitle("Olympus Gym Dashboard");
        setSize(1080, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(28,28,28));
        setIconImage(new ImageIcon(getClass().getResource(this.urlIcon)).getImage());
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        
        this.createTitle("Bienvenido al sistema de gimnasio [nombre]", 25, 1, 800, 50);
        this.createTable();
        this.createMenu();

        JPanel form = new JPanel();
        form.setLayout(new GridLayout(1, 6, 0, 5));
        form.setBounds(110, 80, 850, 40);

        createField(this.name, form, "Nombre del cliente");
        createField(this.idenField, form, "N° Identificacion");
        createField(this.stateField, form, "Estado del cliente");
        createField(this.dateField, form, "Fecha de suscripción");
        addButton = new JButton("Crear cliente");
        addButton.setForeground(new Color(0, 0, 0));
        addButton.addActionListener(this);
        delButton = new JButton("Eliminar cliente");
        delButton.addActionListener(this);
        form.add(addButton);
        form.add(delButton);

        add(form);
        setVisible(true);
    }

    public void exportarTableACSV(File file){
        try (FileWriter writer = new FileWriter(file)) {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            
            int columnCount = model.getColumnCount();
            int rowCount = model.getRowCount();
            
            // Escribir encabezados
            for (int i = 0; i < columnCount; i++) {
                writer.write(model.getColumnName(i));
                if (i < columnCount - 1) {
                    writer.write(",");
                }
            }
            writer.write("\n");
            
            // Escribir datos
            for (int i = 0; i < rowCount; i++) {
                for (int j = 0; j < columnCount; j++) {
                    Object value = model.getValueAt(i, j);
                    String valor = (value != null) ? value.toString() : "";
                    
                    // Escapar comas y comillas
                    if (valor.contains(",") || valor.contains("\"") || valor.contains("\n")) {
                        valor = "\"" + valor.replace("\"", "\"\"") + "\"";
                    }
                    
                    writer.write(valor);
                    
                    if (j < columnCount - 1) {
                        writer.write(",");
                    }
                }
                writer.write("\n");
            }
            
            JOptionPane.showMessageDialog(this,
                String.format("Datos exportados exitosamente!\nArchivo: %s\nTotal de usuarios guardados: %d", 
                    file.getName(), rowCount),
                "Exportación exitosa", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                "Error al exportar: " + ex.getMessage(),
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String client_name = name.getText();
            String ide = idenField.getText();
            String state = stateField.getText();
            String date = dateField.getText();
            String newRow[] = {client_name, ide, state, date};
            model.addRow(newRow);
            name.setText("");
            idenField.setText("");
            stateField.setText("");
            dateField.setText("");
        } else if (e.getSource() == delButton) {
            int rowSelect = table.getSelectedRow();
            if (rowSelect != -1) {
                model.removeRow(rowSelect);
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una fila para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == importArchive) {
            try {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos CSV", 
                "csv"
                ));
                int rest = fileChooser.showOpenDialog(this);
                if (rest == JFileChooser.APPROVE_OPTION) {
                    File archiveSelected = fileChooser.getSelectedFile();
                    List<String[]> data = FileManager.readFile(archiveSelected);
                    data.forEach(row -> model.addRow(row));
                    JOptionPane.showMessageDialog(this, "Se importaron todos los datos correctamente a la tabla", "Import File", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception err) {
                JOptionPane.showMessageDialog(this, "No se cargo el archivo correctamente", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == conectArchive) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar como CSV");
            fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Archivos CSV (*.csv)", "csv"));

            fileChooser.setSelectedFile(new File("db_usersgym.csv"));
            int userSelection = fileChooser.showSaveDialog(this);
             if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                
                // Asegurar extensión .csv
                String filePath = fileToSave.getAbsolutePath();
                if (!filePath.toLowerCase().endsWith(".csv")) {
                    fileToSave = new File(filePath + ".csv");
                }
                exportarTableACSV(fileToSave);
            }
        } else if (e.getSource() == white) {
            getContentPane().setBackground(new Color(161, 161, 161));
        } else if (e.getSource() == black) {
            getContentPane().setBackground(new Color(28,28,28));
        } else if (e.getSource() == blue) {
            getContentPane().setBackground(new Color(41, 73, 255));
        } else if (e.getSource() == personal) {
            JOptionPane.showMessageDialog(this, 
                """
                PERSONAL DEL GIMNASIO\n
                - \n
                - \n
                - \n
                -    
                """, 
                "Info", 
                JOptionPane.INFORMATION_MESSAGE
            );
        } else if (e.getSource() == contacto) {
            JOptionPane.showMessageDialog(this, 
                """
                CONTACTO\n
                - Correo:\n
                - Telefono:\n
                - Whatsapp:\n
                """, 
                "Info", 
                JOptionPane.INFORMATION_MESSAGE
            );
        }
	if (e.getSource() == exit) {
            Login login = new Login(urlIcon);
    	    System.out.println("capturando evento de boton salir");
	    this.setVisible(false);
	    login.loginWindow();
        }
    }
}