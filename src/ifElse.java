public class ifElse {
    public static void main(String[] args){
        boolean isStudent = true;
        boolean isSenior = true;
        double price = 500;

        if(isStudent){
            if(isSenior) {
                System.out.println("You get a senior discount of 20%!");
                System.out.println("You get a student discount of 10%!");
                price *= .7;
            }
            else {
                System.out.println("You get a student discount of 10%!");
                price *= .9;
            }

        }
        else {
            if(isSenior){
                System.out.println("You get a senior discount of 20%!");
                price *= .8;
            }
            else {
                price *= 1;
            }
        }

        System.out.println("The price of the ticket is: " + price + " Taka");

    }
}
