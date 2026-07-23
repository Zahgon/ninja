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
package ninja.utils;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NinjaModeHelper {

    static Logger logger = LoggerFactory.getLogger(NinjaModeHelper.class);

    public static Optional<NinjaMode> determineModeFromSystemProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NinjaMode determineModeFromSystemPropertiesOrProdIfNotSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
