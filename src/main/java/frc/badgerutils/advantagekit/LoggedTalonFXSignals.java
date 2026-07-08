package frc.badgerutils.advantagekit;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;

public class LoggedTalonFXSignals {
  private final TalonFX motor;

  private final StatusSignal<AngularVelocity> velocity;
  private final StatusSignal<Angle> position;
  private final StatusSignal<AngularAcceleration> acceleration;
  private final StatusSignal<Temperature> temperature;
  private final StatusSignal<Current> supplyCurrent;
  private final StatusSignal<Current> statorCurrent;
  private final StatusSignal<Voltage> voltage;

  public LoggedTalonFXSignals(TalonFX motor) {
    this.motor = motor;

    velocity = motor.getVelocity();
    position = motor.getPosition();
    acceleration = motor.getAcceleration();
    temperature = motor.getDeviceTemp();
    supplyCurrent = motor.getSupplyCurrent();
    statorCurrent = motor.getStatorCurrent();
    voltage = motor.getMotorVoltage();
  }

  public boolean refreshAndCheckConnection() {
    StatusCode status =
        BaseStatusSignal.refreshAll(
            velocity, position, acceleration, temperature, supplyCurrent, statorCurrent, voltage);

    return status.isOK();
  }

  public LoggedTalonFX createLoggedTalonFX() {
    boolean isConnected = refreshAndCheckConnection();

    return new LoggedTalonFX(
        motor.getDeviceID(),
        isConnected,
        velocity.getValue(),
        position.getValue(),
        acceleration.getValue(),
        temperature.getValue(),
        supplyCurrent.getValue(),
        statorCurrent.getValue(),
        voltage.getValue());
  }
}
