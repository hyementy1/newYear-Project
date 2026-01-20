import org.code.theater.*;

public class TheaterRunner {
  public static void main(String[] args) {

    LastYear lastYear = new LastYear();
    ThisYear thisYear = new ThisYear();

    lastYear.drawScene();
    thisYear.drawScene();

    Theater.playScenes(lastYear, thisYear);
  }
}