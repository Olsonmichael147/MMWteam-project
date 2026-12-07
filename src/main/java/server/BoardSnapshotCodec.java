package server;

import Battle_Folder.Entities.*;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.smartcardio.Card;

public class BoardSnapshotCodec {

    public static JSONObject boardToJSON(Board board) {
        JSONObject slotsSnapShot = new JSONObject();
        JSONArray rows = new JSONArray();

        for (int row = 0; row <= 12; row++) {
            JSONArray cells = new JSONArray();
            for (int col = 0; col <= 4; col++) {
                JSONObject cell = new JSONObject();
                CardAbstract card = board.getCardAtSlot(row, col).getCard();

                cell.put("hp", card.getHp());
                cell.put("atk", card.getAtk());
                cell.put("name", card.getName());
                cell.put("ac", card.getCharges());

                if (card instanceof BattleCard) {
                    cell.put("type", "Battle");
                } else if (card instanceof ActionCard) {
                    cell.put("type", "Action");
                } else if (card instanceof PrepCard) {
                    cell.put("type", "Prep");
                }

                cells.put(cell);
            }
        }

        return slotsSnapShot;
    }


    public static CardAbstract[][] stringToCardArray(String boardString) {

        CardAbstract[][] slots = new CardAbstract[13][5];


        return slots;
    }
}
