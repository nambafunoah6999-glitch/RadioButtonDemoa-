import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RadioButtonDemo extends JFrame implements ActionListener {
    
    JRadioButton birdButton;
    JRadioButton catButton;
    JRadioButton dogButton;
    JRadioButton rabbitButton;
    JRadioButton pigButton;
    
    ButtonGroup buttonGroup;
    
    JLabel messageLabel;
    
    public RadioButtonDemo() {
        
        setTitle("My Pet Selector");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        
        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");
        
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);
        
        buttonGroup = new ButtonGroup();
        buttonGroup.add(birdButton);
        buttonGroup.add(catButton);
        buttonGroup.add(dogButton);
        buttonGroup.add(rabbitButton);
        buttonGroup.add(pigButton);
        
        JPanel panel1 = new JPanel();
        panel1.setLayout(new GridLayout(5, 1));
        panel1.setBorder(BorderFactory.createTitledBorder("Pick a pet please"));
        
        panel1.add(birdButton);
        panel1.add(catButton);
        panel1.add(dogButton);
        panel1.add(rabbitButton);
        panel1.add(pigButton);
        
        messageLabel = new JLabel("No pet selected yet");
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        add(panel1);
        add(messageLabel);
        
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent e) {
        
        String pet = "";
        
        if (e.getSource() == birdButton) {
            pet = "a Bird";
        } else if (e.getSource() == catButton) {
            pet = "a Cat";
        } else if (e.getSource() == dogButton) {
            pet = "a Dog";
        } else if (e.getSource() == rabbitButton) {
            pet = "a Rabbit";
        } else if (e.getSource() == pigButton) {
            pet = "a Pig";
        }
        
        messageLabel.setText("You picked: " + pet);
        
        JOptionPane.showMessageDialog(this, "Wow! You like " + pet + "!");
        
    }
    
    public static void main(String[] args) {
        
        new RadioButtonDemo();
        
    }
}