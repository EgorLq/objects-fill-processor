package ru.objectsfill.types.box_type;

import ru.objectsfill.object_param.Fill;

import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

/**
 * Generates random {@link LocalDate} values.
 * Produces dates within a range of +/- 365 days from today.
 */
public class LocalDateFill implements BoxTypeFill {

    @Override
    public Object generate(Fill fill) {
        long offset = ThreadLocalRandom.current().nextLong(-365, 366);
        return LocalDate.now().plusDays(offset);
    }

    @Override
    public Stream<Object> fillStream(Fill fill) {
        return createStreamWithVal.apply(fill).apply(generate(fill));
    }
}
