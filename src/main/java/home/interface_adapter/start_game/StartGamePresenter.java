package home.interface_adapter.start_game;

import Battle_Folder.InterfaceAdapter.BattleViewModel;
import home.use_case.start_game.StartGameOutputBoundary;
import interface_adapter.ViewManagerModel;

public class StartGamePresenter implements StartGameOutputBoundary {
    private final ViewManagerModel viewManagerModel;

    public StartGamePresenter(ViewManagerModel viewManagerModel) {
        this.viewManagerModel = viewManagerModel;
    }


    @Override
    public void prepareSuccessView() {
        viewManagerModel.setState(BattleViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}
