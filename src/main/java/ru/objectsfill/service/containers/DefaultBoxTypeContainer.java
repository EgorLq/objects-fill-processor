package ru.objectsfill.service.containers;

import ru.objectsfill.service.interfaces.BoxTypeContainerService;
import ru.objectsfill.types.box_type.*;
import ru.objectsfill.types.primitive_type.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Default registry of {@link BoxTypeFill} implementations for all built-in types:
 * primitives, wrappers, String, UUID, BigDecimal, Date, java.time types, and Optional.
 */
public class DefaultBoxTypeContainer implements BoxTypeContainerService {

    private final Map<Class<?>, BoxTypeFill> container;

    /**
     * Constructs the container and registers all built-in type handlers.
     */
    public DefaultBoxTypeContainer() {
        container = new HashMap<>();
        container.putIfAbsent(BigDecimal.class, new BigDecimalFill());
        container.putIfAbsent(Long.class, new LongFill());
        container.putIfAbsent(Integer.class, new IntegerFill());
        container.putIfAbsent(Boolean.class, new BooleanFill());
        container.putIfAbsent(Double.class, new DoubleFill());
        container.putIfAbsent(Date.class, new DateFill());
        container.putIfAbsent(String.class, new StringFill());
        container.putIfAbsent(UUID.class, new UUIDFill());
        container.putIfAbsent(Character.class, new CharacterFill());
        container.putIfAbsent(int.class, new PrimitiveInt());
        container.putIfAbsent(long.class, new PrimitiveLong());
        container.putIfAbsent(double.class, new PrimitiveDouble());
        container.putIfAbsent(boolean.class, new PrimitiveBoolean());
        container.putIfAbsent(char.class, new PrimitiveChar());
        container.putIfAbsent(LocalDate.class, new LocalDateFill());
        container.putIfAbsent(LocalDateTime.class, new LocalDateTimeFill());
        container.putIfAbsent(LocalTime.class, new LocalTimeFill());
        container.putIfAbsent(Instant.class, new InstantFill());
        container.putIfAbsent(ZonedDateTime.class, new ZonedDateTimeFill());
        container.putIfAbsent(Optional.class, new OptionalFill());
    }

    /**
     * {@inheritDoc}
     */
    public Map<Class<?>, BoxTypeFill>  getContainer() {
        return container;
    }

}
