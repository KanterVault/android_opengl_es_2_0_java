package com.zaga.testoldgame.utils;

import android.util.Log;
import android.opengl.GLES20;

public class Utils {
    public static class Sizes {
        public static final int SIZEOF_FLOAT = 4;
        public static final int SIZEOF_INT = 4;
        public static final int SIZEOF_SHORT = 2;
        public static final int SIZEOF_BYTE = 1;
    }

    public static void CheckGlError(String operation) {
        int error;
        while ((error = GLES20.glGetError()) != GLES20.GL_NO_ERROR) {
            Log.e("GL ERRORS", operation + ": glError " + error);
        }
    }
}
