package dev.gwgs.BuildHelper.Builders;

import javax.swing.*;

/**

 A JTextArea builder class to easily create JTextArea instances in one line

 * @version 1
 *
 * @since Build Helper V3
 * @author Mark Kupa
 */
public class JTextAreaBuilder extends AbstractJComponentBuilder<JTextArea, JTextAreaBuilder> {

    private JTextAreaBuilder(JTextArea object) {
        super(object);
    }

    @Override
    protected JTextAreaBuilder self() {
        return this;
    }


    public static JTextAreaBuilder Builder() {
        return new JTextAreaBuilder(new JTextArea());
    }

    public static JTextAreaBuilder Builder(JTextArea field) {
        return new JTextAreaBuilder(field);
    }


    public JTextAreaBuilder setText(String text) {
        object.setText(text);
        return this;
    }

    public JTextAreaBuilder setEditability(boolean bool) {
        object.setEditable(bool);
        return this;
    }


}
