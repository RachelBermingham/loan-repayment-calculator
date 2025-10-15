import java.util.Scanner;

public class loanRepaymentCalculator
{
    public static double calculateMonthlyPayment(double principal, double interest, int months)
    {
        //formula for calculating monthly repayment
        double monthlyPayment= (principal * interest)/months;

        return monthlyPayment;
    }

    public static void main (String [] args)
    {
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter the amount you are borrowing: ");
        double principal = sc.nextDouble();

        System.out.println("Enter the interest rate as a percentage: ");
        double interest = sc.nextDouble();
        interest = interest/100; //convert interest to a percentage

        System.out.println("Enter the number of years you are repaying the loan: ");
        int years=sc.nextInt();
        int months= (years * 12); //e.g 2 years = 24 months

        double monthlyPayment = calculateMonthlyPayment(principal, interest, months);

        sc.close();
        
        System.out.println("Your monthly repayments are: "+ monthlyPayment);
    }
}