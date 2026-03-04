import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonPetApp extends JFrame implements ActionListener {

    // Radio buttons
    private final JRadioButton birdButton;
    private JRadioButton catButton;
    private JRadioButton dogButton;
    private JRadioButton rabbitButton;
    private JRadioButton pigButton;

    // Image label
    private JLabel imageLabel;

    public RadioButtonPetApp() {

        setTitle("Radio Button Pet Selector");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // =============================
        // LEFT PANEL - RADIO BUTTONS
        // =============================
        JPanel radioPanel = new JPanel(new GridLayout(5, 1));
        radioPanel.setBorder(BorderFactory.createTitledBorder("Select a Pet"));

        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        // Group radio buttons
        ButtonGroup group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(rabbitButton);
        group.add(pigButton);

        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(rabbitButton);
        radioPanel.add(pigButton);

        // =============================
        // RIGHT PANEL - IMAGE DISPLAY
        // =============================
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBorder(BorderFactory.createTitledBorder("Pet Image"));
        imagePanel.add(imageLabel, BorderLayout.CENTER);

        add(radioPanel, BorderLayout.WEST);
        add(imagePanel, BorderLayout.CENTER);

        // Add listeners
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);
    }

    // =============================
    // METHOD TO LOAD & SCALE IMAGE
    // =============================
    private void setPetImage(String imageName) {

        java.net.URL imgURL = getClass().getResource("/images/" + imageName);

        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            Image img = icon.getImage();
            Image scaledImg = img.getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImg));
        } else {
            imageLabel.setIcon(null);
            System.out.println("Image not found: " + imageName);
        }
    }

    // =============================
    // ACTION PERFORMED (Using isSelected)
    // =============================
    @Override
    public void actionPerformed(ActionEvent e) {

        if (birdButton.isSelected()) {
            setPetImage("bird.jpg");
            JOptionPane.showMessageDialog(this, "You Selected: Bird");
        }
        else if (catButton.isSelected()) {
            setPetImage("cat.jpg");
            JOptionPane.showMessageDialog(this, "You Selected: Cat");
        }
        else if (dogButton.isSelected()) {
            setPetImage("dog.jpg");
            JOptionPane.showMessageDialog(this, "You Selected: Dog");
        }
        else if (rabbitButton.isSelected()) {
            setPetImage("rabbit.jpg");
            JOptionPane.showMessageDialog(this, "You Selected: Rabbit");
        }
        else if (pigButton.isSelected()) {
            setPetImage("pig.jpg");
            JOptionPane.showMessageDialog(this, "You Selected: Pig");
        }
    }

    // =============================
    // MAIN METHOD
    // =============================
    public static void main(String[] args) {

        EventQueue.invokeLater(() ->
                new RadioButtonPetApp().setVisible(true)
        );
    }
}