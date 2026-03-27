package dev.gwgs.BuildHelper.Builders;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.util.function.Supplier;

/**

 A generic builder class that provides an easy way to build JComponents anywhere. However, this builder is limited to shared and generic properties that all
 JComponents share

 * @version 2
 *
 * @since Build Helper V4
 * @param <T> The JComponent type the builder is used for
 * @author Mark Kupa
 */
public class GenericJComponentBuilder<T extends JComponent> {

    private final T object;


    private GenericJComponentBuilder(T object) {
        this.object = object;
    }

    public static <B extends JComponent> GenericJComponentBuilder<B> Builder(Supplier<B> supp) {
        return new GenericJComponentBuilder<B>(supp.get());
    }

    public GenericJComponentBuilder<T> setBackground(Color color) {
        object.setBackground(color);
        return this;
    }

    public GenericJComponentBuilder<T> setForeground(Color color) {
        object.setForeground(color);
        return this;
    }

    public GenericJComponentBuilder<T> setVisible(boolean bool) {
        object.setVisible(bool);
        return this;
    }

    public GenericJComponentBuilder<T> setBorder(Border border) {
        object.setBorder(border);
        return this;
    }

    public GenericJComponentBuilder<T> setBounds(Rectangle rectangle) {
        object.setBounds(rectangle);
        return this;
    }

    public GenericJComponentBuilder<T> setFont(int size) {
        object.setFont(new Font(object.getFont().getFontName(), object.getFont().getStyle(), size));
        return this;
    }

    public GenericJComponentBuilder<T> setFont(int style, int size) {
        object.setFont(new Font(object.getFont().getFontName(), style, size));
        return this;
    }

    public GenericJComponentBuilder<T> setFont(String name, int style, int size) {
        object.setFont(new Font(name, style, size));
        return this;
    }

    public T build() {
        return object;
    }
}
