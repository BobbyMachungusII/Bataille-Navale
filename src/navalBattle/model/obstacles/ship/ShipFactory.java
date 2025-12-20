package navalBattle.model.obstacles.ship;

public class ShipFactory {
    public static Ship createAirCraftCarrier()
    {
        return new Ship(ShipType.AIRCRAFTCARRIER, 5,1);
    }
    public static Ship createCruiser()
    {
        return new Ship(ShipType.CRUISER, 4,1);
    }
    public static Ship createDestroyer()
    {
        return new Ship(ShipType.DESTROYER,3,1);
    }
    public static Ship createSubmarine()
    {
        return new Ship(ShipType.SUBMARINE,3,1);
    }
    public static Ship createTorpedo()
    {
        return new Ship(ShipType.TORPEDO,2,1);
    }
}
