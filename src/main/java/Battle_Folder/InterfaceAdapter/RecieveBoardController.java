package Battle_Folder.InterfaceAdapter;

import Battle_Folder.UseCase.RecieveBoardInputBoundary;
import server.BoardSnapshotCodec;

public class RecieveBoardController {
    private final RecieveBoardInputBoundary recieveBoardInputBoundary;

    public RecieveBoardController(RecieveBoardInputBoundary recieveBoardInputBoundary) {
        this.recieveBoardInputBoundary = recieveBoardInputBoundary;
    }

    public void recieveBoard(String boardString) {
        recieveBoardInputBoundary.updateBoard(BoardSnapshotCodec.stringToCardArray(boardString));
    }
}
