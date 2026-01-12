public class Person {
    private String firstName;
    private String lastName;
    private char gender;
    private int age;
    private boolean married;

    public Person() {
        this("nameless", "nameless", 'U', 0);
    }

    public Person(final String firstName, final String lastName, final char gender, final int age) {
        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.setGender(gender);
        this.setAge(age);
    }

    public Person(Person other) {
        this(other.firstName, other.lastName, other.gender, other.age);
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(final String firstName) {
        this.lastName = ((firstName == null) || (firstName.isEmpty())) ? "nameless" : firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(final String lastName) {
        this.lastName = ((lastName == null) || (lastName.isEmpty())) ? "nameless" : lastName;
    }

    public char getGender() {
        return this.gender;
    }

    public void setGender(final char gender) {
        this.gender = gender;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(final int age) {
        this.age = Math.max(0, age);
    }

    public boolean isMarried() {
        return this.married;
    }

    void becomeOneYearOlder() {
        this.age++;
    }

    void marry(Person other) {
        if (other == this) throw new IllegalArgumentException("Unable to marry self");
        if (this.married || other.married) {
            throw new IllegalArgumentException(
                    "Unable to marry someone already married");
        }
        this.married = true;
        other.married = true;
        this.lastName += "-" + other.lastName;
        other.lastName = this.lastName;
    }

    void display() {
        System.out.println(
                this.firstName + " " + this.lastName + "(" + this.age + ")" + (this.married ? " marié" : ""));
    }
}
