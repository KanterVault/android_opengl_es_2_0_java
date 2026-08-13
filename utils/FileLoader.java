package com.zaga.testoldgame.utils;

import java.io.IOException;
import java.io.InputStream;
import android.content.res.AssetManager;

public class FileLoader {
    public static String LoadTextFile(String path, AssetManager assetManager) {
        try {
            InputStream stream = assetManager.open(path);
            byte[] data = new byte[stream.available()];
            stream.read(data);
            stream.close();
            return new String(data, "UTF-8");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
