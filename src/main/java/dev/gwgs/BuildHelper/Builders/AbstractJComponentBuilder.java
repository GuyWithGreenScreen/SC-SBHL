package dev.gwgs.BuildHelper.Builders;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

/**

 An abstract class made to be extended by more specific builder classes, which allows a more hassle-free creation of JComponent builders,
 as this class will already provide all the generic methods every JComponent will have

 * @version 3
 *
 * @since Build Helper V3
 * @param <T> The JComponent type the builder is made for
 * @param <C> The extending builder class
 * @author Mark Kupa
 */

public abstract class AbstractJComponentBuilder<T extends JComponent, C extends AbstractJComponentBuilder<T, C>> {

    protected T object;

    protected abstract C self();


    protected AbstractJComponentBuilder(T object) {
        this.object = object;
    }

    public C setBackground(Color color) {
        object.setBackground(color);
        return self();
    }

    public C setForeground(Color color) {
        object.setForeground(color);
        return self();
    }

    public C setVisible(boolean bool) {
        object.setVisible(bool);
        return self();
    }

    public C setBorder(Border border) {
        object.setBorder(border);
        return self();
    }

    public C setBounds(Rectangle rectangle) {
        object.setBounds(rectangle);
        return self();
    }


    public C setFont(int size) {
        object.setFont(new Font("Monospaced", Font.BOLD, size));
        return self();
    }

    public C setFont(int style, int size) {
        object.setFont(new Font("Monospaced", style, size));
        return self();
    }

    public C setFont(String name, int style, int size) {
        object.setFont(new Font(name, style, size));
        return self();
    }

    public C setFocusable(boolean bool) {
        object.setFocusable(bool);
        return self();
    }

    public T build() {
        return object;
    }
}
