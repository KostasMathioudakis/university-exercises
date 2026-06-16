package model.card;
import model.pawn.Pawn;
import model.deck.*;

public class NumberFourCard extends NumberCard{
	/**
	 * Constructor 
	 * @post  Creates NumberFourCard with value 4 and description
	 */
	public NumberFourCard() {
		setDescription("Move a pawn 4 squares backwards");
		setValue(4);			
	}
	
	/**
	 * Overrides movePawn to do the special movement of Four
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
