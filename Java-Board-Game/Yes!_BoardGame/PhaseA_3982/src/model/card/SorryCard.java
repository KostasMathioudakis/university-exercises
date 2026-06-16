package model.card;
import model.pawn.Pawn;
import model.deck.*;

public class SorryCard extends Card{

	private Pawn pawn;
	/**
	 * <b>Constructor</b>Creates a SorryCard
	 * @post creates an instance of SorryCard
	 */
	/**
	 * 
	 */
	public SorryCard() {
		setDescription("Move a pawn from Start to the possition of an opponents pawn."
					+ "Move the opponents pawn back to Start");
		setPlayed(false);
	}
	
	/**
	 * Overrides movePawn to do the special movement of Sorry
	 * @param p a Pawn
	 * @param b a Board
	 * @post moves the pawn if possible else folds
	 */
	public void movePawn(Pawn p , Deck b) {
		
	}
	/**
	 * Returns the string value for the object
	 * @return string with the class information
	 */
	
	public String toString() {
		return("To get rid of the error");
	}
	
}
