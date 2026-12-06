package semester1.practice8.Task2BankingHierarchy;
public class Main{
    static void main(String[] args) {
    System.out.println("================ БАНКІВСЬКА ІЄРАРХІЯ РАХУНКІВ ================");
    System.out.println("1. Ощадний рахунок (початковий стан):");
    SavingsAccount savings = new SavingsAccount("UA101", "Олена Коваль", 5000.0, 12.0, 1000.0);
    System.out.println(savings);
    System.out.print("-> Спроба зняти 4500 грн: ");
    savings.withdraw(4500.0);
    System.out.println("-> Нарахування річних відсотків (+12%)");
    System.out.println(savings);
    System.out.println("2. Кредитний рахунок (початковий стан):");
    CreditAccount credit = new CreditAccount("UA202", "Максим Бондар", 2000.0, 10000.0, 2.0);
    System.out.println(credit);
    System.out.print("-> Покупка на 5000 грн (3000 грн у кредит з комісією 2% = 60 грн) ");
    if (credit.withdraw(5000.0)) {
        System.out.println("УСПІШНО!");
    } else {
        System.out.println("ВІДМОВА!");
    }
    System.out.println(credit);
    System.out.println("==============================================================");
}}
