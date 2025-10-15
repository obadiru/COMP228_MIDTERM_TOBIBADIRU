package comp228_midterm;

// This class tests the HourlyApplicant and CommissionApplicant.
// It shows how the objects are created, updated, and displayed.
public class ApplicantTest
{
   public static void main(String[] args)
   {
      // Create 3 hourly applicants
      HourlyApplicant h1 =
         new HourlyApplicant("Alice", "Nguyen", "647-45-6789", 25.50, 40.0);
      HourlyApplicant h2 =
         new HourlyApplicant("Brian", "Singh", "647-65-4321", 18.00, 32.5);
      HourlyApplicant h3 =
         new HourlyApplicant("Chloe", "Martins", "416-11-2222", 30.00, 45.0);

      // Create 3 commission applicants
      CommissionApplicant c1 =
         new CommissionApplicant("David", "Osei", "416-22-3333", 12000.0, 0.08);
      CommissionApplicant c2 =
         new CommissionApplicant("Ella", "Ramos", "416-55-6666", 8000.0, 0.10);
      CommissionApplicant c3 =
         new CommissionApplicant("Femi", "Badiru", "416-88-9999", 15000.0, 0.12);

      // Display data for one applicant using getters
      System.out.println("Hourly applicant (get methods):");
      System.out.printf("%nFirst name is %s%n", h1.getFirstName());
      System.out.printf("Last name is %s%n", h1.getLastName());
      System.out.printf("Social security number is %s%n", h1.getSocialSecurityNumber());
      System.out.printf("Wage is %.2f%n", h1.getWage());
      System.out.printf("Hours are %.2f%n", h1.getHours());
      System.out.printf("Earnings are %.2f%n", h1.earnings());

      // Update one value like in the class example
      h1.setHours(42.0);

      // Show updated info using toString()
      System.out.printf("%nUpdated (toString):%n%n%s%n%s: %.2f%n",
         h1.toString(), "earnings", h1.earnings());

      // Print the rest quickly
      System.out.println("\nAll Applicants\n");
      System.out.printf("%s%n%s: %.2f%n%n", h2.toString(), "earnings", h2.earnings());
      System.out.printf("%s%n%s: %.2f%n%n", h3.toString(), "earnings", h3.earnings());
      System.out.printf("%s%n%s: %.2f%n%n", c1.toString(), "earnings", c1.earnings());
      System.out.printf("%s%n%s: %.2f%n%n", c2.toString(), "earnings", c2.earnings());
      System.out.printf("%s%n%s: %.2f%n%n", c3.toString(), "earnings", c3.earnings());
   }
}
