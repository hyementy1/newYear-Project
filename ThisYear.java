import org.code.theater.*;
import org.code.media.*;

public class ThisYear extends Scene {

  /*
    This stores theimage file names used to show the goals for 2026
   */
  private String[] images = {
    "learning.jpg",
    "Light.png",
    "book.jpg",
    "dart-goblin.jpg"
  };

    /*
    this is a parameterized constructor which only starts if the images array is not null and checks
   if the images array is initialized
   */
public ThisYear(String[] images) {
  this.images = images;
}
  
  /*
    the No-argument constructor which initializes the thisYear scene and also checks 
    if object is created with default images once it ends
   */
  public ThisYear() {
    
  }
 /*
    this method returns the number of images in the scene which only starts if the images array exists 
    and checks if number of images is returned
   */
  private int getImageCount() {
  return images.length;
}
 /*
   this method controls everything drawn in the ThisYear scene it checks if the scene is loaded first
   then after it checks if the text and images are displayed 
   */
  public void drawScene() {
    drawText();
    drawStack(images);
    pause(1);
    // displays extra text
     if (images.length > 1) {
 drawText("This is going to be a fun year", 40, 365);
}
  }

  /*
    makes a stack of images with a little random rotation and makes sure the images array contains valid image names 
    as well as making sure that the images appear one by one on the screen
   */
  private void drawStack(String[] images) {
    int x = 0;
    int y = 0;
    int size = 250;

    for (String img : images) {
      int angle = (int)(Math.random() * 31) - 15;
      drawImage(img, x, y, size, angle);
      pause(1.5);
    }
  }

  /*
    makes a title text saying 2026: the year of learning in black text as well as making sure the title appears on 
    the theater
   */
  private void drawText() {
    setTextHeight(24);
    setFillColor("black");
    drawText("2026: The Year of Learning", 40, 339);
  }
}
