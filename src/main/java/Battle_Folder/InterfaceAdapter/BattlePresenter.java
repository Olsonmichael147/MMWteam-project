package Battle_Folder.InterfaceAdapter;

import Battle_Folder.UseCase.BattleOutputBoundary;
import Battle_Folder.UseCase.BattleOutputData;
import Battle_Folder.UseCase.ReceiveBoardOutputBoundary;

/** Turns use case results into display text. */
public class BattlePresenter implements BattleOutputBoundary, ReceiveBoardOutputBoundary {

    private final BattleViewModel viewModel;
    private boolean playerBlue = true;

    public BattlePresenter(BattleViewModel viewModel) {
        this.viewModel = viewModel;
    }

    public void setPlayerBlue(boolean playerBlue) {
        this.playerBlue = playerBlue;
        BattleViewModel.State current = viewModel.getState();
        if (current != null) {
            viewModel.setState(new BattleViewModel.State(
                    current.layout, current.cards, current.blueMana, current.redMana, playerBlue));
        }
    }

    @Override
    public void present(BattleOutputData data) {
        BattleViewModel.CardState[][] cards = toCardStates(data.cards);
        viewModel.setState(new BattleViewModel.State(data.layout, cards,
                manaText(data.blueMana), manaText(data.redMana), playerBlue));
    }

    @Override
    public void prepareSuccessView(BattleOutputData data) {
        BattleViewModel.State current = viewModel.getState();
        String blueMana = current == null ? manaText(data.blueMana) : current.blueMana;
        String redMana = current == null ? manaText(data.redMana) : current.redMana;
        viewModel.setState(new BattleViewModel.State(
                data.layout, toCardStates(data.cards), blueMana, redMana, playerBlue));
    }

    private BattleViewModel.CardState[][] toCardStates(BattleOutputData.CardData[][] source) {
        BattleViewModel.CardState[][] cards = new BattleViewModel.CardState[source.length][];
        for (int r = 0; r < source.length; r++) {
            cards[r] = new BattleViewModel.CardState[source[r].length];
            for (int c = 0; c < source[r].length; c++) {
                BattleOutputData.CardData card = source[r][c];
                if (card != null) {
                    boolean opponentHand = card.inHand &&
                            (playerBlue ? r == 0 : r == source.length - 1);
                    if (opponentHand) {
                        continue;
                    }

                    if (!card.spellEffect.isEmpty()) {
                        cards[r][c] = new BattleViewModel.CardState(card.name, "Effect: " + card.spellEffect,
                                "Targets: " + (card.harmful ? "Enemy" : "Ally"), "", card.ready);
                    }

                    else if (card.inHand || card.onFieldPrep) {
                        String detail = card.inHand ? "Cost " + card.cost : "Ability cost " + card.abilityCost;
                        cards[r][c] = new BattleViewModel.CardState(card.name, detail,
                                "HP " + card.hp, "ATK " + card.atk, card.ready);
                    }
                    else if (card.onFieldAction){
                        cards[r][c] = new BattleViewModel.CardState(card.name,
                                "Ability cost: " + card.abilityCost,
                                "Ability charges: " + card.charges,
                                "ATK/HP: "+ card.atk + "/" + card.hp, card.ready);
                    }

                    else if(card.onFieldBattle){
                        cards[r][c] = new BattleViewModel.CardState(card.name,
                                "Ability charges: " + card.charges,
                                "HP: " + card.hp,
                                "ATK: "+ card.atk,
                                card.ready);
                    }

                    else if(card.onFieldSpell){
                        cards[r][c] = new BattleViewModel.CardState(card.name, "Effect: " + card.spellEffect,
                                "Targets: " + (card.harmful? "Enemy" : "Ally"), "", card.ready);
                    }


                }
            }
        }

        return cards;
    }

    private String manaText(Integer mana) {

        if (mana == null){return "";}
        return "Mana " + mana;
    }
}
