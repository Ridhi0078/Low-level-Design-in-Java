package WithStrategy;
import WithStrategy.Strategy.NormalDriveStategy;
public class GoodsVehicle extends Vehicle{
	GoodsVehicle(){
		super(new NormalDriveStategy());
	}
}
