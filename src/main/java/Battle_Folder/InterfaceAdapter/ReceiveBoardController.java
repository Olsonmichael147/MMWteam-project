package Battle_Folder.InterfaceAdapter;

import Battle_Folder.UseCase.ReceiveBoardInputBoundary;
import server.BoardSnapshotCodec;

public class ReceiveBoardController {
    private final ReceiveBoardInputBoundary recieveBoardInputBoundary;

    public ReceiveBoardController(ReceiveBoardInputBoundary recieveBoardInputBoundary) {
        this.recieveBoardInputBoundary = recieveBoardInputBoundary;
    }

    public void receiveBoard(String boardString) {
        recieveBoardInputBoundary.updateBoard(BoardSnapshotCodec.stringToCardArray(boardString));
    }
}
