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

import javax.inject.Singleton;
import ninja.AsyncResult;
import ninja.Context;
import ninja.Renderable;
import ninja.Result;
import ninja.exceptions.BadRequestException;
import ninja.exceptions.NinjaException;
import ninja.template.TemplateEngine;
import ninja.template.TemplateEngineManager;
import org.slf4j.Logger;
import com.google.inject.Inject;

@Singleton
public class ResultHandler {

    private final TemplateEngineManager templateEngineManager;

    private final Logger logger;

    @Inject
    public ResultHandler(Logger logger, TemplateEngineManager templateEngineManager) {
        this.logger = logger;
        this.templateEngineManager = templateEngineManager;
    }

    public void handleResult(Result result, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void handleRenderable(Renderable renderable, Context context, Result result) {
        renderable.render(context, result);
    }

    private void renderWithTemplateEngineOrRaw(Context context, Result result) {
        // if content type is not yet set in result we copy it over from the
        // request accept header
        if (result.getContentType() == null) {
            if (result.supportedContentTypes().contains(context.getAcceptContentType())) {
                result.contentType(context.getAcceptContentType());
            } else if (result.fallbackContentType().isPresent()) {
                result.contentType(result.fallbackContentType().get());
            } else {
                throw new BadRequestException("No idea how to handle incoming request with Accept:" + context.getAcceptContentType() + " at route " + context.getRequestPath());
            }
        }
        // try to get a suitable rendering engine...
        TemplateEngine templateEngine = templateEngineManager.getTemplateEngineForContentType(result.getContentType());
        if (templateEngine != null) {
            templateEngine.invoke(context, result);
        } else {
            throw new NinjaException(404, "No template engine found for result content type " + result.getContentType());
        }
    }
}
