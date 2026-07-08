package frc.badgerutils.advantagekit;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Celsius;
import static edu.wpi.first.units.Units.Rotations;
import static edu.wpi.first.units.Units.RotationsPerSecond;
import static edu.wpi.first.units.Units.RotationsPerSecondPerSecond;
import static edu.wpi.first.units.Units.Volts;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.util.struct.StructSerializable;

/** A record that contains all of the fields that should be logged from a TalonFX motor */
public record LoggedTalonFX(
    int id,
    boolean isMotorConnected,
    double velocityRps,
    double positionRotations,
    double accelerationRps2,
    double tempCelsius,
    double supplyCurrentAmps,
    double statorCurrentAmps,
    double voltageVolts
) implements StructSerializable {

  public LoggedTalonFX(
      int id,
      boolean isMotorConnected,
      AngularVelocity velocity,
      Angle position,
      AngularAcceleration acceleration,
      Temperature temp,
      Current supplyCurrent,
      Current statorCurrent,
      Voltage voltage) {
    this(
        id,
        isMotorConnected,
        velocity.in(RotationsPerSecond),
        position.in(Rotations),
        acceleration.in(RotationsPerSecondPerSecond),
        temp.in(Celsius),
        supplyCurrent.in(Amps),
        statorCurrent.in(Amps),
        voltage.in(Volts)
    );
  }

  public int getId() {
    return id;
  }

  public AngularVelocity getVelocity() {
    return RotationsPerSecond.of(velocityRps);
  }

  public Angle getPosition() {
    return Rotations.of(positionRotations);
  }

  public AngularAcceleration getAcceleration() {
    return RotationsPerSecondPerSecond.of(accelerationRps2);
  }

  public Temperature getTemp() {
    return Celsius.of(tempCelsius);
  }

  public Current getSupplyCurrent() {
    return Amps.of(supplyCurrentAmps);
  }

  public Current getStatorCurrent() {
    return Amps.of(statorCurrentAmps);
  }

  public Voltage getVoltage() {
    return Volts.of(voltageVolts);
  }

  public static final LoggedTalonFXStruct struct = new LoggedTalonFXStruct();
}