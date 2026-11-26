interface TrafficLightState {
    void next(TrafficLightContext context);
    String getLight(); // Interface by default addes the public access modifier to it 
}


class RedState implements TrafficLightState {
    @Override 
    public void next(TrafficLightContext context){ // Without having public cause to hide from the oitside of the package  , because its open to every one.
        System.out.println("Switching from RED to Yellow.");
        context.setState(new YellowState());
    }
    // 
    @Override
    public  String getLight(){
        return "Red";
    }
}

class YellowState implements TrafficLightState {
    @Override 
    public void next(TrafficLightContext context){
        System.out.println("Switching from Yellow to Green.");
        context.setState(new GreenState());
    }
    @Override
    public String getLight(){
        return "Yellow";
    }
}
class GreenState implements TrafficLightState {
    @Override 
    public void next(TrafficLightContext context){
        System.out.println("Switching from Green to Red.");
        context.setState(new RedState());
    }
    @Override
    public String getLight(){
        return "Green";
    }
}

class TrafficLightContext {
    TrafficLightState currentState;

    TrafficLightContext(){
        currentState = new RedState();
    }

    public String getLight(){
        return currentState.getLight();
    }

    public void next(){
        currentState.next(this);
    }

    public void setState(TrafficLightState newState){
        currentState = newState; // only setting needs to be rather object creation or else it will break the flow 
    }


}




public class TrafficLightTest{

    public static void main(String[] args){
        TrafficLightContext context = new TrafficLightContext();
        context.next(); // -> Yellow 
        context.next(); // -> Green
        context.next(); // Red 
        context.next(); // Yellow
        System.out.println(context.getLight());
    }
}