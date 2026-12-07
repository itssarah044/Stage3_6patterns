
package State;

import Model.Player;

public final class TimeUpState implements TurnState {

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
        return "Time is up - you lost the game";
    }
}
