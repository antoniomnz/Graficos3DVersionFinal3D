package Geometrías.Cuerpos;


import Geometrías.Arista;
import Geometrías.Punto;

public class Tetraedro extends Cuerpo{

    Tetraedro(Punto[] puntos, Arista[] aristas) {
        super(puntos, aristas);
    }

    public Tetraedro(Punto centroide, double apotema){
        super(5,8);

        this.puntos[0b000] = new Punto(centroide.x() - apotema,
                centroide.y() - apotema,
                centroide.z() - apotema);

        this.puntos[0b001] = new Punto(centroide.x() + apotema,
                centroide.y() - apotema,
                centroide.z() - apotema);

        this.puntos[0b010] = new Punto(centroide.x() - apotema,
                centroide.y() - apotema,
                centroide.z() + apotema);

        this.puntos[0b011] = new Punto(centroide.x() + apotema,
                centroide.y() - apotema,
                centroide.z() + apotema);

        this.puntos[0b100] = new Punto(centroide.x(),
                centroide.y() + apotema,
                centroide.z());

        this.aristas[0] = new Arista(puntos[0], puntos[1]);
        this.aristas[1] = new Arista(puntos[0], puntos[2]);
        this.aristas[2] = new Arista(puntos[0], puntos[4]);

        this.aristas[3] = new Arista(puntos[1], puntos[3]);
        this.aristas[4] = new Arista(puntos[1], puntos[4]);
        this.aristas[5] = new Arista(puntos[2], puntos[4]);

        this.aristas[6] = new Arista(puntos[3], puntos[2]);
        this.aristas[7] = new Arista(puntos[3], puntos[4]);

    }
}


