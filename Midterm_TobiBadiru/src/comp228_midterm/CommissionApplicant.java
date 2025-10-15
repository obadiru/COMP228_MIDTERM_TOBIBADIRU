package comp228_midterm;

// This class represents someone paid by commission.
// earnings = commissionRate * grossSales
public class CommissionApplicant extends Applicant
{
   private double grossSales;
   private double commissionRate;

   // Constructor sets identity + sales + rate.
   public CommissionApplicant(String firstName, String lastName,
      String socialSecurityNumber, double grossSales, double commissionRate)
   {
      super(firstName, lastName, socialSecurityNumber);

      if (grossSales < 0.0)
         throw new IllegalArgumentException("Gross sales must be >= 0.0");
      if (commissionRate <= 0.0 || commissionRate >= 1.0)
         throw new IllegalArgumentException("Commission rate must be > 0.0 and < 1.0");

      this.grossSales = grossSales;
      this.commissionRate = commissionRate;
   }

   // Setters with checks.
   public void setGrossSales(double value)
   {
      if (value < 0.0)
         throw new IllegalArgumentException("Gross sales must be >= 0.0");
      grossSales = value;
   }

   public void setCommissionRate(double value)
   {
      if (value <= 0.0 || value >= 1.0)
         throw new IllegalArgumentException("Commission rate must be > 0.0 and < 1.0");
      commissionRate = value;
   }

   // Getters
   public double getGrossSales() { return grossSales; }
   public double getCommissionRate() { return commissionRate; }

   // Calculates total earnings.
   @Override
   public double earnings()
   {
      return getCommissionRate() * getGrossSales();
   }

   // Combines parent identity info with sales data.
   @Override
   public String toString()
   {
      return String.format("%s%n%s: %.2f%n%s: %.2f",
         super.toString(),
         "gross sales", getGrossSales(),
         "commission rate", getCommissionRate());
   }
}
