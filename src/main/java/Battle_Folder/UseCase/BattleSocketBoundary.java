package Battle_Folder.UseCase;

import Battle_Folder.Entities.Board;

public interface BattleSocketBoundary {
    void sendBoard(Board board);
}
