package com.zaga.testoldgame;

import android.os.Bundle;
import android.view.View;
import android.app.Activity;
import android.widget.Button;
import android.opengl.GLSurfaceView;

public class Main extends Activity {
    private GLSurfaceView glView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Находим GLSurfaceView
        glView = findViewById(R.id.glsurfaceview);

        // Настраиваем OpenGL (НЕ прозрачный)
        glView.setEGLContextClientVersion(2); // для OpenGL ES 2.0
        glView.setRenderer(new SurfaceView(getApplicationContext(), getAssets()));

        // ВАЖНО: гарантируем, что GLSurfaceView НЕ на вершине
        glView.setZOrderOnTop(false); // по умолчанию false, но явно указываем

        // Кнопки находятся в разметке, просто вешаем слушатели
        Button button1 = findViewById(R.id.button1);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });

        Button button2 = findViewById(R.id.button2);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        glView.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        glView.onResume();
    }
}
