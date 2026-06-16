package model.card;
import model.pawn.Pawn;
import model.deck.*;

public class NumberElevenCard  extends NumberCard{
	private int x ,y;
	private Pawn pawn;
	
	/**
	 * Constructor 
	 * @post  Creates NumberElevenCard with value 11 and description
	 */
	
	public NumberElevenCard() {
		setValue(11);
		setDescription("Move 11 squares forward or switch a pawn of your with the opponents");
	}
	
	/**
	 * Overrides movePawn to do the special movement of Eleven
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
