package Assignment;
import javax.swing.*;
import java.awt.*;

import javax.swing.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        JButton b = new JButton("Click Me");

        b.addActionListener(e ->
            JOptionPane.showMessageDialog(f, "Hello Aneeqa")
        );

        f.add(b);
        f.setSize(300, 200);
        f.setVisible(true);
    }
}






