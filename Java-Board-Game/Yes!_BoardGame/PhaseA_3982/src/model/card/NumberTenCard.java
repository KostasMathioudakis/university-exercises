package model.card;
import model.pawn.Pawn;
import model.deck.*;

public class NumberTenCard  extends NumberCard{
	/**
	 * Constructor 
	 * @post  Creates NumberTenCard with value 10 and description
	 */
	public NumberTenCard() {
		setDescription("Move a pawn 10 squares forward or 1 backward");
		setValue(10);			
	}
	
	/**
	 * Overrides movePawn to do the special movement of Ten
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
