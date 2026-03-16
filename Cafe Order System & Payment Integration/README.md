Cafe Order System & Payment Integration
Описание проекта

Бұл жоба структурные паттерны проектирования қолдану арқылы жасалған:

Decorator Pattern – кафе сусындарына қосымша ингредиенттерді динамикалық түрде қосу үшін.

Adapter Pattern – әртүрлі төлем жүйелерін бір интерфейс арқылы қолдану үшін.

Decorator Pattern (Cafe System)

Decorator паттерні сусындарға қосымша ингредиенттерді қосуға мүмкіндік береді.

Негізгі компоненттер

Beverage
Негізгі интерфейс. Барлық сусындар осы интерфейсті қолданады.

Concrete Beverages

Espresso

Tea

Latte

Mocha

BeverageDecorator

Барлық қосымшаларға арналған абстракт класс.

Add-ons (Decorators)

Milk

Sugar

WhippedCream

Caramel

Мысал
Beverage drink = new Latte();
drink = new Caramel(drink);
drink = new WhippedCream(drink);

Нәтиже:

Latte, Caramel, Whipped Cream
Cost: $3.8
Adapter Pattern (Payment System)

Интернет-дүкенде әртүрлі төлем жүйелерін қолдану үшін Adapter паттерні қолданылды.

Интерфейс
IPaymentProcessor
Төлем жүйелері

PayPalPaymentProcessor

StripePaymentService

SquarePaymentService

Адаптерлер

StripePaymentAdapter

SquarePaymentAdapter

Мысал
IPaymentProcessor payment =
      new StripePaymentAdapter(new StripePaymentService());

payment.processPayment(40);
Нәтиже

Жоба келесі мүмкіндіктерді береді:

Сусындарға кез келген қосымшаны динамикалық қосу

Жаңа сусын түрлерін оңай қосу

Әртүрлі төлем жүйелерін бір интерфейс арқылы қолдану

Үшінші тарап сервисін өзгеріссіз интеграциялау