package dev.gwgs.BuildHelper.Handlers;

import javax.swing.*;
import java.awt.*;

/**

 A JFrame handler class to easily create and manipulate a JFrame window

 * @version 1

 * @since Build Helper V2

 * @author Mark Kupa

 **/


public class FrameHandler extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;


    public JPanel getContentPane() {
        return contentPane;
    }


    public FrameHandler(String title, Rectangle bounds, Color bg) {
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setBounds(bounds);
        this.contentPane = new JPanel();
        this.contentPane.setBackground(bg);
        this.setContentPane(this.contentPane);
        this.contentPane.setLayout(null);
        this.setResizable(false);
        this.setTitle(title);

        this.setVisible(true);

    }
}
