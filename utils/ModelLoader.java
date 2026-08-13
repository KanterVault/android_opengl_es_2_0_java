package com.zaga.testoldgame.utils;

import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import android.content.res.AssetManager;

public class ModelLoader {
    public static Object[] LoadModel(String path, AssetManager assetManager) {
        String data = FileLoader.LoadTextFile(path, assetManager);
        ArrayList<Float> vertices = new ArrayList<>();
        ArrayList<Float> uvs = new ArrayList<>();
        ArrayList<Integer> indices = new ArrayList<>();
        ArrayList<Integer> vIndices = new ArrayList<>();
        ArrayList<Integer> tIndices = new ArrayList<>();

        String[] lines = data.split("\n");
        for (String line : lines) {
            String[] parts = line.trim().split("\\s+");
            if (parts[0].equals("v")) {
                vertices.add(Float.parseFloat(parts[1]));
                vertices.add(Float.parseFloat(parts[2]));
                vertices.add(Float.parseFloat(parts[3]));
            } else if (parts[0].equals("vt")) {
                uvs.add(Float.parseFloat(parts[1]));
                uvs.add(Float.parseFloat(parts[2]));
            } else if (parts[0].equals("f")) {
                for (int i = 1; i < parts.length; i++) {
                    String[] faceParts = parts[i].split("/");
                    vIndices.add(Integer.parseInt(faceParts[0]) - 1);
                    tIndices.add(Integer.parseInt(faceParts[1]) - 1);
                }
            }
        }

        float[] vertexData = new float[vIndices.size() * 5];
        for (int i = 0; i < vIndices.size(); i++) {
            int vi = vIndices.get(i);
            int ti = tIndices.get(i);
            vertexData[i * 5] = vertices.get(vi * 3);
            vertexData[i * 5 + 1] = vertices.get(vi * 3 + 1);
            vertexData[i * 5 + 2] = vertices.get(vi * 3 + 2);
            vertexData[i * 5 + 3] = uvs.get(ti * 2);
            vertexData[i * 5 + 4] = uvs.get(ti * 2 + 1);
            indices.add(i);
        }

        ByteBuffer vertexBuffer = ByteBuffer.allocateDirect(vertexData.length * 4);
        vertexBuffer.order(ByteOrder.nativeOrder());
        vertexBuffer.asFloatBuffer().put(vertexData);
        vertexBuffer.position(0);

        short[] indexArray = new short[indices.size()];
        for (int i = 0; i < indices.size(); i++) {
            indexArray[i] = indices.get(i).shortValue();
        }

        ByteBuffer indexBuffer = ByteBuffer.allocateDirect(indexArray.length * 2);
        indexBuffer.order(ByteOrder.nativeOrder());
        indexBuffer.asShortBuffer().put(indexArray);
        indexBuffer.position(0);

        int vertexCount = vIndices.size();
        int indexCount = indices.size();

        return new Object[]{vertexBuffer, indexBuffer, vertexCount, indexCount};
    }
}
