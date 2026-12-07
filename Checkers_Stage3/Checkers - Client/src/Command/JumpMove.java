package Command;

import Model.Board;
import Model.Square;

public class JumpMove implements MoveCommand {
	private Board board;
	private Square from;
	private Square to;

	public JumpMove(Board board, Square from, Square to){
		this.board = board;
		this.from = from;
		this.to = to;
	}

	public void execute(){
		board.movePiece(from, to);
		board.removeJumpedPiece(from, to);
		board.crownIfNeeded(from, to);
	}
}