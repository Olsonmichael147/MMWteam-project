package Battle_Folder.UseCase;

import Battle_Folder.Entities.Board;
import Battle_Folder.Entities.CardAbstract;

public class ReceiveBoardInteractor implements ReceiveBoardInputBoundary {
    private final Board board;
    private final ReceiveBoardOutputBoundary presenter;

    public ReceiveBoardInteractor(Board board, ReceiveBoardOutputBoundary presenter) {
        this.board = board;
        this.presenter = presenter;
    }

    @Override
    public void updateBoard(CardAbstract[][] newCards) {
        board.applyFieldSnapshot(newCards);
        presenter.prepareSuccessView(BattleOutputDataFactory.fromBoard(board, null, null));
    }
}
