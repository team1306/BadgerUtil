package frc.badgerutils.advantagekit;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.hardware.TalonFX;

public class TestIOReal implements TestIO {
private  TalonFX leftMotor;
  private  TalonFX rightMotor;

    @Override
  public void updateInputs(TestIOInputs inputs) {
    StatusCode leftMotorStatus =
        BaseStatusSignal.refreshAll(leftSupplyCurrent, leftTemperature, leftVelocity);
    StatusCode rightMotorStatus =
        BaseStatusSignal.refreshAll(rightSupplyCurrent, rightTemperature, rightVelocity);

    inputs.leftMotor = new LoggedTalonFX(leftMotor.getDeviceID(), false, leftMotor.getVelocity().getValue(), null, null, null, null, null, null)

    inputs.leftMotor.isMotorConnected() = leftMotorStatus.isOK();

    inputs.leftSupplyCurrent = leftSupplyCurrent.getValue();
    inputs.rightSupplyCurrent = rightSupplyCurrent.getValue();

    inputs.leftTemp = leftTemperature.getValue();
    inputs.rightTemp = rightTemperature.getValue();

    inputs.leftVelocity = leftVelocity.getValue();
    inputs.rightVelocity = rightVelocity.getValue();
  }
}