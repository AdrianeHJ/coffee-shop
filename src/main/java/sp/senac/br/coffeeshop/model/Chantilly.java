package sp.senac.br.coffeeshop.model;

public class Chantilly extends CoffeeDecorator{
    public Chantilly(Coffee coffee){
        super(coffee);
    }

    @Override
    public String getName(){
        if (coffee == null) {
            return "Chantilly";
        } else {
            return coffee.getName() + ", com Chantilly";
        }
    }

    @Override
    public String getImageUrl(){
        if (coffee == null) {
            return "chantilly";
        } else {
            return coffee.getImageUrl() + "-chantilly";
        }
    }

    @Override
    public String getDescription(){
        if (coffee == null) {
            return "Delicioso chantilly!";
        } else {
            return coffee.getDescription() + ", com chantilly";
        }
    }

    @Override
    public double getPrice(){
        if (coffee == null) {
            return 2.99;
        } else {
            return coffee.getPrice() + 2.99;
        }
    }
}
