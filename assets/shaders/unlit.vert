attribute vec3 vPosition;
attribute vec2 vUV;

varying vec2 fUV;

void main()
{
    fUV = vUV;
    gl_Position = vec4(vPosition, 1.0);
}