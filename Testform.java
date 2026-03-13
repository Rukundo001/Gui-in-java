import java.awt.*;
import java.awt.Color;
import java.awt.event.*;

class Testform {

    Testform() {
        Frame f = new Frame("User Form");
        
        
        f.setBackground(new Color(135, 206, 235));

        // First Name 
        Label l1 = new Label("First Name:");
        l1.setBounds(50, 50, 100, 30);
        TextField tf1 = new TextField();
        tf1.setBounds(160, 50, 150, 30);
        
        // key listener 
        tf1.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (tf1.getText().length() >= 20) {
                    e.consume(); 
                }
            }
        });
        f.add(l1);
        f.add(tf1);

        // Surname 
        Label l2 = new Label("Surname:");
        l2.setBounds(50, 90, 100, 30);
        TextField tf2 = new TextField();
        tf2.setBounds(160, 90, 150, 30);
     

        //key listener
        tf2.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (tf2.getText().length() >= 15) {
                    e.consume(); // Prevent more characters
                }
            }
        });
        f.add(l2);
        f.add(tf2);

        // Gender
        Label l3 = new Label("Gender:");
        l3.setBounds(50, 130, 100, 30);
        CheckboxGroup genderGroup = new CheckboxGroup();
        Checkbox male = new Checkbox("M", genderGroup, false);
        male.setBounds(160, 130, 50, 30);
        Checkbox female = new Checkbox("F", genderGroup, false);
        female.setBounds(220, 130, 50, 30);
        f.add(l3);
        f.add(male);
        f.add(female);

        // Language
        Label l4 = new Label("Languages:");
        l4.setBounds(50, 170, 100, 30);
        Checkbox kinyarwanda = new Checkbox("Kinyarwanda");
        kinyarwanda.setBounds(160, 170, 100, 30);
        Checkbox english = new Checkbox("English");
        english.setBounds(160, 200, 100, 30);
        Checkbox kiswahili = new Checkbox("Kiswahili");
        kiswahili.setBounds(160, 230, 100, 30);
        f.add(l4);
        f.add(kinyarwanda);
        f.add(english);
        f.add(kiswahili);

        // Country - with 5 countries
        Label l5 = new Label("Country:");
        l5.setBounds(50, 270, 100, 30);
        Choice country = new Choice();
        country.add("Rwanda");
        country.add("Kenya");
        country.add("Uganda");
        country.add("Tanzania");
        country.add("Burundi");
        country.setBounds(160, 270, 150, 30);
        f.add(l5);
        f.add(country);
        
        // Recommendations
        Label l6 = new Label("Recommendations:");
        l6.setBounds(50, 310, 100, 30);
        TextArea recommendations = new TextArea();
        recommendations.setBounds(160, 310, 200, 60);
        f.add(l6);
        f.add(recommendations);

        // Buttons with background colors
        Button submit = new Button("Submit");
        submit.setBounds(100, 390, 80, 30);
        submit.setBackground(new Color(144, 238, 144)); // Light green color
        
        Button cancel = new Button("Cancel");
        cancel.setBounds(200, 390, 80, 30);
        cancel.setBackground(new Color(255, 182, 193)); // Light red color
        
        f.add(submit);
        f.add(cancel);

        // Frame settings
        f.setSize(450, 500);
        f.setLayout(null);
        f.setVisible(true);
        
        // Add window listener to close the application
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        new Testform();
    }
}