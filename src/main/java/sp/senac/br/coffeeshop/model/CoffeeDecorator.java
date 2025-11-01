package sp.senac.br.coffeeshop.model;

public abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee){
        this.coffee = coffee;
    }

    public abstract String getName();

    public abstract String getImageUrl();
    
    public abstract String getDescription();

    public abstract double getPrice();
}
