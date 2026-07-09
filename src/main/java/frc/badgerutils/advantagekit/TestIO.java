package frc.badgerutils.advantagekit;

import frc.badgerutils.advantagekit.talonfx.LoggedTalonFX;
import org.littletonrobotics.junction.AutoLog;

public interface TestIO {
  @AutoLog
  public static class TestIOInputs {
    public LoggedTalonFX leftMotor;
    public LoggedTalonFX rightMotor;
  }

  public default void updateInputs(TestIOInputs inputs) {}

  public default void setDutyCycle(double dutyCycle) {}
}
