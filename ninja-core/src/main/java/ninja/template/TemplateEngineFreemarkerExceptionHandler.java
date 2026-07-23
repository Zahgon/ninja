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
package ninja.template;

import java.io.PrintWriter;
import java.io.Writer;
import ninja.utils.NinjaProperties;
import org.slf4j.Logger;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import freemarker.core.Environment;
import freemarker.template.TemplateException;
import freemarker.template.TemplateExceptionHandler;

/**
 * A general exception handler for Freemarker.
 * - Outputs a readable error in test / dev mode.
 * - Outputs a general error message in production.
 *
 * @author ra
 */
@Singleton
public class TemplateEngineFreemarkerExceptionHandler implements TemplateExceptionHandler {

    private final NinjaProperties ninjaProperties;

    private final Logger logger;

    @Inject
    public TemplateEngineFreemarkerExceptionHandler(Logger logger, NinjaProperties ninjaProperties) {
        this.logger = logger;
        this.ninjaProperties = ninjaProperties;
    }

    public void handleTemplateException(TemplateException te, Environment env, Writer out) throws TemplateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
