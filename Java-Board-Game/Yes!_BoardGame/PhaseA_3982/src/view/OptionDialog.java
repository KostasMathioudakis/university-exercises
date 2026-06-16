package view;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * Class to let the player choose his action depending on which card he drew
 * @author Kostas Mathioudakis
 *
 */
public class OptionDialog {
	String s ;
	URL imageURL;
	ClassLoader cldr = this.getClass().getClassLoader();  
	/**
	 * <b>constructor</b>: Creates a new Option Dialog Window 
	 * @post Creates a new Option Dialog Window
	 * starting a new Option Dialog
	 */
	public OptionDialog(){
	}
	/**
	 * <b>accessor(selector)</b>:Returns the choice of a player 
	 * 
	 * @post Returns the choice of a player
	 *
	 * @return the choice of the player
	 */
	public String choice(){
	   return("To avoid error");
	}
}

