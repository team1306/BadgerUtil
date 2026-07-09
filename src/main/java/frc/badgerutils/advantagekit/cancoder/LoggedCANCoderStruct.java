package frc.badgerutils.advantagekit.cancoder;

import edu.wpi.first.util.struct.Struct;
import java.nio.ByteBuffer;

/** A struct that can serialize and deserialize a LoggedCANCoder object. */
public class LoggedCANCoderStruct implements Struct<LoggedCANCoder> {
  @Override
  public Class<LoggedCANCoder> getTypeClass() {
    return LoggedCANCoder.class;
  }

  @Override
  public String getTypeName() {
    return "LoggedCANCoder";
  }

  @Override
  public int getSize() {
    return kSizeInt32 + 1 + kSizeDouble * 3;
  }

  @Override
  public String getSchema() {
    return "int32 id;bool isConnected;double velocity;double position;double absolutePosition";
  }

  @Override
  public LoggedCANCoder unpack(ByteBuffer bb) {
    int id = bb.getInt();
    boolean isConnected = bb.get() != 0;
    double velocity = bb.getDouble();
    double position = bb.getDouble();
    double absolutePosition = bb.getDouble();

    return new LoggedCANCoder(id, isConnected, velocity, position, absolutePosition);
  }

  @Override
  public void pack(ByteBuffer bb, LoggedCANCoder value) {
    bb.putInt(value.id());
    bb.put((byte) (value.isConnected() ? 1 : 0));
    bb.putDouble(value.velocity());
    bb.putDouble(value.position());
    bb.putDouble(value.absolutePosition());
  }
}
