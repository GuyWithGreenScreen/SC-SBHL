package dev.gwgs.BuildHelper.Handlers;

import dev.gwgs.BuildHelper.Helpers.RowColHelper;
import dev.gwgs.BuildHelper.Helpers.Vec2i;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.function.Supplier;

/**

 A generic handler class to create two-dimensional arrays of JComponents children.

 * @version 3

 * @since Build Helper V2

 * @author Mark Kupa

 **/

public class JComponentArrHandler<T extends JComponent> {


    public final int objectPad;
    public final Rectangle objectDimensions;
    public final Vec2i startingPos;
    public final RowColHelper layout;
    private int addedTotal = 0;

    public int getAddedTotal() {
        return addedTotal;
    }

    private ArrayList<ArrayList<T>> objectList;

    public JComponentArrHandler(int objectWidth, int objectHeight, int x, int y, int objectPadding, RowColHelper layout) {
        this.objectDimensions = new Rectangle(objectWidth, objectHeight);
        this.startingPos = new Vec2i(x, y);
        this.layout = layout;
        this.objectPad = objectPadding;
        objectList = new ArrayList<ArrayList<T>>(layout.cols);
        for (int i = 0; i < layout.cols; i++) {
            objectList.add(new ArrayList<>());
        }
    }

    public ArrayList<ArrayList<T>> getObjectList() {
        return this.objectList;
    }

    public ArrayList<T> getFlatArray() {
        ArrayList<T> out = new ArrayList<>();
        for (ArrayList<T> list : objectList) {
            out.addAll(list);
        }
        return out;
    }

    public int getLastY() {
        T lastObject = objectList.getLast().getLast();
        return lastObject.getY() + lastObject.getHeight();
    }

    public int getLastX() {
        T lastObject = objectList.getLast().getLast();
        return lastObject.getX() + lastObject.getWidth();
    }

    public void fillEmptyWithObject(Supplier<T> factory) {
        int size = layout.getSize() - addedTotal;
        for (int i = 0; i < size; i++) {
            T object = factory.get();
            addObject(object);
        }
    }

    public void addObject(Supplier<T> factory) {
        addObject(factory.get());
    }


    public void addObject(T object) {
        int listSize = addedTotal;
        int x = startingPos.x+(((listSize%layout.rowSize))*(objectDimensions.width + objectPad));
        int y = startingPos.y+((layout.getCol(listSize))*(objectDimensions.height + objectPad));
        object.setBounds(x, y, objectDimensions.width, objectDimensions.height);

        objectList.get(layout.getCol(listSize)).add(object);
        addedTotal++;
    }


    public void addObjectsToFrame(JPanel frame) {
        for (ArrayList<T> list : objectList) {
            for (T object : list) {
                frame.add(object);
            }
        }
    }
}
