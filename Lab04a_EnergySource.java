// Lab 4a: abstract class EnergySource, derived SolarEnergy and WindEnergy,
// dynamic method dispatch using an EnergySource reference.
abstract class EnergySource {
    protected int sourceId;
    protected String sourceName;
    protected double energyGenerated;   // in kWh

    public EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    // Abstract method - each source calculates efficiency its own way
    public abstract double calculateEfficiency();

    public void display() {
        System.out.println("Source ID        : " + sourceId);
        System.out.println("Source Name      : " + sourceName);
        System.out.println("Energy Generated : " + energyGenerated + " kWh");
        System.out.printf("Efficiency       : %.2f%%%n", calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    public SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    public WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class Lab04a_EnergySource {
    public static void main(String[] args) {
        EnergySource ref;   // superclass reference

        ref = new SolarEnergy(1, "Rooftop Solar Plant", 3750);
        System.out.println("--- Reference points to SolarEnergy ---");
        ref.display();            // SolarEnergy.calculateEfficiency() runs

        System.out.println();

        ref = new WindEnergy(2, "Coastal Wind Farm", 5200);
        System.out.println("--- Same reference now points to WindEnergy ---");
        ref.display();            // WindEnergy.calculateEfficiency() runs

        System.out.println();

        // Array of references - method chosen at run time for each element
        EnergySource[] sources = {
            new SolarEnergy(3, "Solar Park", 4500),
            new WindEnergy(4, "Hill Wind Farm", 6400)
        };
        System.out.println("--- Dynamic dispatch over an array ---");
        for (EnergySource s : sources) {
            s.display();
            System.out.println();
        }
    }
}
