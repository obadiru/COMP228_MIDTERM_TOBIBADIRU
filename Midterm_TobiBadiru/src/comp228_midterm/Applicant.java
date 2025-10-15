package comp228_midterm;

// This is the parent (abstract) class.
// It stores basic identity info and forces child classes to define earnings().
public abstract class Applicant
{
   private final String firstName;
   private final String lastName;
   private final String socialSecurityNumber;

   // This constructor sets up the identity info.
   // It also checks that the strings are not empty.
   public Applicant(String firstName, String lastName, String socialSecurityNumber)
   {
      if (firstName == null || firstName.trim().equals(""))
         throw new IllegalArgumentException("First name must not be empty");
      if (lastName == null || lastName.trim().equals(""))
         throw new IllegalArgumentException("Last name must not be empty");
      if (socialSecurityNumber == null || socialSecurityNumber.trim().equals(""))
         throw new IllegalArgumentException("Social security number must not be empty");

      this.firstName = firstName.trim();
      this.lastName = lastName.trim();
      this.socialSecurityNumber = socialSecurityNumber.trim();
   }

   // Simple getters to read identity fields.
   public String getFirstName() { return firstName; }
   public String getLastName() { return lastName; }
   public String getSocialSecurityNumber() { return socialSecurityNumber; }

   // Every child class must tell us how it calculates earnings.
   public abstract double earnings();

   // Display identity info as text.
   @Override
   public String toString()
   {
      return String.format("%s %s%n%s: %s",
         getFirstName(), getLastName(),
         "social security number", getSocialSecurityNumber());
   }
}
