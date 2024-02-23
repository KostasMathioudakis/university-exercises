package model.card;
import model.pawn.Pawn;
import model.deck.*;


public class NumberSevenCard extends NumberCard{
	private Pawn p1,p2;
	private boolean p1Moved , p2Moved;
	
	/**
	 * Constructor 
	 * @post  Creates NumberSevenCard with value 7 and description
	 */
	public NumberSevenCard() {
		setValue(7);
		setDescription("Move a pawn 7 squares or split 7 squares to 2 pawns");
	}
	
	/**
	 * Overrides movePawn to do the special movement of Seven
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
