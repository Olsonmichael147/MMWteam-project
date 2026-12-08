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
        JSONArray rows = snapShot.getJSONArray("rows");
        if (rows.length() != Board.ROWS) {
            throw new IllegalArgumentException("Board snapshot must contain " + Board.ROWS + " rows");
        }

        for (int row = 0; row < Board.ROWS; row++) {
            JSONArray cells = rows.getJSONArray(row);
            if (cells.length() != Board.COLS) {
                throw new IllegalArgumentException(
                        "Board snapshot row " + row + " must contain " + Board.COLS + " cells");
            }
            for (int col = 0; col < Board.COLS; col++) {
                JSONObject cell = cells.getJSONObject(col);

                if (!cell.isEmpty()) {
                    boolean owner = row > 5;
                    CardAbstract card = CardCopyFactory.copyCard(
                            cell.getString("name"), cell.getString("type"), owner);

                    card.setAtk(cell.getInt("atk"));
                    card.setHp(cell.getInt("hp"));
                    card.setCharges(cell.getInt("ac"));

                    slots[row][col] = card;
                } else {
                    slots[row][col] = null;
                }


            }
        }

        return slots;
    }
}
