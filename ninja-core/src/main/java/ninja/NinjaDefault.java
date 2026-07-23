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

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import javax.management.RuntimeErrorException;
import com.google.common.base.Charsets;
import com.google.common.io.CharStreams;
import ninja.diagnostics.DiagnosticError;
import ninja.diagnostics.DiagnosticErrorBuilder;
import ninja.exceptions.BadRequestException;
import ninja.exceptions.ForbiddenRequestException;
import ninja.exceptions.RenderingException;
import ninja.exceptions.RequestNotFoundException;
import ninja.i18n.Messages;
import ninja.lifecycle.LifecycleService;
import ninja.utils.Message;
import ninja.utils.NinjaConstant;
import ninja.utils.NinjaProperties;
import ninja.utils.ResultHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.inject.Inject;

public class NinjaDefault implements Ninja {

    private static final Logger logger = LoggerFactory.getLogger(NinjaDefault.class);

    /**
     * The most important thing: A cool logo.
     */
    private static final String NINJA_LOGO = "\n" + " _______  .___ _______        ____.  _____   \n" + " \\      \\ |   |\\      \\      |    | /  _  \\  \n" + " /   |   \\|   |/   |   \\     |    |/  /_\\  \\ \n" + "/    |    \\   /    |    \\/\\__|    /    |    \\  https://www.ninjaframework.org\n" + "\\____|__  /___\\____|__  /\\________\\____|__  /  @ninjaframework\n" + "     web\\/framework   \\/                  \\/   {}\n";

    private static final String NINJA_LOGO_LOCATION = "ninja/logo.txt";

    private static final String NINJA_BUILTIN_PROPERTIES_FILE = "ninja/ninja-builtin.properties";

    private static final String NINJA_BUILTIN_PROPERTIES_NINJA_VERSION_KEY = "ninja.version";

    @Inject
    protected LifecycleService lifecycleService;

    @Inject
    protected Router router;

    @Inject
    protected ResultHandler resultHandler;

    @Inject
    protected Messages messages;

    @Inject
    protected NinjaProperties ninjaProperties;

    public boolean isDiagnosticsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onRouteRequest(Context.Impl context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void renderErrorResultAndCatchAndLogExceptions(Result result, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onFrameworkStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onFrameworkShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////
    // Results for exceptions (404, 500 etc)
    ////////////////////////////////////////////////////////////////////////////
    @Override
    public Result onException(Context context, Exception exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result onException(Context context, Exception exception, Result underlyingResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result getRenderingExceptionResult(Context context, RenderingException exception, Result underlyingResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Deprecated. Check {@link Ninja#getInternalServerErrorResult(Context, Exception, Result)}.
     */
    @Deprecated
    public Result getInternalServerErrorResult(Context context, Exception exception) {
        return getInternalServerErrorResult(context, exception, null);
    }

    @Override
    public Result getInternalServerErrorResult(Context context, Exception exception, Result underlyingResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result getNotFoundResult(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result getNotFoundResult(Context context, RequestNotFoundException exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result getBadRequestResult(Context context, BadRequestException exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result getUnauthorizedResult(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result getForbiddenResult(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result getForbiddenResult(Context context, ForbiddenRequestException exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Message buildErrorMessage(Context context, String errorTextKey, String errorTextDefault, Optional<Throwable> exception, Optional<Result> underlyingResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Simply reads a property resource file that contains the version of this
     * Ninja build. Helps to identify the Ninja version currently running.
     *
     * @return The version of Ninja. Eg. "1.6-SNAPSHOT" while developing of "1.6" when released.
     */
    private String readNinjaVersion() {
        String ninjaVersion;
        try (InputStream stream = Thread.currentThread().getContextClassLoader().getResourceAsStream(NINJA_BUILTIN_PROPERTIES_FILE)) {
            Properties prop = new Properties();
            prop.load(stream);
            ninjaVersion = prop.getProperty(NINJA_BUILTIN_PROPERTIES_NINJA_VERSION_KEY);
        } catch (Exception e) {
            //this should not happen. Never.
            throw new RuntimeErrorException(new Error("Something is wrong with your build. Cannot find resource " + NINJA_BUILTIN_PROPERTIES_FILE));
        }
        return ninjaVersion;
    }

    private void showSplashScreenViaLogger() {
        String ninjaVersion = readNinjaVersion();
        // log Ninja splash screen, from resources if available (so it can be overridden)
        try (InputStream is = this.getClass().getClassLoader().getResourceAsStream(NINJA_LOGO_LOCATION);
            InputStreamReader reader = new InputStreamReader(Objects.requireNonNull(is), Charsets.UTF_8)) {
            logger.info(CharStreams.toString(reader), ninjaVersion);
        } catch (IOException | NullPointerException e) {
            // if anything happens, use the old one
            logger.info(NINJA_LOGO, ninjaVersion);
        }
    }
}
