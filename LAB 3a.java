abstract class EnergySource
{
    int sourceID;
    String sourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy)
    {
        sourceID = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display()
    {
        System.out.println("Source ID: " + sourceID);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource
{
    SolarEnergy(int id, String name, double energy)
    {
        super(id, name, energy);
    }

    double calculateEfficiency()
    {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource
{
    WindEnergy(int id, String name, double energy)
    {
        super(id, name, energy);
    }

    double calculateEfficiency()
    {
        return (energyGenerated / 8000) * 100;
    }
}

class Main
{
    public static void main(String args[])
    {
        EnergySource e;

        e = new SolarEnergy(100, "Solar Panel", 7000);

        System.out.println("Solar Energy Details:");
        e.display();

        System.out.println();

        e = new WindEnergy(101, "Wind Turbine", 8000);

        System.out.println("Wind Energy Details:");
        e.display();
    }
}