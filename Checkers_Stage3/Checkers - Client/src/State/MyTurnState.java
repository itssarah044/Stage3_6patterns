
package State;

import Model.Player;

public final class MyTurnState implements TurnState {

    @Override
    public void doAction(Player context) {
        context.setState(this);
    }

    @Override
    public boolean canMove() {
        return true;
    }

    @Override
    public String getStatusMessage() {
        return "Your turn";
    }
}
