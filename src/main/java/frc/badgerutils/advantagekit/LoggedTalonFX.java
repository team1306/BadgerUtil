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
    private double id;
    private boolean isMotorConnected;
    private AngularVelocity velocity;
    private Angle position;
    private AngularAcceleration acceleration;
    private Temperature temp;
    private Current supplyCurrent;
    private Current statorCurrent;
    private Voltage voltage;
        
  /** Translation2d struct for serialization. */
  public static final LoggedTalonFXStruct struct = new LoggedTalonFXStruct();
    }