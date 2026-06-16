package model.card;
import model.pawn.Pawn;
import model.deck.*;

public class NumberTwoCard extends NumberCard{
	/**
	 * Constructor 
	 * @post  Creates NumberTwoCard with value 2 and description
	 */
	public NumberTwoCard() {
		setDescription("Move a pawn from the Start or move a pawn 2 squares forward"
					+"\nDraw again");
		setValue(2);			
	}
	
	/**
	 * Overrides movePawn to do the special movement of Two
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
