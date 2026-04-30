package Websocket;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */


import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;

@ServerEndpoint("/salud")
public class ServidorSalud {

    public static Session medico;
    public static Session paciente;

    @OnOpen
    public void abrir(Session session) {
        System.out.println("Cliente conectado: " + session.getId());
    }

    @OnMessage
    public void mensaje(String msg, Session session) throws Exception {

        System.out.println("Mensaje recibido: " + msg);

        if (msg.equals("MEDICO")) {
            medico = session;
        }

        else if (msg.equals("PACIENTE")) {
            paciente = session;
        }

        else if (msg.startsWith("SOLICITAR")) {
            if (paciente != null) {
                paciente.getBasicRemote().sendText(msg);
            }
        }

        else if (msg.startsWith("RESPUESTA")) {
            if (medico != null) {
                medico.getBasicRemote().sendText(msg);
            }
        }
    }
}