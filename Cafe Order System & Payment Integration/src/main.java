// ====== DECORATOR PATTERN (Cafe Drinks) ======

interface Beverage {
    String getDescription();
    double cost();
}

// Base drinks
class Espresso implements Beverage {
    public String getDescription() {
        return "Espresso";
    }

    public double cost() {
        return 2.0;
    }
}

class Tea implements Beverage {
    public String getDescription() {
        return "Tea";
    }

    public double cost() {
        return 1.5;
    }
}

class Latte implements Beverage {
    public String getDescription() {
        return "Latte";
    }

    public double cost() {
        return 2.5;
    }
}

class Mocha implements Beverage {
    public String getDescription() {
        return "Mocha";
    }

    public double cost() {
        return 3.0;
    }
}

// Decorator
abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription();
    }

    public double cost() {
        return beverage.cost();
    }
}

// Add-ons
class Milk extends BeverageDecorator {

    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    public double cost() {
        return beverage.cost() + 0.5;
    }
}

class Sugar extends BeverageDecorator {

    public Sugar(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }

    public double cost() {
        return beverage.cost() + 0.2;
    }
}

class WhippedCream extends BeverageDecorator {

    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    public double cost() {
        return beverage.cost() + 0.7;
    }
}

class Caramel extends BeverageDecorator {

    public Caramel(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Caramel";
    }

    public double cost() {
        return beverage.cost() + 0.6;
    }
}


// ====== ADAPTER PATTERN (Payment System) ======

interface IPaymentProcessor {
    void processPayment(double amount);
}

// Existing system
class PayPalPaymentProcessor implements IPaymentProcessor {

    public void processPayment(double amount) {
        System.out.println("Payment processed using PayPal: $" + amount);
    }
}

// Third-party Stripe system
class StripePaymentService {

    public void makeTransaction(double totalAmount) {
        System.out.println("Stripe transaction completed: $" + totalAmount);
    }
}

// Adapter
class StripePaymentAdapter implements IPaymentProcessor {

    private StripePaymentService stripeService;

    public StripePaymentAdapter(StripePaymentService stripeService) {
        this.stripeService = stripeService;
    }

    public void processPayment(double amount) {
        stripeService.makeTransaction(amount);
    }
}


// Another third-party payment system
class SquarePaymentService {

    public void executePayment(double money) {
        System.out.println("Square payment executed: $" + money);
    }
}

// Adapter for Square
class SquarePaymentAdapter implements IPaymentProcessor {

    private SquarePaymentService squareService;

    public SquarePaymentAdapter(SquarePaymentService squareService) {
        this.squareService = squareService;
    }

    public void processPayment(double amount) {
        squareService.executePayment(amount);
    }
}



// ====== MAIN CLASS ======

public class Main {

    public static void main(String[] args) {

        System.out.println("===== Cafe Order System (Decorator) =====");

        Beverage drink1 = new Espresso();
        drink1 = new Milk(drink1);
        drink1 = new Sugar(drink1);

        System.out.println(drink1.getDescription());
        System.out.println("Cost: $" + drink1.cost());


        Beverage drink2 = new Latte();
        drink2 = new Caramel(drink2);
        drink2 = new WhippedCream(drink2);

        System.out.println(drink2.getDescription());
        System.out.println("Cost: $" + drink2.cost());


        Beverage drink3 = new Mocha();
        drink3 = new Milk(drink3);
        drink3 = new Sugar(drink3);
        drink3 = new WhippedCream(drink3);

        System.out.println(drink3.getDescription());
        System.out.println("Cost: $" + drink3.cost());



        System.out.println("\n===== Payment System (Adapter) =====");

        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(25.0);


        IPaymentProcessor stripe =
                new StripePaymentAdapter(new StripePaymentService());

        stripe.processPayment(40.0);


        IPaymentProcessor square =
                new SquarePaymentAdapter(new SquarePaymentService());

        square.processPayment(60.0);
    }
}