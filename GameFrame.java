import javax.swing.JFrame;

public class GameFrame extends JFrame {
    
    GameFrame() {
        
        this.add(new GamePanel()); // Add the main game panel (where the game graphics and logic appear) to the window
        this.setTitle("Snake Game"); // Set the title of the window to "Snake Game"
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Make the program close completely when the window is closed
        this.setResizable(false); // Prevent the user from resizing the window
        this.pack();// Resize the window so that it fits the size of its contents (GamePanel)
        this.setVisible(true); // Make the window visible on the screen
        this.setLocationRelativeTo(null); // Center the window on the screen
        
    }
    
}