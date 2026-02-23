package ru.objectsfill.types.box_type;

import ru.objectsfill.object_param.Fill;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

/**
 * Generates random {@link LocalDateTime} values.
 * Produces date-times within a range of +/- 365 days from now.
 */
public class LocalDateTimeFill implements BoxTypeFill {

    @Override
    public Object generate(Fill fill) {
        long offsetSeconds = ThreadLocalRandom.current().nextLong(-365L * 86400, 366L * 86400);
        return LocalDateTime.now().plusSeconds(offsetSeconds);
    }

    @Override
    public Stream<Object> fillStream(Fill fill) {
        return createStreamWithVal.apply(fill).apply(generate(fill));
    }
}
