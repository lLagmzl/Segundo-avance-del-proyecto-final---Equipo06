/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author LENOVO
 */

import Websocket.ServidorSalud;
import org.glassfish.tyrus.server.Server;

public class Main {

    public static void main(String[] args) {

        Server server = new Server("localhost",8082,"/",null,ServidorSalud.class);

        try{
            server.start();
            System.out.println("Servidor iniciado");
            Thread.sleep(1000000);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}