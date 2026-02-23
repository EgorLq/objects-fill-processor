package ru.objectsfill.types.box_type;

import ru.objectsfill.object_param.Fill;

import java.time.LocalTime;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

/**
 * Generates random {@link LocalTime} values.
 * Produces random times within a full 24-hour range.
 */
public class LocalTimeFill implements BoxTypeFill {

    @Override
    public Object generate(Fill fill) {
        int secondOfDay = ThreadLocalRandom.current().nextInt(0, 86400);
        return LocalTime.ofSecondOfDay(secondOfDay);
    }

    @Override
    public Stream<Object> fillStream(Fill fill) {
        return createStreamWithVal.apply(fill).apply(generate(fill));
    }
}
