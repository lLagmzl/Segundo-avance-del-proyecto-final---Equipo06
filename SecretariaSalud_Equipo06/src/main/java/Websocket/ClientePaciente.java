/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Websocket;

/**
 *
 * @author LENOVO
 */

import java.net.URI;
import javax.websocket.*;
import pantallas.FrmAutorizacionPaciente;

@ClientEndpoint
public class ClientePaciente {

    Session session;
    FrmAutorizacionPaciente frame;

    public ClientePaciente(FrmAutorizacionPaciente frame) {
        this.frame = frame;
    }

    public void conectar() {
        try {
            WebSocketContainer container =
                    ContainerProvider.getWebSocketContainer();

            container.connectToServer(
                    this,
                    URI.create("ws://localhost:8082/salud")
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @OnOpen
    public void abrir(Session session) {
        this.session = session;

        try {
            session.getBasicRemote().sendText("PACIENTE");
        } catch (Exception e) {
        }
    }

    @OnMessage
    public void mensaje(String msg) {
        if (msg.equals("SOLICITAR")) {
            frame.lblSolicitud.setText("El médico solicita acceso");
            frame.lblhuella.setText("Esperando autorización del paciente...");
        }
    }

    public void responderSi() {
        try {
            session.getBasicRemote().sendText("RESPUESTA:SI");
        } catch (Exception e) {
        }
    }

    public void responderNo() {
        try {
            session.getBasicRemote().sendText("RESPUESTA:NO");
        } catch (Exception e) {
        }
    }
}