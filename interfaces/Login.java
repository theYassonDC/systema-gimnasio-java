package interfaces;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

// import javax.swing.event.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.awt.*;

public class Login extends JFrame implements ActionListener {
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;
    String urlIcon;

    public Login(String urlIcon) {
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

    private BufferedImage createLogo() {
        ImageIcon img = new ImageIcon(getClass().getResource(this.urlIcon));
        int width = 145;
        int height = 125;
        BufferedImage imgRezise = new BufferedImage(
            width, 
            height, 
            BufferedImage.TYPE_INT_ARGB
        );
        Graphics2D g2d = imgRezise.createGraphics();
        g2d.drawImage(img.getImage(), 0, 0, width, height, null);
        g2d.dispose();
        return imgRezise;
    }

    public void loginWindow() {
        setTitle("Olympus Gym Login");
        setSize(350, 450);
        setLocation(0,0);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(28,28,28));
        setIconImage(new ImageIcon(getClass().getResource(this.urlIcon)).getImage());
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel conteiner = new JPanel();
        conteiner.setLayout(new GridLayout(4, 1, 15, 0));
        conteiner.setBounds(50, 1, 250, 450);
        conteiner.setBorder(new EmptyBorder(205, 15, 10, 15));
        conteiner.setBackground(new Color(28, 28, 28));

        BufferedImage imgRezise = createLogo();
        ImageIcon imgFinal = new ImageIcon(imgRezise);
        JLabel logoLabel = new JLabel(imgFinal);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        logoLabel.setBounds(0, 5,350,120);
		add(logoLabel);

        this.createTitle("Sistema para gimnasio", 20, 120, 350, 50);

        userField = new JTextField();
        userField.setFont(new Font("Andale Mono", Font.PLAIN, 14));
        userField.setForeground(new Color(255, 255, 255));
        userField.setBackground(new Color(45,45,45));
        userField.setCaretColor(new Color(255,255,255));
        TitledBorder border1 = BorderFactory.createTitledBorder("Usuario");
        border1.setTitleColor(new Color(255, 255, 255));
        userField.setBorder(border1);
        conteiner.add(userField);

        passField = new JPasswordField();
        passField.setFont(new Font("Andale Mono", Font.PLAIN, 14));
        passField.setForeground(new Color(255, 255, 255));
        passField.setBackground(new Color(45,45,45));
        passField.setCaretColor(new Color(255,255,255));
        TitledBorder border2 = BorderFactory.createTitledBorder("Contraseña");
        border2.setTitleColor(new Color(255, 255, 255));
        passField.setBorder(border2);
        conteiner.add(passField);

        loginButton = new JButton("Iniciar Sesión");
        loginButton.setFont(new Font("Andale Mono", Font.BOLD, 14));
        loginButton.setForeground(new Color(0, 0, 0));
        loginButton.addActionListener(this);
        conteiner.add(loginButton);

        JLabel footer = new JLabel("@ 2025 de Olympus gym todos los derechos reservados.");
        footer.setFont(new Font("Andale Mono", Font.PLAIN, 10));
        footer.setForeground(new Color(255, 255, 255));
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        conteiner.add(footer);
        add(conteiner);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String username = userField.getText();
        String password = new String(passField.getPassword());
        if (e.getSource() == loginButton) {
            if (username.equals("admin") && password.equals("12345")) {
                Licence licenceWindow = new Licence(this.urlIcon);
                this.setVisible(false);
                licenceWindow.licenceWindow();
            } else {
                JOptionPane.showMessageDialog(this, "Contraseña o nombre de usuario invalidos", "Auth Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
