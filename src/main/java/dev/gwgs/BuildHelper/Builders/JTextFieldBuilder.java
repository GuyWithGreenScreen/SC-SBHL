package dev.gwgs.BuildHelper.Builders;

import javax.swing.*;

/**

 A JTextField builder class to easily create JTextField instances in one line

 * @version 2
 *
 * @since Build Helper V3
 * @author Mark Kupa
 */
public class JTextFieldBuilder extends AbstractJComponentBuilder<JTextField, JTextFieldBuilder> {

    protected JTextFieldBuilder(JTextField object) {
        super(object);
    }

    @Override
    protected JTextFieldBuilder self() {
        return this;
    }

    public static JTextFieldBuilder Builder() {
        return new JTextFieldBuilder(new JTextField());
    }

    public static JTextFieldBuilder Builder(JTextField field) {
        return new JTextFieldBuilder(field);
    }


    public JTextFieldBuilder setText(String text) {
        object.setText(text);
        return this;
    }

    public JTextFieldBuilder setEditability(boolean bool) {
        object.setEditable(bool);
        return this;
    }

}
