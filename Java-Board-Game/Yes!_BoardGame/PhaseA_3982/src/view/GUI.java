package view;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;

public class GUI extends JFrame {
	
	 /**
		 * <b>constructor</b>: Creates a new Window and initializes some buttons and panels
		 * <b>postconditions</b>: Creates a new Window and initializes some buttons and panels
		 * starting a new game.
		 */
	public GUI() {
		
	}
	
	/**
	 * <b>transformer(mutative)</b>: initializes some buttons and labels <br />
	 * <p><b>Postcondition:</b> initializes some buttons and labels </p>
	 *
     */
    private void initComponents() {
      
    }
    
    /**
	 * <b>transformer(mutative)</b>: sets some buttons and labels
	 * <p><b>Postcondition:</b> sets some buttons and labels for a new deal </p>
	 *
     */
    public void shuffle(){
      
     
    }

    //a class that sets the background of the panel
    public class myDesktopPane extends JDesktopPane{
    	private Image background = null;
	
    	public myDesktopPane() {
		
    	}
	
    	public void paintComponent(Graphics g) {
    		super.paintComponent(g);
    		g.drawImage(background,0,0,this);
    	}
    }
  //Class to do action when the card button is clicked
    private class CardListener implements ActionListener{
    	/**
    	 * <b>transformer(mutative)</b>: doing some action after Card button has been clicked<br />
         * @post doing some action after Card button has been clicked</p>
    	 */
    	@Override
    	public void actionPerformed(ActionEvent e) {
    		// TODO Auto-generated method stub
    	}
	
    }
    //Class to do action when fold button is clicked
    private class FoldListener implements ActionListener{
    	/**
    	 * <b>transformer(mutative)</b>: doing some action after Fold button has been clicked<br />
         * @post doing some action after Fold button has been clicked</p>
    	 */
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			
		}
    	
    }
    //Class to do action when a pawn is clicked
    private class PawnListener implements ActionListener{
    	/**
    	 * <b>transformer(mutative)</b>: doing some action after Pawn button has been clicked<br />
         * @post doing some action after Pawn button has been clicked</p>
    	 */
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			
		}
    	
    }
    
}
