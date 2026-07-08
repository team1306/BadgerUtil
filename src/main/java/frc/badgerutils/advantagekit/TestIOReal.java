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

public class TestIOReal implements TestIO {
  private TalonFX leftMotor;
  private TalonFX rightMotor;

  private StatusSignal<AngularVelocity> leftVelocity;
  private StatusSignal<AngularVelocity> rightVelocity;
  private StatusSignal<Angle> leftPosition;
  private StatusSignal<Angle> rightPosition;
  private StatusSignal<AngularAcceleration> leftAcceleration;
  private StatusSignal<AngularAcceleration> rightAcceleration;
  private StatusSignal<Temperature> leftTemperature;
  private StatusSignal<Temperature> rightTemperature;
  private StatusSignal<Current> leftSupplyCurrent;
  private StatusSignal<Current> rightSupplyCurrent;
  private StatusSignal<Current> leftStatorCurrent;
  private StatusSignal<Current> rightStatorCurrent;
  private StatusSignal<Voltage> leftVoltage;
  private StatusSignal<Voltage> rightVoltage;

  @Override
  public void updateInputs(TestIOInputs inputs) {
    StatusCode leftMotorStatus =
        BaseStatusSignal.refreshAll(
            leftSupplyCurrent,
            leftTemperature,
            leftVelocity,
            leftPosition,
            leftAcceleration,
            leftStatorCurrent,
            leftVoltage);
    StatusCode rightMotorStatus =
        BaseStatusSignal.refreshAll(
            rightSupplyCurrent,
            rightTemperature,
            rightVelocity,
            rightPosition,
            rightAcceleration,
            rightStatorCurrent,
            rightVoltage);

    inputs.leftMotor =
        new LoggedTalonFX(
            leftMotor.getDeviceID(),
            leftMotorStatus == StatusCode.OK,
            leftVelocity.getValue(),
            leftPosition.getValue(),
            leftAcceleration.getValue(),
            leftTemperature.getValue(),
            leftSupplyCurrent.getValue(),
            leftStatorCurrent.getValue(),
            leftVoltage.getValue());

    inputs.rightMotor =
        new LoggedTalonFX(
            rightMotor.getDeviceID(),
            rightMotorStatus == StatusCode.OK,
            rightVelocity.getValue(),
            rightPosition.getValue(),
            rightAcceleration.getValue(),
            rightTemperature.getValue(),
            rightSupplyCurrent.getValue(),
            rightStatorCurrent.getValue(),
            rightVoltage.getValue());
  }
}
