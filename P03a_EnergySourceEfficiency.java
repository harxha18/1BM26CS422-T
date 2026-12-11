abstract class EnergySource {
    String sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(String sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    abstract double calculateEfficiency();

    void displayDetails() {
        System.out.println("Source ID: " + sourceId + " | Name: " + sourceName + " | Energy: " + energyGenerated + " kWh");
        System.out.printf("Efficiency: %.2f%%\n", calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(String sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100.0;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(String sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100.0;
    }
}

public class P03a_EnergySourceEfficiency {
    public static void main(String[] args) {
        EnergySource ref;

        ref = new SolarEnergy("SOL-01", "Rooftop Solar Plant", 3750.0);
        ref.displayDetails();

        System.out.println();

        ref = new WindEnergy("WND-01", "Coastal Wind Turbine", 6000.0);
        ref.displayDetails();
    }
}
