
package State;

import Model.Player;

public interface TurnState {

    void doAction(Player context);

    boolean canMove();

    String getStatusMessage();
}
