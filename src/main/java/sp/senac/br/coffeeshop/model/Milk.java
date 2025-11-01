package sp.senac.br.coffeeshop.model;

public class Milk extends CoffeeDecorator{

    public Milk(Coffee coffee){
        super(coffee);
    }

    @Override
    public String getName(){
        if (coffee == null) {
            return "Leite";
        } else {
            return coffee.getName() + ", com Leite";
        }
    }

    @Override
    public String getImageUrl(){
        if (coffee == null) {
            return "milk";
        } else {
            return coffee.getImageUrl() + "-milk";
        }
    }

    @Override
    public String getDescription(){
        if (coffee == null) {
            return "Delicioso Leite!";
        } else {
            return coffee.getDescription() + ", com leite";
        }
    }

    @Override
    public double getPrice(){
        if (coffee == null) {
            return 1.00;
        } else {
            return coffee.getPrice() + 1.00;
        }
    }
}
