package dev.gwgs.BuildHelper.Builders;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**

 A KeyBinding builder class to easily map key bindings to Swing components

 * @version 2
 *
 * @since Build Helper V4
 * @author Mark Kupa
 */
public class KeyBindingBuilder {

    public InputMap inputMap;
    public ActionMap actionMap;

    private KeyBindingBuilder(InputMap im, ActionMap am) {
        this.inputMap = im;
        this.actionMap = am;
    }

    public KeyBindingBuilder pressedAction(String key, Runnable action) {
        inputMap.put(KeyStroke.getKeyStroke(key), key);
        actionMap.put(key, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                action.run();
            }
        });
        return this;
    }


    public static KeyBindingBuilder Builder(InputMap im, ActionMap am) {
        return new KeyBindingBuilder(im, am);
    }
}
