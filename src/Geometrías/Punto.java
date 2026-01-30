package Geometrías;

import Interfaz.Ventana;

import java.awt.*;

public class Punto extends Geometria {
    protected double x, y, z;

    private double xPantalla, yPantalla, zPantalla;

    public Punto(double x, double y, double z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double x(){
        return this.x;
    }
    public double y(){
        return this.y;
    }
    public double z(){
        return this.z;
    }

    public int xPantalla(){
        return (int) this.xPantalla;
    }

    int yPantalla(){
        return (int) this.yPantalla;
    }

    @Override
    public void pintate(Graphics2D g2d) {

        if(zPantalla < 0 ){
            return;
        }

        //Se tiene que haber proyectado el puncto con anterioridad

        g2d.setColor(Color.BLUE);
        g2d.fillOval((int) xPantalla - 10, (int) yPantalla - 10, 20, 20);
    }

    @Override
    public void muevete(Vector vector) {
        this.x += vector.x();
        this.y += vector.y();
        this.z += vector.z();
    }

    @Override
    public void gira(double[] angulos, Punto centroGiro) {
        giraX(angulos[0], centroGiro);
        giraY(angulos[1], centroGiro);
        giraZ(angulos[2], centroGiro);
    }

    public void giraX(double angX, Punto centroGiro){

        double x = this.x - centroGiro.x;
        double y = this.y - centroGiro.y;
        double z = this.z - centroGiro.z;

        //Rotación en X
        double xr = x;
        double yr = y * Math.cos(angX) + z*Math.sin(angX);
        double zr = - y * Math.sin(angX) + z * Math.cos(angX);

        this.x = xr + centroGiro.x;
        this.y = yr + centroGiro.y;
        this.z = zr + centroGiro.z;
    }

    public void giraY(double angY, Punto centroGiro){

        double x = this.x - centroGiro.x;
        double y = this.y - centroGiro.y;
        double z = this.z - centroGiro.z;

        //Rotación en Y
        double xr = x * Math.cos(angY) - z * Math.sin(angY);
        double yr = y;
        double zr = x * Math.sin(angY) + z * Math.cos(angY);

        this.x = xr + centroGiro.x;
        this.y = yr + centroGiro.y;
        this.z = zr + centroGiro.z;
    }

    public void giraZ(double angZ, Punto centroGiro){

        double x = this.x - centroGiro.x;
        double y = this.y - centroGiro.y;
        double z = this.z - centroGiro.z;

        //Rotación en Z
        double xr = y * Math.sin(angZ) + x * Math.cos(angZ);
        double yr = y * Math.cos(angZ) - x * Math.sin(angZ);
        double zr = z;

        this.x = xr + centroGiro.x;
        this.y = yr + centroGiro.y;
        this.z = zr + centroGiro.z;
    }

    @Override
    public void proyectate(Camara camara) {
        Vector vProyeccion = new Vector(camara, this);
        //Obtenemos las 3 componentes de los ejes de la cámara
        double[] componentes = camara.proyecta(vProyeccion);

        double cHorizontal = componentes[0];
        double cVertical = componentes[1];
        double cProfundidad = componentes[2];

        double zPantalla = cProfundidad;

        if(cProfundidad < 0){
            zPantalla = -cProfundidad;
        }

        xPantalla = cHorizontal/zPantalla;
        yPantalla = cVertical/zPantalla;

        xPantalla = (Ventana.ancho/10.0 * xPantalla + (double) Ventana.ancho /2);
        yPantalla = (Ventana.alto/10.0 * yPantalla + (double) Ventana.alto /2);
        yPantalla = Ventana.alto - yPantalla;
    }

}
