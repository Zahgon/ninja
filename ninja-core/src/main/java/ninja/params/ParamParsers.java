/**
 * Copyright (C) the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package ninja.params;

import java.lang.reflect.Array;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.joda.time.LocalDateTime;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.UUID;
import ninja.validation.ConstraintViolation;
import ninja.validation.IsDate;
import ninja.validation.IsEnum;
import ninja.validation.IsFloat;
import ninja.validation.IsInteger;
import ninja.validation.IsUUID;
import ninja.validation.Validation;

/**
 * Built in parsers for parameters
 *
 * @author James Roper
 * @author Jonathan Lannoy
 */
@Singleton
public class ParamParsers {

    private static final Map<Class<?>, ParamParser<?>> PARAM_PARSERS = ImmutableMap.<Class<?>, ParamParser<?>>builder().put(Integer.class, new IntegerParamParser()).put(int.class, new PrimitiveIntegerParamParser()).put(Boolean.class, new BooleanParamParser()).put(boolean.class, new PrimitiveBooleanParamParser()).put(Long.class, new LongParamParser()).put(long.class, new PrimitiveLongParamParser()).put(Float.class, new FloatParamParser()).put(float.class, new PrimitiveFloatParamParser()).put(Double.class, new DoubleParamParser()).put(double.class, new PrimitiveDoubleParamParser()).put(String.class, new StringParamParser()).put(Byte.class, new ByteParamParser()).put(byte.class, new PrimitiveByteParamParser()).put(Short.class, new ShortParamParser()).put(short.class, new PrimitiveShortParamParser()).put(Character.class, new CharacterParamParser()).put(char.class, new PrimitiveCharacterParamParser()).put(Date.class, new DateParamParser()).put(UUID.class, new UUIDParamParser()).build();

    private final Set<ParamParser> customParsers;

    @Inject
    public ParamParsers(Set<ParamParser> customParsers) {
        this.customParsers = customParsers;
    }

    public ParamParser<?> getParamParser(Class<?> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registering enums is not anymore needed, the EnumParser will handle all possible enum values, ignoring case.
     */
    @Deprecated
    public static <E extends Enum<E>> void unregisterEnum(final Class<E> enumClass) {
        // Not anymore used
    }

    /**
     * Registering enums is not anymore needed, the EnumParser will handle all possible enum values, ignoring case.
     */
    @Deprecated
    public static <E extends Enum<E>> void registerEnum(final Class<E> enumClass) {
        // Not anymore used
    }

    /**
     * Registering enums is not anymore needed, the EnumParser will handle all possible enum values, ignoring case.
     */
    @Deprecated
    public static <E extends Enum<E>> void registerEnum(final Class<E> enumClass, final boolean caseSensitive) {
        // Not anymore used
    }

    public ArrayParamParser<?> getArrayParser(Class<?> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ListParamParser<?> getListParser(Class<?> targetInnerType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class PrimitiveIntegerParamParser implements ParamParser<Integer> {

        @Override
        public Integer parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Integer> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class IntegerParamParser implements ParamParser<Integer> {

        @Override
        public Integer parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Integer> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class BooleanParamParser implements ParamParser<Boolean> {

        @Override
        public Boolean parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Boolean> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Boolean parseBoolean(String value) {
            if (value == null) {
                return null;
            } else if (value.equalsIgnoreCase("true")) {
                return Boolean.TRUE;
            } else if (value.equalsIgnoreCase("false")) {
                return Boolean.FALSE;
            } else {
                return null;
            }
        }
    }

    public static class PrimitiveBooleanParamParser implements ParamParser<Boolean> {

        @Override
        public Boolean parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Boolean> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LongParamParser implements ParamParser<Long> {

        @Override
        public Long parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Long> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class PrimitiveLongParamParser implements ParamParser<Long> {

        @Override
        public Long parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Long> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class FloatParamParser implements ParamParser<Float> {

        @Override
        public Float parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Float> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class PrimitiveFloatParamParser implements ParamParser<Float> {

        @Override
        public Float parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Float> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class DoubleParamParser implements ParamParser<Double> {

        @Override
        public Double parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Double> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class PrimitiveDoubleParamParser implements ParamParser<Double> {

        @Override
        public Double parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Double> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class StringParamParser implements ParamParser<String> {

        @Override
        public String parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class EmptyStringParamParser implements ParamParser<String> {

        @Override
        public String parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ByteParamParser implements ParamParser<Byte> {

        @Override
        public Byte parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Byte> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class PrimitiveByteParamParser implements ParamParser<Byte> {

        @Override
        public Byte parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Byte> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ShortParamParser implements ParamParser<Short> {

        @Override
        public Short parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Short> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class PrimitiveShortParamParser implements ParamParser<Short> {

        @Override
        public Short parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Short> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class CharacterParamParser implements ParamParser<Character> {

        @Override
        public Character parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Character> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class PrimitiveCharacterParamParser implements ParamParser<Character> {

        @Override
        public Character parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Character> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class UUIDParamParser implements ParamParser<UUID> {

        @Override
        public UUID parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<UUID> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class GenericEnumParamParser<E extends Enum<E>> implements ParamParser<E> {

        private Class<E> targetType;

        public GenericEnumParamParser(Class<E> targetType) {
            this.targetType = targetType;
        }

        @Override
        public E parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<E> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class DateParamParser implements ParamParser<Date> {

        @Override
        public Date parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Date> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Parses a single string value as a CSV array of registered types.
     */
    public static class CsvParamParser<T> implements ParamParser<T[]> {

        private final Class<T[]> arrayType;

        private final ParamParser<T> itemParser;

        public CsvParamParser(Class<T[]> arrayType, ParamParser<T> parser) {
            this.arrayType = arrayType;
            this.itemParser = parser;
        }

        @Override
        public T[] parseParameter(String field, String parameterValue, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<T[]> getParsedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Parses a multi-valued parameter as an array of registered types.
     */
    public static class ArrayParamParser<T> {

        private final Class<T[]> arrayType;

        private final ParamParser<T> itemParser;

        public ArrayParamParser(Class<T[]> arrayType, ParamParser<T> parser) {
            this.arrayType = arrayType;
            this.itemParser = parser;
        }

        public T[] parseParameter(String field, String[] parameterValues, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Class<T[]> getArrayType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Class<T> getItemType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ListParamParser<T> {

        private final Class<T> itemType;

        private final ParamParser<T> itemParser;

        public ListParamParser(Class<T> itemType, ParamParser<T> parser) {
            this.itemType = itemType;
            this.itemParser = parser;
        }

        public List<T> parseParameter(String field, String[] parameterValues, Validation validation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Class<T> getItemType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
