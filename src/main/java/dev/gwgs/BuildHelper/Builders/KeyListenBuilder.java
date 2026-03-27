package dev.gwgs.BuildHelper.Builders;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;
/**

 A KeyListener builder class to easily add key listeners to Swing components

 * @version 1
 *
 * @since Build Helper V4
 * @author Mark Kupa
 */
public class KeyListenBuilder implements KeyListener {

    private HashMap<Integer, Runnable> keyActionPressedMap = new HashMap<>();
    private HashMap<Integer, Runnable> keyActionReleasedMap = new HashMap<>();

    private KeyListenBuilder() {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyActionPressedMap.containsKey(keyEvent.getKeyCode())) {
            keyActionPressedMap.get(keyEvent.getKeyCode()).run();
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyActionReleasedMap.containsKey(keyEvent.getKeyCode())) {
            keyActionReleasedMap.get(keyEvent.getKeyCode()).run();
        }
    }

    public KeyListenBuilder pressedAction(int keyCode, Runnable action) {
        keyActionPressedMap.put(keyCode, action);
        return this;
    }

    public KeyListenBuilder releasedAction(int keyCode, Runnable action) {
        keyActionReleasedMap.put(keyCode, action);
        return this;
    }


    public static KeyListenBuilder Builder() {
        return new KeyListenBuilder();
    }
}
