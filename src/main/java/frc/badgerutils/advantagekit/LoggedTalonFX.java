package frc.badgerutils.advantagekit;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.util.struct.StructSerializable;

/**
 * A record that contains all of the fields that should be logged from a TalonFX motor
 */
public class LoggedTalonFX implements StructSerializable {
    private int id;
    private boolean isMotorConnected;
    private AngularVelocity velocity;
    private Angle position;
    private AngularAcceleration acceleration;
    private Temperature temp;
    private Current supplyCurrent;
    private Current statorCurrent;
    private Voltage voltage;

    public LoggedTalonFX(int id, boolean isMotorConnected, AngularVelocity velocity, Angle position, AngularAcceleration acceleration, Temperature temp, Current supplyCurrent, Current statorCurrent, Voltage voltage) {
        this.id = id;
        this.isMotorConnected = isMotorConnected;
        this.velocity = velocity;
        this.position = position;
        this.acceleration = acceleration;
        this.temp = temp;
        this.supplyCurrent = supplyCurrent;
        this.statorCurrent = statorCurrent;
        this.voltage = voltage;
    }

    public int getId() {
        return id;
    }

    public boolean isMotorConnected() {
        return isMotorConnected;
    }

    public AngularVelocity getVelocity() {
        return velocity;
    }

    public Angle getPosition() {
        return position;
    }

    public AngularAcceleration getAcceleration() {
        return acceleration;
    }

    public Temperature getTemp() {
        return temp;
    }

  public Current getSupplyCurrent() {
        return supplyCurrent;
    }


  public Current getStatorCurrent() {
        return statorCurrent;
    }

  public Voltage getVoltage() {
        return voltage;
    }
        
  public static final LoggedTalonFXStruct struct = new LoggedTalonFXStruct();
}