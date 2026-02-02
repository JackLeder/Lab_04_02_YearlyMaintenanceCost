public class Main
{
    public static void main(String[] args)
    {
        /*
        A program that uses home maintenance costs for each of the four seasons
        and returns the total yearly maintenance costs. Again, be clear in the output by echoing the values
        for the seasonal costs when you display the combined total.
         */

        double SpringCost = 1250.0;
        System.out.println("Spring Cost for Home Matinence is: " + SpringCost);

        double SummerCost = 1556.0;
        System.out.println("Summer Cost for Home Matinence is: " + SummerCost);

        double FallCost = 993.0;
        System.out.println("Fall Cost for Home Matinence is: " + FallCost);

        double WinterCost = 1200.0;
        System.out.println("Winter Cost for Home Matinence is: " + WinterCost);

        double FinalCost = SpringCost + SummerCost + FallCost + WinterCost;
        System.out.println("Final Cost for Home Matinence for the Whole Year is: " + FinalCost);

    }
}
