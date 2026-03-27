package dev.gwgs.BuildHelper.Builders;

import javax.swing.*;
import java.awt.event.ActionListener;

/**

 A JButton builder class to easily create JButton instances in one line

 * @version 2
 *
 * @since Build Helper V3
 * @author Mark Kupa
 */
public class JButtonBuilder extends AbstractJComponentBuilder<JButton, JButtonBuilder> {


    @Override
    protected JButtonBuilder self() {
        return this;
    }

    protected JButtonBuilder(JButton object) {
        super(object);
    }

    public static JButtonBuilder Builder() {
        return new JButtonBuilder(new JButton());
    }

    public static JButtonBuilder Builder(JButton field) {
        return new JButtonBuilder(field);
    }


    public JButtonBuilder setText(String text) {
        object.setText(text);
        return this;
    }

    public JButtonBuilder addActionListener(ActionListener listener) {
        object.addActionListener(listener);
        return this;
    }
}
