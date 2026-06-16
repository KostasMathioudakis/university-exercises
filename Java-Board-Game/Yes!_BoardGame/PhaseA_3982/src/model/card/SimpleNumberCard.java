package model.card;

import model.deck.Deck;
import model.pawn.Pawn;

public class SimpleNumberCard  extends NumberCard{
	/**
	 * <b>Constructor</b> :Constructs a new instance of
	 * 		a simple number card using super constructor
	 * @param value Card value
	 * @param desc Card description
	 */
	public SimpleNumberCard(int value, String desc) {
		this.setValue(value);
		this.setDescription(desc);
	}
	
	/**
	 * Overrides movePawn to do the special movement of the card
	 * @post moves the pawn if possible else folds
	 * @param p a Pawn
	 * @param b a Board
	 * 
	 */
	public void movePawn(Pawn p , Deck b) {
		
	}
	
	/**
	 * Returns the string value for the object
	 * @post The string representation of the object is returned
	 * @return string with the class information
	 */
	
	public String toString() {
		return("To get rid of the error");
	}

}
