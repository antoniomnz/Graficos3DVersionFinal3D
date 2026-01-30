package Interfaz;

import Geometrías.Camara;
import Geometrías.Cuerpos.Cubo;
import Geometrías.Cuerpos.Tetraedro;
import Geometrías.Cuerpos.Tetraedro2;
import Geometrías.Geometria;
import Geometrías.Punto;
import Geometrías.Vector;
import com.fazecast.jSerialComm.SerialPort;
import com.fazecast.jSerialComm.SerialPortDataListener;
import com.fazecast.jSerialComm.SerialPortEvent;

import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Escena {

    private final ArrayList<Geometria> listaGeometrias = new ArrayList<>();
    private final Camara camara;

    Escena(){
        this.camara = new Camara(0,0,0);

        Tetraedro tetraedro = new Tetraedro(new Punto(0,0,5),1.0);
        Tetraedro2 tetraedro2 = new Tetraedro2(new Punto(0,-1,2),0.5);
        //Cubo cubo = new Cubo(new Punto(0,0,10), 1.0);
        //Cubo cubo2 = new Cubo(new Punto(0,2,10),0.5);

        listaGeometrias.add(tetraedro);
        listaGeometrias.add(tetraedro2);
        //listaGeometrias.add(cubo);
        //listaGeometrias.add(cubo2);
    }

    public void pintate(Graphics2D g2d){
        for(int i = 0; i < listaGeometrias.size(); i++){
            listaGeometrias.get(i).proyectate(camara);
        }
        for(int i = 0; i < listaGeometrias.size(); i++){
         listaGeometrias.get(i).pintate(g2d);
        }
    }

    public void mueveteAdelante(){
        this.camara.mueveAdelante();
    }

    public void mueveteAtras(){
        this.camara.mueveAtras();
    }

    public void mueveteArriba(){
        this.camara.mueveArriba();
    }

    public void mueveteAbajo(){
        this.camara.mueveAbajo();
    }

    public void mueveteIzquierda(){
        this.camara.mueveIzquierda();
    }

    public void mueveteDerecha(){
        this.camara.mueveDerecha();
    }

    public void rotaIzquierda() {
        this.camara.rotaIzquierda();
    }

    public void rotaDerecha() {
        this.camara.rotaDerecha();
    }

    public void reinicia(){
        this.camara.reinicia();
    }

    public void inicializaPuertoSerial(){
        SerialPort[] puertos  = SerialPort.getCommPorts();

        for(int i = 0; i < puertos.length; i++){
            System.out.println(i+")" + puertos[i].getSystemPortName());

            Scanner s = new Scanner((System.in));
            int indice = s.nextInt();

            System.out.println("Se eligió el puerto " + indice);

            puertos[indice].setBaudRate(115200);
            puertos[indice].openPort();
            puertos[indice].addDataListener(new SerialPortDataListener() {
                @Override
                public int getListeningEvents() {
                    return SerialPort.LISTENING_EVENT_DATA_RECEIVED;
                }

                @Override
                public void serialEvent(SerialPortEvent serialPortEvent) {

                }
            });
        }
    }
}
