package Battle_Folder.UseCase;

import Battle_Folder.Entities.CardAbstract;

public interface ReceiveBoardInputBoundary {

    void updateBoard(CardAbstract[][] newSlots);
}
