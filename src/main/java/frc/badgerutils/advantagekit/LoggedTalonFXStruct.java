package frc.badgerutils.advantagekit;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Celsius;
import static edu.wpi.first.units.Units.Rotations;
import static edu.wpi.first.units.Units.RotationsPerSecond;
import static edu.wpi.first.units.Units.RotationsPerSecondPerSecond;
import static edu.wpi.first.units.Units.Volts;

import java.nio.ByteBuffer;

import edu.wpi.first.util.struct.Struct;

public class LoggedTalonFXStruct implements Struct<LoggedTalonFX> {

    @Override
    public Class<LoggedTalonFX> getTypeClass() {
        return LoggedTalonFX.class;
    }

    @Override
    public String getTypeName() {
        return "LoggedTalonFX";
    }

    @Override
    public int getSize() {
        return kSizeInt32 + 1 + kSizeDouble * 7;
    }

    @Override
    public String getSchema() {
        return "int32 id;bool isMotorConnected;double velocity;double position;double acceleration;double temp;double supplyCurrent;double statorCurrent;double voltage";
    }

    @Override
    public LoggedTalonFX unpack(ByteBuffer bb) {
        int id = bb.getInt();
        boolean isMotorConnected = bb.get() != 0;
        double velocity = bb.getDouble();
        double position = bb.getDouble();
        double acceleration = bb.getDouble();
        double temp = bb.getDouble();
        double supplyCurrent = bb.getDouble();
        double statorCurrent = bb.getDouble();
        double voltage = bb.getDouble();

        return new LoggedTalonFX(id, isMotorConnected, RotationsPerSecond.of(velocity), Rotations.of(position), RotationsPerSecondPerSecond.of(acceleration), Celsius.of(temp), Amps.of(supplyCurrent), Amps.of(statorCurrent), Volts.of(voltage));
    }

    @Override
    public void pack(ByteBuffer bb, LoggedTalonFX value) {
        bb.putInt(value.getId());
        bb.put((byte) (value.isMotorConnected() ? 1 : 0));
        bb.putDouble(value.getVelocity().in(RotationsPerSecond));
        bb.putDouble(value.getPosition().in(Rotations));
        bb.putDouble(value.getAcceleration().in(RotationsPerSecondPerSecond));
        bb.putDouble(value.getTemp().in(Celsius));
        bb.putDouble(value.getSupplyCurrent().in(Amps));
        bb.putDouble(value.getStatorCurrent().in(Amps));
        bb.putDouble(value.getVoltage().in(Volts));
    }
  }