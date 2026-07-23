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
package ninja;

import java.nio.charset.Charset;
import ninja.utils.NinjaConstant;
import ninja.utils.NinjaProperties;
import org.apache.commons.codec.binary.Base64;
import com.google.inject.Inject;

/**
 * A Ninja filter that implements HTTP BASIC Authentication.
 *
 * @author James Moger
 */
public class BasicAuthFilter implements Filter {

    protected final Ninja ninja;

    protected final UsernamePasswordValidator credentialsValidator;

    protected final String challenge;

    protected final String realm;

    @Inject
    public BasicAuthFilter(Ninja ninja, NinjaProperties ninjaProperties, UsernamePasswordValidator validator) {
        this.ninja = ninja;
        this.credentialsValidator = validator;
        this.realm = ninjaProperties.getWithDefault(NinjaConstant.applicationName, "Ninja");
        this.challenge = "Basic realm=\"" + realm + "\"";
    }

    @Override
    public Result filter(FilterChain chain, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
