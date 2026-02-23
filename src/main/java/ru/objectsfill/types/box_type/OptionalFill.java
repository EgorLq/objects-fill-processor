package ru.objectsfill.types.box_type;

import ru.objectsfill.object_param.Fill;

import java.util.Optional;
import java.util.stream.Stream;

import static ru.objectsfill.utils.RandomGenerator.randomAlphabet;

/**
 * Generates random {@link Optional} values.
 * Always produces a non-empty {@code Optional} wrapping a random string,
 * since the generic inner type is not available via reflection at the field level.
 */
public class OptionalFill implements BoxTypeFill {

    @Override
    public Object generate(Fill fill) {
        return Optional.of(randomAlphabet(fill));
    }

    @Override
    public Stream<Object> fillStream(Fill fill) {
        return createStreamWithVal.apply(fill).apply(generate(fill));
    }
}
