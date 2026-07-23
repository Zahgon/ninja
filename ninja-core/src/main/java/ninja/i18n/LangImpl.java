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
package ninja.i18n;

import java.util.Locale;
import java.util.Optional;
import ninja.Context;
import ninja.Cookie;
import ninja.Result;
import ninja.utils.NinjaConstant;
import ninja.utils.NinjaProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.common.base.Splitter;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class LangImpl implements Lang {

    private static Logger logger = LoggerFactory.getLogger(LangImpl.class);

    private final String applicationCookiePrefix;

    private final int TEN_YEARS = 60 * 60 * 24 * 365 * 10;

    private final NinjaProperties ninjaProperties;

    private final String DEFAULT_LANGUAGE;

    @Inject
    public LangImpl(NinjaProperties ninjaProperties) {
        this.ninjaProperties = ninjaProperties;
        this.applicationCookiePrefix = ninjaProperties.getOrDie(NinjaConstant.applicationCookiePrefix);
        this.DEFAULT_LANGUAGE = getDefaultLanguage(this.ninjaProperties);
    }

    @Override
    public void clearLanguage(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result setLanguage(String locale, Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getLanguage(Context context, Optional<Result> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the language cookie or generates one with a very long max age (ten years).
     *
     * @param context
     * @return The cookie
     */
    private Cookie generateNinjaLanguageCookie() {
        Cookie cookie = Cookie.builder(applicationCookiePrefix + ninja.utils.NinjaConstant.LANG_COOKIE_SUFFIX, "").setMaxAge(TEN_YEARS).build();
        return cookie;
    }

    @Override
    public boolean isLanguageDirectlySupportedByThisApplication(String language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Locale getLocaleFromStringOrDefault(Optional<String> language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getDefaultLanguage(NinjaProperties ninjaProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
