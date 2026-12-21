package footballclub;

public class Coach {
    private String name;
    private int experience;
    private double monthlySalary;

    public Coach() {
        this("Unknown", 0, 0.0);
    }

    public Coach(String name, int experience, double monthlySalary) {
        this.name = name;
        setExperience(experience);
        setMonthlySalary(monthlySalary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        if (experience >= 0) {
            this.experience = experience;
        }
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        if (monthlySalary >= 0) {
            this.monthlySalary = monthlySalary;
        }
    }

    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    public void completeSeason() {
        experience++;
    }
}
