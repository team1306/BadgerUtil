package frc.badgerutils.motor;

import com.ctre.phoenix6.configs.*;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.AngularAccelerationUnit;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Velocity;

public class MotorConfigUtils {
    /** Creates a Slot0Configs object with the desired PID and feedforward gains for a motor.
     * @param kP the PID's proportional gain
     * @param kI the PID's integral gain
     * @param kD the PID's derivative gain
     * @param kS the feedforward's static gain
     * @param kV the feedforward's velocity gain
     * @param kG the feedforward's gravity gain
     * @param kA the feedforward's acceleration gain
     * @return A Slot0Configs object which can be applied to the motor configurator.
     */
    public static Slot0Configs createSlot0Config(double kP, double kI, double kD, double kS, double kV, double kG, double kA, GravityTypeValue gravityType) {
        Slot0Configs config = new Slot0Configs();
        config.kP = kP;
        config.kI = kI;
        config.kD = kD;
        config.kS = kS;
        config.kV = kV;
        config.kG = kG;
        config.kA = kA;
        config.GravityType = gravityType;
        return config;
    }

    /**
     * Creates a MotorOutputConfigs object with the desired inverted and idle mode values.
     * @param inverted whether the motor is inverted. Clockwise_Positive is normal; Counterclockwise_Positive is reversed.
     * @param idleMode how the motor behaves when no voltage is applied. Options are Brake or Coast.
     * @return A MotorOutputConfigs object which can be applied to the motor configurator.
     */
    public static MotorOutputConfigs createMotorOutputConfig(InvertedValue inverted, NeutralModeValue idleMode) {
        return new MotorOutputConfigs().withInverted(inverted).withNeutralMode(idleMode);
    }

    /**
     * Creates a CurrentLimitsConfigs object with the desired current limits.
     * @param statorCurrentLimit the output current (amps) of the motor
     * @param supplyCurrentLimit the maximum current (amps) that can be drawn from the battery
     * @return A CurrentLimitsConfigs object which can be applied to the motor configurator.
     */
    public static CurrentLimitsConfigs createCurrentLimitsConfig(Current statorCurrentLimit, Current supplyCurrentLimit) {
        return new CurrentLimitsConfigs().withStatorCurrentLimitEnable(true).withSupplyCurrentLimitEnable(true)
            .withStatorCurrentLimit(statorCurrentLimit).withSupplyCurrentLimit(supplyCurrentLimit);
    }

    /**
     * Creates a MotionMagicConfigs object with the desired constraints.
     * @param maxVelocity The maximum velocity of the system (units/s)
     * @param maxAcceleration The maximum Acceleration of the system (units/s^2)
     * @param maxJerk The maximum Jerk of the system (units/s^3)
     * @return A MotionMagicConfigs object which can be applied to the motor configurator.
     */
    public static MotionMagicConfigs createMotionMagicConfig(AngularVelocity maxVelocity, AngularAcceleration maxAcceleration, Velocity<AngularAccelerationUnit> maxJerk) {
        return createMotionMagicConfig(maxVelocity, maxAcceleration).withMotionMagicJerk(maxJerk);
    }

    /**
     * Creates a MotionMagicConfigs object with the desired constraints.
     * @param maxVelocity The maximum velocity of the system (units/s)
     * @param maxAcceleration The maximum Acceleration of the system (units/s/s)
     * @return A MotionMagicConfigs object which can be applied to the motor configurator.
     */
    public static MotionMagicConfigs createMotionMagicConfig(AngularVelocity maxVelocity, AngularAcceleration maxAcceleration) {
        return new MotionMagicConfigs().withMotionMagicCruiseVelocity(maxVelocity).withMotionMagicAcceleration(maxAcceleration);
    }
}
