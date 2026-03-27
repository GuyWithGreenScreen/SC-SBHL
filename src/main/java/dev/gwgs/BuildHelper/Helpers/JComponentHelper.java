package dev.gwgs.BuildHelper.Helpers;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionListener;

/**

 Helper to create Swing components more easily made for my computer programming 11 course.


 * @version 1

 * @since Build Helper V1

 * @deprecated Use a specific or generic JComponent builder in the Builders package instead

  * @author Mark Kupa

 **/

@Deprecated()
public class JComponentHelper {

    @Deprecated()
    public static JTextArea makeText(String text, int x, int y, int width, int height, int size) {
        JTextArea temp = new JTextArea();
        temp.setEditable(false);
        temp.setLineWrap(true);
        temp.setFont(new Font("Monospaced", 1, size));
        temp.setText(text);
        temp.setBounds(x, y, width, height);
        return temp;
    }

    @Deprecated()
    public static JTextField makeTextField(int x, int y, int width, int height, int size) {
        JTextField temp = new JTextField();
        temp.setFont(new Font("Monospaced", Font.BOLD, size));
        temp.setBounds(x, y, width, height);
        return temp;
    }

    @Deprecated()
    public static JLabel makeLabel(String text, int x, int y, int width, int height, int size) {
        JLabel temp = new JLabel();
        temp.setFont(new Font("Monospaced", 1, size));
        temp.setText(text);
        temp.setBounds(x, y, width, height);
        return temp;
    }

    @Deprecated()
    public static JTextArea makeBG(int x, int y, int width, int height, Color color) {
        JTextArea temp = new JTextArea();
        temp.setEditable(false);
        temp.setLineWrap(true);
        temp.setFont(new Font("Monospaced", 1, 1));
        temp.setText("");
        temp.setBounds(x, y, width, height);
        temp.setBackground(color);
        return temp;
    }

    @Deprecated()
    public static JButton makeButton(int x, int y, int width, int height, String text, ActionListener listener) {
        JButton temp = new JButton(text);
        temp.setBorder(new LineBorder(new Color(0, 0, 0)));
        temp.addActionListener(listener);
        temp.setBounds(x, y, width, height);
        return temp;
    }

}
