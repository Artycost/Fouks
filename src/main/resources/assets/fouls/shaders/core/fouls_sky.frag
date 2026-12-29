#version 150
in vec3 vPosition;
uniform float GameTime;
uniform vec3 SkyColorTop;
uniform vec3 SkyColorHorizon;
out vec4 fragColor;
float hash(vec2 p){return fract(sin(dot(p,vec2(127.1,311.7)))*43758.5453);}
float noise(vec2 p){vec2 i=floor(p),f=fract(p);f=f*f*(3.0-2.0*f);return mix(mix(hash(i),hash(i+vec2(1,0)),f.x),mix(hash(i+vec2(0,1)),hash(i+vec2(1,1)),f.x),f.y);}
void main(){vec3 d=normalize(vPosition);float h=clamp(d.y*.5+.5,0.,1.);vec3 col=mix(SkyColorHorizon,SkyColorTop,h);float clouds=noise(d.xz*4.0+GameTime*.02);col+=smoothstep(.62,.82,clouds)*vec3(.18,.12,.25);float glow=pow(max(0.,dot(d,normalize(vec3(.35,.45,.2)))),24.);col+=glow*vec3(1.0,.35,.12);fragColor=vec4(col,1.0);}
