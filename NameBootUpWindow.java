import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class NameBootUpWindow extends JFrame implements ActionListener{
    
	//use JDialog instead of JFrame to pass the name to main
	
    private JButton button;
    private JTextField inputField;
	
    NameBootUpWindow(){
    	
    	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	this.setLayout(new FlowLayout());
		
    	//create the text field
    	inputField = new JTextField();
    	inputField.setPreferredSize(new Dimension(300, 40));
    	inputField.setFont(new Font("Consolas", Font.PLAIN, 20));
		inputField.setForeground(new Color(0x00FF00));	//change color text
		inputField.setBackground(Color.black); 	//set bg color
		inputField.setCaretColor(Color.white); //set the outline color of caret/blinking
		inputField.setText("Boop.. what's your name?");	//write something after textfield launches
		
		//create a button on the right of text field
		button = new JButton("Submit");
		button.addActionListener(this); //get and pass the action as parameter	
		
		this.add(inputField);	//add this before pack
        this.add(button);	
        this.pack();	//size will adjust on its own
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	if(e.getSource() == button) {
            String name = inputField.getText().trim();
            
            //check if name provided is valid/not blank
            if(name.length() > 0) {
            	this.dispose();	//close the boot up window
            	main1.startTheGame(name);	//pass the name to the main
            }
            
    	}
    }
}
