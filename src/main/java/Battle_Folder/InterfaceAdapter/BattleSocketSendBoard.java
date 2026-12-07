package Battle_Folder.InterfaceAdapter;

import Battle_Folder.Entities.*;
import Battle_Folder.UseCase.BattleSocketBoundary;
import home.socket.Client;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.smartcardio.Card;

public class BattleSocketSendBoard implements BattleSocketBoundary {
    private final Client client;

    public BattleSocketSendBoard(Client client) {
        this.client = client;
    }

    @Override
    public void sendBoard(Board board) {

    }

    private JSONObject serializeBoard(Board board) {
        JSONObject slotsSnapShot = new JSONObject();
        JSONArray rows = new JSONArray();

        for (int row = 0; row <= 12; row++) {
            JSONArray cells = new JSONArray();
            for (int col = 0; col <= 4; col++) {
                JSONObject cell = new JSONObject();
                CardAbstract card = board.getCardAtSlot(row, col).getCard();
                if (card instanceof BattleCard) {
                    BattleCard battleCard = (BattleCard) card;
                    cell.put("hp", battleCard.getHp());
                    cell.put("atk", battleCard.getAtk());
                    cell.put("name", battleCard.getName());
                    cell.put("type", "battle");
                    cell.put("ac", battleCard.getCharges());
                } else if (card instanceof ActionCard) {

                } else if (card instanceof PrepCard) {

                }

                cells.put(cell);
            }
        }

        return slotsSnapShot;
    }
}
