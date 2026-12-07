package Battle_Folder.InterfaceAdapter;

import Battle_Folder.Entities.*;
import Battle_Folder.UseCase.BattleSocketBoundary;
import home.socket.Client;
import org.json.JSONArray;
import org.json.JSONObject;
import server.BoardSnapshotCodec;
import server.Message;
import server.MessageType;

import javax.smartcardio.Card;

public class BattleSocketSendBoard implements BattleSocketBoundary {
    private final Client client;

    public BattleSocketSendBoard(Client client) {
        this.client = client;
    }

    @Override
    public void sendBoard(Board board) {
        Message message = new Message(MessageType.BOARD_UPDATE, BoardSnapshotCodec.boardToJSON(board).toString());
        client.sendMessage(message);
    }
}
