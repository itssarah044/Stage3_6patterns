
package State;

import Model.Player;

public final class OpponentTurnState implements TurnState {

    @Override
    public void doAction(Player context) {
        context.setState(this);
    }

    @Override
    public boolean canMove() {
        return false;
    }

    @Override
    public String getStatusMessage() {
        return "Not your turn";
    }
}
