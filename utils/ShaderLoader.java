package com.zaga.testoldgame.utils;

import android.util.Log;
import android.opengl.GLES20;
import android.content.res.AssetManager;

public class ShaderLoader {
    private static void CompileShader(int shaderInt, String shaderCode) {
        int[] compileStatus = new int[1];
        GLES20.glShaderSource(shaderInt, shaderCode);
        GLES20.glCompileShader(shaderInt);
        GLES20.glGetShaderiv(shaderInt, GLES20.GL_COMPILE_STATUS, compileStatus, 0);
        if (compileStatus[0] == 0) {
            Log.e("GAME SHADERS", "Failed to compile shader: " + GLES20.glGetShaderInfoLog(shaderInt));
            GLES20.glDeleteShader(shaderInt);
        }
    }

    public static int CompileShaders(String vertPath, String fragPath, AssetManager assetManager) {
        int vert = GLES20.glCreateShader(GLES20.GL_VERTEX_SHADER);
        int frag = GLES20.glCreateShader(GLES20.GL_FRAGMENT_SHADER);

        String vertCode = FileLoader.LoadTextFile(vertPath, assetManager);
        String fragCode = FileLoader.LoadTextFile(fragPath, assetManager);

        CompileShader(vert, vertCode);
        CompileShader(frag, fragCode);

        int prog = GLES20.glCreateProgram();
        GLES20.glAttachShader(prog, vert);
        GLES20.glAttachShader(prog, frag);
        GLES20.glLinkProgram(prog);

        int[] linkStatus = new int[1];
        GLES20.glGetProgramiv(prog, GLES20.GL_LINK_STATUS, linkStatus, 0);
        if (linkStatus[0] == 0) {
            Log.e("GAME SHADERS", "Failed to link program: " + GLES20.glGetProgramInfoLog(prog));
            GLES20.glDeleteProgram(prog);
            GLES20.glDeleteShader(vert);
            GLES20.glDeleteShader(frag);
        }

        GLES20.glDetachShader(prog, vert);
        GLES20.glDetachShader(prog, frag);
        GLES20.glDeleteShader(vert);
        GLES20.glDeleteShader(frag);
        return prog;
    }
}
