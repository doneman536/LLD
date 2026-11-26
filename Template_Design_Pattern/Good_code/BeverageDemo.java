abstract class Beverage {

    void prepare(){
        boilWater();
        brew();
        pourIntoCup();
        addFlavour();
    }

    void boilWater(){
        System.out.println("Boiling water ");
    }
    void pourIntoCup(){
        System.out.println("Poured into cup");
    }

    abstract void brew();
    abstract void addFlavour();

}

abstract class BeverageCustomization {
    String addon;
    BeverageCustomization(){
        addon = new String("chocolate");
    }

    void prepare(){
        boilWater();
        brew();
        pourIntoCup();
        addFlavour();
        if(isCustomized()){
            addAddOns();
        }
    }

    void boilWater(){
        System.out.println("Boiling water ");
    }
    void pourIntoCup(){
        System.out.println("Poured into cup");
    }

    boolean isCustomized() {
        return false;
    }

    void addAddOns(){
        return;
    }
    
    abstract void brew();
    abstract void addFlavour();

}

class Coffee extends Beverage {

    @Override
    public void brew(){
        System.out.println("Brewing the coffee...");
    }

    @Override
    public void addFlavour(){
        System.out.println("Adding flavour to coffee..");
    }
    
}

class Tea extends Beverage {

    @Override
    public void brew(){
        System.out.println("Dipping the tea bag...");
    }

    @Override
    public void addFlavour(){
        System.out.println("Adding milk and suger.");
    }
}


// Acutally not followed like this keeping 2 different teas , For example i am taking , either factory is used or single TeaWithCustomizations used with zero add ons.
// For addons we can use builder design pattern also 
class TeaWithCustomizations extends BeverageCustomization {

    TeaWithCustomizations(String addon){
        this.addon = addon;
    }

    @Override
    public void brew(){
        System.out.println("Dipping the tea bag...");
    }

    @Override
    public void addFlavour(){
        System.out.println("Adding milk and suger.");
    }

    @Override
    boolean isCustomized() {
        return true;
    }

    // To pass any arguments have a context for addons the Beverage / BeverageCustomization 
    void addAddOns(){
        System.out.println("Adding "+this.addon +" into tea");
    }



}


public class BeverageDemo {
    public static void main(String[] args) {
        Tea tea = new Tea();
        System.out.println("==== Preparing tea ====");
        tea.prepare();
        Coffee coffee = new Coffee();
        System.out.println("==== Preparing coffee ====");
        coffee.prepare();
        TeaWithCustomizations teac = new TeaWithCustomizations("Biscuit");
        System.out.println("==== Preparing tea with customization Biscuit ====");
        teac.prepare();
    }

}