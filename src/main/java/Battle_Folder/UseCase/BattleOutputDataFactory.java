package Battle_Folder.UseCase;

import Battle_Folder.Entities.Board;
import Battle_Folder.Entities.CardAbstract;
import Battle_Folder.Entities.SpellAbstract;

/** Builds view-independent output data from the current board state. */
public final class BattleOutputDataFactory {
    private BattleOutputDataFactory() { }

    public static BattleOutputData fromBoard(Board board, Integer blueMana, Integer redMana) {
        BattleOutputData.CardData[][] cards =
                new BattleOutputData.CardData[Board.ROWS][Board.COLS];

        for (int row = 0; row < Board.ROWS; row++) {
            for (int col = 0; col < Board.COLS; col++) {
                Board.CardAtSlot cardSlot = board.getCardAtSlot(row, col);
                Board.SpellAtSlot spellSlot = board.getSpellAtSlot(row, col);

                if (cardSlot != null && cardSlot.getCard() != null) {
                    String phase = cardSlot.getPhase();
                    CardAbstract card = cardSlot.getCard();
                    cards[row][col] = new BattleOutputData.CardData(
                            card.getName(), card.getHp(), card.getAtk(), card.getCost(),
                            card.getCharges(), card.getAbilityCost(),
                            phase.equals("Hand"), phase.equals("Prep"),
                            phase.equals("Action"), phase.equals("Battle"),
                            cardSlot.isHighlighted());
                }

                if (spellSlot != null && spellSlot.getCard() != null) {
                    SpellAbstract spell = spellSlot.getCard();
                    BattleOutputData.CardData spellData = new BattleOutputData.CardData(
                            spell.getName(), 0, 0, 0, 0, 0,
                            true, false, false, false, spellSlot.isHighlighted());
                    spellData.setSpellEffect(spell.getDescription());
                    spellData.setHarmful(spell.isHarmful());
                    cards[row][col] = spellData;
                }
            }
        }

        return new BattleOutputData(board.getLayout(), cards, blueMana, redMana);
    }
}
