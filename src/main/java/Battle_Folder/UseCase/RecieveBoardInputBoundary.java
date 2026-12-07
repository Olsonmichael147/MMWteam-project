package Battle_Folder.UseCase;

import Battle_Folder.Entities.CardAbstract;

public interface RecieveBoardInputBoundary {

    void updateBoard(CardAbstract[][] newSlots);
}
