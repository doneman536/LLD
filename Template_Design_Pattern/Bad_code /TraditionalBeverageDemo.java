// Making Coffee the old-fashioned way
class Coffee {
  public void prepare() {
    boilWater();
    brewCoffee();
    pourInCup();
    addSugarAndMilk();
  }
  private void boilWater() {
    System.out.println("Boiling water...");
  }
  private void brewCoffee() {
    System.out.println("Brewing coffee...");
  }
  private void pourInCup() {
    System.out.println("Pouring into cup...");
  }
  private void addSugarAndMilk() {
    System.out.println("Adding sugar and milk...");
  }
}

// Making Tea the old-fashioned way
class Tea {
  public void prepare() {
    boilWater();
    steepTeaBag();
    pourInCup();
    addLemon();
  }
  private void boilWater() {
    System.out.println("Boiling water...");
  }
  private void steepTeaBag() {
    System.out.println("Steeping tea bag...");
  }
  private void pourInCup() {
    System.out.println("Pouring into cup...");
  }
  private void addLemon() {
    System.out.println("Adding lemon...");
  }
}

public class TraditionalBeverageDemo {
  public static void main(String[] args) {
    Coffee coffee = new Coffee();
    Tea tea = new Tea();
    System.out.println("Making coffee...");
    coffee.prepare();
    System.out.println("Making tea...");
    tea.prepare();
  }
}