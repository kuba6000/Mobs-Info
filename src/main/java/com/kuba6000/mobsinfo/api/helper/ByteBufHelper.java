package com.kuba6000.mobsinfo.api.helper;

import java.nio.charset.StandardCharsets;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;

public class ByteBufHelper {

    public static void writeString(ByteBuf byteBuf, String string) {
        byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
        byteBuf.writeInt(bytes.length);
        byteBuf.writeBytes(bytes);
    }

    public static String readString(ByteBuf byteBuf) {
        return new String(readByteArray(byteBuf), StandardCharsets.UTF_8);
    }

    public static byte[] readByteArray(ByteBuf byteBuf) {
        int length = byteBuf.readInt();
        if (length < 0 || length > byteBuf.readableBytes()) {
            throw new DecoderException(
                "Invalid length " + length + ", only " + byteBuf.readableBytes() + " bytes available");
        }
        return readBytes(byteBuf, length);
    }

    public static byte[] readRemaining(ByteBuf byteBuf) {
        return readBytes(byteBuf, byteBuf.readableBytes());
    }

    private static byte[] readBytes(ByteBuf byteBuf, int length) {
        byte[] bytes = new byte[length];
        byteBuf.readBytes(bytes);
        return bytes;
    }
}
