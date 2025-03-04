package com.github.xiongdi.id.generator;

import com.github.xiongdi.id.generator.custom.TimeBasedAndBusinessIdGenerator;
import com.github.xiongdi.id.generator.custom.TimeBasedAndRandomIdGenerator;
import com.github.xiongdi.id.generator.uuid.UUIDv7Generator;
import com.github.xiongdi.id.generator.uuid.UUIDv8Generator;

import java.util.UUID;

public class IdUtil {

    public static Long businessId() {
        return TimeBasedAndBusinessIdGenerator.next();
    }

    public static Long randomId() {
        return TimeBasedAndRandomIdGenerator.next();
    }

    public static UUID v7UUID() {
        return UUIDv7Generator.next();
    }

    public static UUID v8UUID() {
        return UUIDv8Generator.next();
    }
}
