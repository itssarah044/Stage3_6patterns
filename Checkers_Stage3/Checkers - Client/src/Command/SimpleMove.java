package Command;

import Model.Board;
import Model.Square;

public class SimpleMove implements MoveCommand {
	private Board board;
	private Square from;
	private Square to;

	public SimpleMove(Board board, Square from, Square to){
		this.board = board;
		this.from = from;
		this.to = to;
	}

	public void execute(){
		board.movePiece(from, to);
		board.crownIfNeeded(from, to);
	}
}
