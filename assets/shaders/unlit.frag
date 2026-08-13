precision mediump float;

varying vec2 fUV;

void main()
{
    gl_FragColor = vec4(fUV.x, fUV.y, 0.0, 1.0);
} 