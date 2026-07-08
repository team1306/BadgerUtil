package frc.badgerutils.advantagekit;

import com.ctre.phoenix6.hardware.TalonFX;

public class TestIOReal implements TestIO {
  private TalonFX leftMotor;
  private TalonFX rightMotor;

  private LoggedTalonFXSignals leftMotorSignals;
  private LoggedTalonFXSignals rightMotorSignals;

  public TestIOReal() {
    this.leftMotor = new TalonFX(0);
    this.rightMotor = new TalonFX(1);

    this.leftMotorSignals = new LoggedTalonFXSignals(leftMotor);
    this.rightMotorSignals = new LoggedTalonFXSignals(rightMotor);
  }

  @Override
  public void updateInputs(TestIOInputs inputs) {
    inputs.leftMotor = leftMotorSignals.createLoggedTalonFX();
    inputs.rightMotor = rightMotorSignals.createLoggedTalonFX();
  }
}
