package server;

import Battle_Folder.Entities.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class BoardSnapshotCodec {

    public static JSONObject boardToJSON(Board board) {
        JSONObject slotsSnapShot = new JSONObject();
        JSONArray rows = new JSONArray();

        for (int row = 0; row < Board.ROWS; row++) {
            JSONArray cells = new JSONArray();
            for (int col = 0; col < Board.COLS; col++) {
                JSONObject cell = new JSONObject();
                Board.CardAtSlot cardAtSlot = board.getCardAtSlot(row, col);

                if (cardAtSlot == null) {
                    cells.put(cell);
                    continue;
                }

                CardAbstract card = cardAtSlot.getCard();

                if (card == null || card instanceof HandCard) {
                    cells.put(cell);
                    continue;
                }

                cell.put("hp", card.getHp());
                cell.put("atk", card.getAtk());
                cell.put("name", card.getName());
                cell.put("ac", card.getCharges());
                cell.put("owner", card.isOwner());

                if (card instanceof BattleCard) {
                    cell.put("type", "Battle");
                } else if (card instanceof ActionCard) {
                    cell.put("type", "Action");
                } else if (card instanceof PrepCard) {
                    cell.put("type", "Prep");
                }

                cells.put(cell);
            }
            rows.put(cells);
        }

        slotsSnapShot.put("rows", rows);

        return slotsSnapShot;
    }


    public static CardAbstract[][] stringToCardArray(String boardString) {

        CardAbstract[][] slots = new CardAbstract[Board.ROWS][Board.COLS];

        JSONObject snapShot = new JSONObject(boardString);
        JSONArray rows = new JSONArray(snapShot.getJSONArray("rows"));

        for (int row = 0; row < Board.ROWS; row++) {
            JSONArray cells = new JSONArray(rows.getJSONArray(row));
            for (int col = 0; col < Board.COLS; col++) {
                JSONObject cell = new JSONObject(cells.getJSONObject(col));

                if (!cell.isEmpty()) {
                    CardAbstract card;
                    // This snapshot is from the opponent, so reverse ownership
                    // along with the board orientation.
                    boolean owner = !cell.getBoolean("owner");
                    card = CardCopyFactory.copyCard(cell.getString("name"), cell.getString("type"), owner);

                    card.setAtk(cell.getInt("atk"));
                    card.setHp(cell.getInt("hp"));
                    card.setCharges(cell.getInt("ac"));

                    slots[Board.ROWS - 1 - row][col] = card;
                } else {
                    slots[Board.ROWS - 1 - row][col] = null;
                }


            }
        }

        return slots;
    }
}
