package model.card;
import model.pawn.Pawn;
import model.deck.*;

public class NumberOneCard extends NumberCard {
	
	/**
	 * Constructor 
	 * @post  Creates NumberOneCard with value 1 and description
	 */
	public NumberOneCard() {
		setDescription("Move a pawn from the Start or move a pawn 1 square forward");
		setValue(1);			
	}
	
	/**
	 * Overrides movePawn to do the special movement of One
	 * @post moves the pawn if possible else folds
	 * @param p a Pawn
	 * @param b a Board
	 * 
	 */
	public void movePawn(Pawn p , Deck b) {
		
	}
	
	/**
	 * Returns the string value for the object
	 * @post
	 * @return string with the class information
	 */
	
	public String toString() {
		return("To get rid of the error");
	}
}
