package model.deck;

import java.util.*;
import model.card.*;
import model.pawn.*;
import model.player.*;
import model.square.*;

public class Deck {
	
	private Square[][] grid;
	private Player redPlayer,yellowPlayer;
	private Pawn[] redPawns,yellowPawns;
	private Stack<Card> stackOfCards;
	private Card currentCard;
	private Pawn pickedPawn;
	
	
	/**
	 * <b>Constructor</b>Initialises the Cards,Players,Pawns and the Board Squares.
	 * @post Cards,Players,Pawns,Boards Squares have been initialised
	 */
	public Deck() {
		
	}
	
	/**
	 * <b>Transformer(mutative)</b>Pops a card from the stack
	 * @post the top card from the stack is poped
	 * @param stackOfCards Contains the remaining playing cards
	 * @return The card the player just drew
	 */
	public Card DrawCard(Stack<Card> stackOfCards) {
		//Pops the top card
		return currentCard;
	}
	
	/**
	 * <b>Accessor(observer)</b>Checks if the stack of cards is empty
	 * @post true or false is returned 
	 * @param stackOfCards The remaining cards in the stack
	 * @return true if stack is empty else return false
	 */
	public boolean CheckIfStackEmpty(Stack<Card> stackOfCards) {
		if(stackOfCards.empty()) return true;
		return false;
	}
	
	/**
	 * <b>Transformer</b>Shuffles the stackOfCards
	 * @post the Stack is shuffled
	 * @return stackOfCards
	 */
	public Stack<Card> Shuffle() {
		//Shuffle the cards and return
		return stackOfCards;
	}
	
	/**
	 * <b>Transformer(mutative)</b>Changed the coordinates of the pawn to the new ones
	 * @post The pawn is moved
	 */
	
	public void moveSquare() {
		//call the move method from model.pawn and movePawn from model.card
	}
	
	/**
	 * <b>Accessor (observer)</b>Checks if the player can fold or can move
	 * @return true if he can fold else false
	 */
	
	public boolean checkFold() {
		//return true or false
		return true;//only to avoid errors
	}
}
