package com.zaga.testoldgame;

import java.nio.ByteBuffer;
import android.opengl.GLES20;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.content.res.AssetManager;
import com.zaga.testoldgame.utils.Utils;
import com.zaga.testoldgame.utils.ModelLoader;
import com.zaga.testoldgame.utils.ShaderLoader;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class SurfaceView implements GLSurfaceView.Renderer {
    public Context context;
    public AssetManager assetManager;

    public SurfaceView(Context ctx, AssetManager am) {
        context = ctx;
        assetManager = am;
    }

    int[] buffers = new int[2];
    Object[] model;
    int prog = -1;

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);

        model = ModelLoader.LoadModel("models/player.obj", assetManager);

        prog = ShaderLoader.CompileShaders(
            "shaders/unlit.vert",
            "shaders/unlit.frag",
            assetManager);

        GLES20.glGenBuffers(2, buffers, 0);

        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, buffers[0]);
        GLES20.glBufferData(
                GLES20.GL_ARRAY_BUFFER,
                ((ByteBuffer)model[0]).capacity(),
                ((ByteBuffer)model[0]),
                GLES20.GL_STATIC_DRAW);

        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, buffers[1]);
        GLES20.glBufferData(
                GLES20.GL_ELEMENT_ARRAY_BUFFER,
                ((ByteBuffer)model[1]).capacity(),
                ((ByteBuffer)model[1]),
                GLES20.GL_STATIC_DRAW);
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        GLES20.glViewport(0, 0, width, height);
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);

        GLES20.glUseProgram(prog);

        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, buffers[0]);
        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, buffers[1]);

        int positionLoc = GLES20.glGetAttribLocation(prog, "vPosition");
        int uvLoc = GLES20.glGetAttribLocation(prog, "vUV");
        GLES20.glVertexAttribPointer(positionLoc, 3, GLES20.GL_FLOAT, false, Utils.Sizes.SIZEOF_FLOAT * 5, 0);
        GLES20.glVertexAttribPointer(uvLoc, 2, GLES20.GL_FLOAT, false, Utils.Sizes.SIZEOF_FLOAT * 5, Utils.Sizes.SIZEOF_FLOAT * 3);

        GLES20.glEnableVertexAttribArray(positionLoc);
        GLES20.glEnableVertexAttribArray(uvLoc);
        GLES20.glDrawElements(GLES20.GL_TRIANGLES, (int)model[3], GLES20.GL_UNSIGNED_SHORT, 0);
        GLES20.glDisableVertexAttribArray(positionLoc);
        GLES20.glDisableVertexAttribArray(uvLoc);
    }
}