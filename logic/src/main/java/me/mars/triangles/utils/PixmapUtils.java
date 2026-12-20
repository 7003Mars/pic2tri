package me.mars.triangles.utils;

import arc.files.Fi;
import arc.graphics.Pixmap;
import arc.graphics.PixmapIO;

public class PixmapUtils {
    public static Pixmap loadPixmap(Fi path) {
        return Prefs.javaPixmapLoader ? PixmapIO.readPNG(path) : new Pixmap(path);
    }

    /**
     * Loads a pixmap from the given path, flips it vertically, and resizes it to the specified dimensions.
     * @param path the path to the pixmap file
     * @param imageWidth the desired width of the resized pixmap
     * @param imageHeight the desired height of the resized pixmap
     * @return the resized and flipped pixmap
     */
    public static Pixmap loadPixmapFlipped(Fi path, int imageWidth, int imageHeight) {

        Pixmap origin = PixmapUtils.loadPixmap(path);
        Pixmap flipped = origin.flipY();
        Pixmap resized = new Pixmap(imageWidth, imageHeight);
        resized.draw(flipped, 0, 0, resized.width, resized.height, true);
        origin.dispose();
        flipped.dispose();
        return resized;
    }
}
