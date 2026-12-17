package Java_Swing_project.main;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ContactForm extends JFrame {
    
    private JTextField name_field, email_field;
    private JRadioButton male, female;
    private JCheckBox checkBox;

    public ContactForm() {
        super("Contact form");
        super.setBounds(200, 200, 350, 200);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container container = super.getContentPane();
        container.setLayout(new GridLayout(5, 2, 2, 10));

        JLabel name = new JLabel("Name: ");
        name_field = new JTextField("", 1);
        
        JLabel email = new JLabel("Email: ");
        email_field = new JTextField("", 1);

        container.add(name);
        container.add(name_field);
        container.add(email);
        container.add(email_field);

        male = new JRadioButton("male");
        female = new JRadioButton("female");

        male.setSelected(true);
        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        container.add(male);
        container.add(female);

        checkBox = new JCheckBox("Do you agree?", true);
        container.add(checkBox);

        JButton btn = new JButton("Send");
        container.add(btn);

        btn.addActionListener(new ButtonEventManager());
    }
    
    class ButtonEventManager implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            String name = name_field.getText();
            String email = email_field.getText();

            String isMale = "Male";

            if(!male.isSelected())
                isMale = "Female";

            boolean isChecked = checkBox.isSelected();

            JOptionPane.showMessageDialog(null, 
            "\nYour email: " + email +
            "\nYou are: " + isMale +
            "\nDo you agree? " + isChecked,
            "Hi, " + name, 
            JOptionPane.PLAIN_MESSAGE);
        }}
}
