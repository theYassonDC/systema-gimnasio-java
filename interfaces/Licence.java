package interfaces;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.event.*;
import java.awt.*;

public class Licence extends JFrame implements ActionListener, ChangeListener {
    private JCheckBox acceptBox;
    private JButton continueButton, denyButton;
    String urlIcon;

    public Licence(String urlIcon) {
        this.urlIcon = urlIcon;    
    }

    private void createTitle(String text, int fontSize, int posY,int width, int height) {
        JLabel label = new JLabel(text);
        label.setBounds(0, posY, width, height);
        label.setFont(new Font("Andale Mono", Font.BOLD, fontSize));
        label.setForeground(new Color(255, 255, 255));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        add(label);
    }

    public void licenceWindow() {
        setTitle("Terminos y Condiciones - Olympus Gym");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(28,28,28));
        setIconImage(new ImageIcon(getClass().getResource(this.urlIcon)).getImage());
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        this.createTitle("Terminos y condiciones", 25, 5, 650, 50);

        JTextArea termsArea = new JTextArea();
        termsArea.setText("""
         pon tu licencia de software
                """);
        termsArea.setEditable(false);
        termsArea.setLineWrap(true);
        termsArea.setBackground(new Color(48, 48, 48));
        termsArea.setForeground(new Color(255, 255, 255));
        termsArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(termsArea);
        scrollPane.setBounds(12, 60, 600, 300);
        add(scrollPane);
        // El JPanel es parecido al JFrame de swing 
        JPanel conteinerButtons = new JPanel();
        conteinerButtons.setLayout(new GridLayout(1, 3, 0, 5));
        conteinerButtons.setBounds(15, 360, 500, 30);
        acceptBox = new JCheckBox("Si acepto");
        acceptBox.setBackground(new Color(28,28,28));
        acceptBox.setForeground(new Color(255,255,255));
        acceptBox.addChangeListener(this);
        conteinerButtons.add(acceptBox);

        continueButton = new JButton("Continuar");
        continueButton.setBounds(180, 360, 150, 100);
        continueButton.setEnabled(false);
        continueButton.addActionListener(this);
        conteinerButtons.add(continueButton);

        denyButton = new JButton("Rechazar");
        denyButton.setBounds(200, 220, 50, 30);
        denyButton.addActionListener(this);
        conteinerButtons.add(denyButton);
        add(conteinerButtons);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == continueButton) {
            this.setVisible(false);
            DashboardGym dashboard = new DashboardGym(urlIcon);
            dashboard.ventana();
        } else if (src == denyButton) {
            System.exit(0);
        }
    }
    @Override
    public void stateChanged(ChangeEvent e) {
        if (e.getSource() == acceptBox) {
            if (acceptBox.isSelected()) {
                continueButton.setEnabled(true);
                denyButton.setEnabled(false);
            } else {
                continueButton.setEnabled(false);
                denyButton.setEnabled(true);
            }
        }
    }
}
