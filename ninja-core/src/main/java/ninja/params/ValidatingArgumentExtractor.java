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

import ninja.Context;
import ninja.validation.Validator;
import java.util.List;

/**
 * Argument extractor that wraps another argument extractor and validates
 * its argument
 *
 * @author James Roper
 */
public class ValidatingArgumentExtractor<T> implements ArgumentExtractor<T> {

    private final ArgumentExtractor<T> wrapped;

    private final List<Validator<T>> validators;

    public ValidatingArgumentExtractor(ArgumentExtractor<T> wrapped, List<Validator<T>> validators) {
        this.wrapped = wrapped;
        this.validators = validators;
    }

    @Override
    public T extract(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<T> getExtractedType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
