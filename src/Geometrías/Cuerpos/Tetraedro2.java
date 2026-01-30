package Geometrías.Cuerpos;


import Geometrías.Arista;
import Geometrías.Punto;
import Geometrías.Vector;

public class Tetraedro2 extends Cuerpo{

    public Tetraedro2(Punto centroide, double semiapotema) {
        super(4, 6);

        Vector va = new Vector(0,semiapotema,0);

        Vector vb = new Vector(0,semiapotema,0);
        vb.rota(Math.toRadians(150),Math.toRadians(0),0);

        Vector vc = new Vector(0,semiapotema,0);
        vc.rota(Math.toRadians(150),Math.toRadians(120),0);

        Vector vd = new Vector(0,semiapotema,0);
        vd.rota(Math.toRadians(150),Math.toRadians(240),0);

        this.puntos[0] = new Punto(centroide.x(),
                centroide.y(),
                centroide.z());

        this.puntos[1] = new Punto(centroide.x(),
                centroide.y(),
                centroide.z());

        this.puntos[2] = new Punto(centroide.x(),
                centroide.y(),
                centroide.z());

        this.puntos[3] = new Punto(centroide.x(),
                centroide.y(),
                centroide.z());

        this.puntos[0].muevete(va);
        this.puntos[1].muevete(vb);
        this.puntos[2].muevete(vc);
        this.puntos[3].muevete(vd);

        this.aristas[0] = new Arista(this.puntos[0], this.puntos[1]);
        this.aristas[1] = new Arista(this.puntos[0], this.puntos[2]);
        this.aristas[2] = new Arista(this.puntos[0], this.puntos[3]);
        this.aristas[3] = new Arista(this.puntos[1], this.puntos[2]);
        this.aristas[4] = new Arista(this.puntos[2], this.puntos[3]);
        this.aristas[5] = new Arista(this.puntos[3], this.puntos[1]);

    }

}


