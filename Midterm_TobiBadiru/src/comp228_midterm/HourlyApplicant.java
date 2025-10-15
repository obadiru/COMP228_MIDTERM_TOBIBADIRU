package comp228_midterm;

// This class represents someone paid by the hour.
// earnings = wage * hours
public class HourlyApplicant extends Applicant
{
   private double wage;
   private double hours;

   // Constructor sets identity + pay info.
   public HourlyApplicant(String firstName, String lastName,
      String socialSecurityNumber, double wage, double hours)
   {
      super(firstName, lastName, socialSecurityNumber);

      if (wage < 0.0)
         throw new IllegalArgumentException("Wage must be >= 0.0");
      if (hours < 0.0)
         throw new IllegalArgumentException("Hours must be >= 0.0");

      this.wage = wage;
      this.hours = hours;
   }

   // Allow updating pay/hour values safely.
   public void setWage(double value)
   {
      if (value < 0.0)
         throw new IllegalArgumentException("Wage must be >= 0.0");
      wage = value;
   }

   public void setHours(double value)
   {
      if (value < 0.0)
         throw new IllegalArgumentException("Hours must be >= 0.0");
      hours = value;
   }

   // Getters
   public double getWage() { return wage; }
   public double getHours() { return hours; }

   // Earnings calculation
   @Override
   public double earnings()
   {
      return getWage() * getHours();
   }

   // Show identity + pay info
   @Override
   public String toString()
   {
      return String.format("%s%n%s: %.2f%n%s: %.2f",
         super.toString(),
         "wage", getWage(),
         "hours", getHours());
   }
}
