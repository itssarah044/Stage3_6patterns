
package Model;

import EnumConstants.SessionVariable;
import State.GameOverState;
import State.OpponentTurnState;
import State.TimeUpState;
import State.TurnState;

/**
 * Player acts as the Context in the State Pattern.
 * It maintains the current state and delegates
 * state-dependent behavior to that state.
 */
public class Player {

    private String name;
    private int playerID;

    private volatile TurnState state =
            new OpponentTurnState();

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public int getPlayerID() {
        return playerID;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
        SessionVariable.myID.setValue(playerID);
    }

    public boolean isMyTurn() {
        return state.canMove();
    }

    public TurnState getState() {
        return state;
    }

    public synchronized void setState(TurnState next) {

        if (next == null) {
            throw new IllegalArgumentException(
                    "Turn state cannot be null"
            );
        }

        if (state instanceof GameOverState ||
            state instanceof TimeUpState) {
            return;
        }

        state = next;
    }
}
