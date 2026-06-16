package controller;

import java.util.*;
import model.card.*;
import model.pawn.*;
import model.player.*;
import model.square.*;
import model.deck.*;

/**
 * Controller controls all the operations executed
 * @author Kostas Mathioudakis
 *
 */
public class Controller {
	
	private Square[][] grid;
	private Player redPlayer,yellowPlayer;
	private Pawn[] redPawns,yellowPawns;
	private Stack<Card> stackOfCards;
	private Card currentCard;
	private Pawn pickedPawn;
	private Player whoPlays;
	
	private Player winner;
	
	/**
	 * <b>Contructor: </b>Contructs a new controller and the game is ready to start
	 * @post Contructs a new controller with the 2 Players their 2 Pawns for each one.
	 * 		 Creates the board of the game(Squares)
	 * 		 Creates the stackOfCards.Sets initial values to variables
	 * 		 (currentCard,pickedPawn,whoPlays).
	 */
	public Controller() {
		
		
	}
	/**
	 * <b>Transformer(mutative): </b>This method is responsible to do all the
	 * 		needed operations and checks for every turn(Draws cards checks for
	 * 		legal moves and lets the player to select one for the legal moves)
	 * @param board The collection of the board attributes
	 */
	public void nextTurn(Deck board) {
		//Draw a card
		//Do necessary checks
		//Make a legal pawn move(If not any then give fold option)
		//Check if there is a winner(if not continue)
		//end the turn(If it's Card 2 the player draws again)
	}
	/**
	 * <b>Transformer(applicative): </b>Checks if the game has a winner
	 * @param redPlayer red player
	 * @param yellowPlayer yellow player
	 */
	public void checkWinner(Player redPlayer,Player yellowPlayer) {
		//Check if a Player has both Pawn inside home and sets the winner
		//If winner is found then call endGame()
	}
	
	/**
	 * <b>Accessor(selector): </b>Ends the game if a winner is declared
	 * @post If the game has a winner, the game ends
	 * @param winner of the game
	 */
	
	public void endGame(Player winner) {
		//Declare the winner and end the game
	}
	
	/**
	 * <b>Transformer(mutative): </b>Sets who is playing right now
	 * @post The player that is playing is set
	 * @param currentPlayer Whose turn it is
	 */
	public void setWhoPlays(Player currentPlayer) {
		this.whoPlays = currentPlayer;
	}
	
	/**
	 * <b>Accessor: </b>Gets who is playing right now
	 * @post the player who is playing is returned
	 * @return The player that is playing now
	 */
	public Player getWhoPlays() {
		return whoPlays;
	}
	
}
