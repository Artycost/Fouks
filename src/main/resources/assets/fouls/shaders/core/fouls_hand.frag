#version 150
in vec2 vUV;
uniform float GameTime;
uniform sampler2D Sampler0;
out vec4 fragColor;
void main(){vec4 base=texture(Sampler0,vUV);float wave=sin(dot(vUV,vec2(18.0))+GameTime*80.0)*.5+.5;vec3 tint=mix(vec3(.15,.55,1.0),vec3(1.0,.18,.72),wave);float rim=smoothstep(.35,.95,max(vUV.x,vUV.y));fragColor=vec4(base.rgb*(.65+.35*wave)+tint*(.18+.12*rim),base.a);}
