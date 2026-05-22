import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class HotelBookingSystem {
    public static void main(String[] args) {
        JFrame frame=new JFrame("HOTEL BOOKING:");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel namLabel=new JLabel("NAME:");
        JTextField namField=new JTextField();
        JLabel roomLabel=new JLabel("ROOM TYPE:");
        String[] rooms={"Single","Double","Suite"};
        JComboBox<String>roomBox=new JComboBox<>(rooms);
        JButton booButton=new JButton("BOOK NOW:");
        JTextArea resulArea=new JTextArea();
        frame.setLayout(new GridLayout(5,1));
        frame.add(namLabel);
        frame.add(namField);
        frame.add(roomLabel);
        frame.add(roomBox);
        frame.add(booButton);
        frame.add(resulArea);
        booButton.addActionListener(e->{String name=namField.getText();String room=(String) roomBox.getSelectedItem();
             resulArea.setText("BOOKING CONFIRMED !\nNAME:"+name+"\nROOM:"+ room);});
             frame.setVisible(true);
    }
    
}
