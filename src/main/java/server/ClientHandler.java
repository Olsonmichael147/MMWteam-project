package server;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler implements Runnable {
    private Socket socket;
    private BufferedWriter bufferedWriter;
    private BufferedReader bufferedReader;
    private String username;
    ClientHandler opponent;
    boolean isTurnOwner;
    boolean isBluePlayer;

    // Possible statuses: HOME, GAME, QUEUE
    String status;

    void sendMessage(Message message) {
        try {
            this.bufferedWriter.write(MessageCodec.encodeMessage(message));
            this.bufferedWriter.newLine();
            this.bufferedWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ClientHandler(Socket socket) {
        try {
            this.socket = socket;
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.username = bufferedReader.readLine();
            this.status = "HOME";
        } catch (IOException e) {
            closeEverything();
        }
    }

    private void closeEverything() {
        try {
            if (this.bufferedReader != null) {
                this.bufferedReader.close();
            }
            if (this.bufferedWriter != null) {
                this.bufferedReader.close();
            }
            if (this.socket != null) {
                this.socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        while (socket.isConnected()) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    closeEverything();
                    break;
                }
                Message message = MessageCodec.decodeMessage(line);
                if (status.equals("HOME") && message.getType() == MessageType.QUEUE) {
                    Matchmaker.findMatch(this);
                }

                if (message.getType() == MessageType.BOARD_UPDATE) {
                    Matchmaker.forwardBoardUpdate(this, message);
                }
            } catch (IOException e) {
                closeEverything();
                break;
            }
        }
    }

}
