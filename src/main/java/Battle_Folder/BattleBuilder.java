package Battle_Folder;

import Battle_Folder.Entities.Board;
import Battle_Folder.Interface.BattleView;
import Battle_Folder.InterfaceAdapter.BattleController;
import Battle_Folder.InterfaceAdapter.BattlePresenter;
import Battle_Folder.InterfaceAdapter.BattleSocketSendBoard;
import Battle_Folder.InterfaceAdapter.BattleViewModel;
import Battle_Folder.InterfaceAdapter.ReceiveBoardController;
import Battle_Folder.UseCase.BattleInteractor;
import Battle_Folder.UseCase.ReceiveBoardInteractor;
import home.socket.Client;

/** Creates the battle screen and connects its local board to the socket client. */
public class BattleBuilder {

    public BattleView buildBattle(Client client) {
        Board board = new Board();
        BattleViewModel viewModel = new BattleViewModel();
        BattlePresenter presenter = new BattlePresenter(viewModel);

        BattleInteractor interactor = new BattleInteractor(
                board,
                presenter,
                new BattleSocketSendBoard(client)
        );
        BattleController battleController = new BattleController(interactor);

        ReceiveBoardInteractor receiveInteractor = new ReceiveBoardInteractor(
                board,
                battleController::start
        );
        client.setReceiveBoardController(new ReceiveBoardController(receiveInteractor));

        return new BattleView(viewModel, battleController);
    }
}
