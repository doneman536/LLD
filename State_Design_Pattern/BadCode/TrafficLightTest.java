class TrafficLight {
  private String color;
  public TrafficLight() {
    this.color = "RED"; // start with red
  }
  public void next() {
    if (color.equals("RED")) {
      color = "GREEN";
      System.out.println("Light changed from RED to GREEN. Cars go!");
    } else if (color.equals("GREEN")) {
      color = "YELLOW";
      System.out.println("Light changed from GREEN to YELLOW. Slow down!");
    } else if (color.equals("YELLOW")) {
      color = "RED";
      System.out.println("Light changed from YELLOW to RED. Stop!");
    }
  }
  public String getColor() {
    return color;
  }
}

public class TrafficLightTest {
  public static void main(String[] args) {
    TrafficLight trafficLight = new TrafficLight();
    trafficLight.next(); // from RED to GREEN
    trafficLight.next(); // from GREEN to YELLOW
    trafficLight.next(); // from YELLOW to RED
  }
}