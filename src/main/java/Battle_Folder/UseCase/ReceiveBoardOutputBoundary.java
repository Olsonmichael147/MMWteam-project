package Battle_Folder.UseCase;

/** Output port for presenting an updated board received from the opponent. */
public interface ReceiveBoardOutputBoundary {
    void prepareSuccessView(BattleOutputData outputData);
}
