import javax.swing.*;
import java.awt.*;


public class GuiExample {
    JFrame frame;
    JPanel panel;
    JButton button;
    JLabel label;
    JTextField textField;
    public GuiExample(){
        frame = new JFrame();
        panel = new JPanel();
        button = new JButton("Click me");
        textField = new JTextField();
        label = new JLabel();
        //Layout
        panel.setBorder(BorderFactory.createEmptyBorder(30,30,10,30));
        panel.setLayout(new GridLayout(100,200));
        panel.add(button);
        panel.setBackground(Color.DARK_GRAY);

        //Window
        frame.setPreferredSize(new Dimension(1366,768));
        frame.setResizable(false);
        frame.add(panel,BorderLayout.CENTER);
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("Student GUI");
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args){
       new GuiExample();
    }
}
