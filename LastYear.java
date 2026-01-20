import org.code.theater.*;
import org.code.media.*;

public class LastYear extends Scene {
    /*
   This stores image names read from a text file  
   */
  private String[] pictures = FileReader.toStringArray("pictures.txt");
  /*
   * Stores image file names used to represent AI tools from 2025
   */
  private String[] images = {
    "chatgpt.png",
    "perplexity.jpeg",
    "claude.png",
    "earkick.png"
  };

 /*
    the No-argument constructor which initializes the LastYear scene but there is no code inside because no default values 
    need to be set
   */
  public LastYear() {
    
  }



 /*
    the parameterized constructor which initializes the LastYear scene before it checks if the image array is not null
    after it checksinstance images array is initialized
   */
public LastYear(String[] images) {
  this.images = images;
}
  
 /*
    everything drawn in this scene is in this method
   */
  public void drawScene() {
    drawText();
    drawStack(images);
    whiteTransition();
  }

  /*
   Draws a white background that fills the entire screen and it checks if the scene is loaded as well as the images and text
   */
  private void drawBackground() {
    setFillColor("white");
    drawRectangle(0, 0, 400, 400);
  }

  /*
    Makes a stack of images with just a little random rotation and making sure the background it drawn
   */
  private void drawStack(String[] images) {
    int x = 170;
    int y = 50;
    int size = 250;

    for (String img : images) {
      int angle = (int)(Math.random() * 31) - 15; 
      drawImage(img, x, y, size, angle);
      pause(1.5);
    }
  }

  /*
    makes a transition by covering everything with an orange rectangle as well as making sure that the transition covers the screen
   */
  private void whiteTransition() {
    setFillColor("orange");

    for (int height = 0; height <= 400; height += 20) {
      drawRectangle(0, 0, 400, height);
      pause(0.05);
    }
  }

  /*
    Makes title text saying 2025: The Year of AI it will make sure the title text is placed on the theater.
   */
  private void drawText() {
    setTextHeight(24);
    setFillColor("white");
    drawText("2025: The Year of AI", 40, 339);
  }
}