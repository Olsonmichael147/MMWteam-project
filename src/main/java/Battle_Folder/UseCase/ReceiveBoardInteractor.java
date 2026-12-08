package Battle_Folder.UseCase;

import Battle_Folder.Entities.Board;
import Battle_Folder.Entities.CardAbstract;

public class ReceiveBoardInteractor implements ReceiveBoardInputBoundary {
    private final Board board;
    private final Runnable onBoardUpdated;

    public ReceiveBoardInteractor(Board board, Runnable onBoardUpdated) {
        this.board = board;
        this.onBoardUpdated = onBoardUpdated;
    }

    @Override
    public void updateBoard(CardAbstract[][] newCards) {
        String[] layout = board.getLayout();
        for (int row = 1; row < Board.ROWS - 1; row++) {
            for (int col = 0; col < Board.COLS; col++) {
                Board.CardAtSlot slot = board.getCardAtSlot(row, col);
                // Only update playable cells; leave gaps and the fixed deck tiles alone.
                if (layout[row].charAt(col) == 'L' && slot != null) {
                    slot.setCard(newCards[row][col]);
                }
            }
        }
        onBoardUpdated.run();
    }
}
