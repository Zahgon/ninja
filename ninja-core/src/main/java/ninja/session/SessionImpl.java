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
package ninja.session;

import com.google.common.collect.ImmutableMap;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import ninja.Context;
import ninja.Cookie;
import ninja.Result;
import ninja.utils.Clock;
import ninja.utils.CookieDataCodec;
import ninja.utils.CookieEncryption;
import ninja.utils.Crypto;
import ninja.utils.NinjaConstant;
import ninja.utils.NinjaProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.inject.Inject;

public class SessionImpl implements Session {

    private final static Logger logger = LoggerFactory.getLogger(SessionImpl.class);

    private final Crypto crypto;

    private final CookieEncryption encryption;

    private final Clock time;

    private Long sessionExpireTimeInMs;

    private final Long defaultSessionExpireTimeInMs;

    private final Boolean sessionSendOnlyIfChanged;

    private final Boolean sessionTransferredOverHttpsOnly;

    private final Boolean sessionHttpOnly;

    private final String applicationCookieDomain;

    private final Map<String, String> data = new HashMap<String, String>();

    /**
     * Has cookie been changed => only send new cookie stuff has been changed
     */
    private boolean sessionDataHasBeenChanged = false;

    private final String sessionCookieName;

    @Inject
    public SessionImpl(Crypto crypto, CookieEncryption encryption, NinjaProperties ninjaProperties, Clock clock) {
        this.crypto = crypto;
        this.encryption = encryption;
        this.time = clock;
        // read configuration stuff:
        Integer sessionExpireTimeInSeconds = ninjaProperties.getInteger(NinjaConstant.sessionExpireTimeInSeconds);
        if (sessionExpireTimeInSeconds != null) {
            this.defaultSessionExpireTimeInMs = sessionExpireTimeInSeconds * 1000L;
        } else {
            this.defaultSessionExpireTimeInMs = null;
        }
        this.sessionExpireTimeInMs = defaultSessionExpireTimeInMs;
        this.sessionSendOnlyIfChanged = ninjaProperties.getBooleanWithDefault(NinjaConstant.sessionSendOnlyIfChanged, true);
        this.sessionTransferredOverHttpsOnly = ninjaProperties.getBooleanWithDefault(NinjaConstant.sessionTransferredOverHttpsOnly, true);
        this.sessionHttpOnly = ninjaProperties.getBooleanWithDefault(NinjaConstant.sessionHttpOnly, true);
        this.applicationCookieDomain = ninjaProperties.get(NinjaConstant.applicationCookieDomain);
        String applicationCookiePrefix = ninjaProperties.getOrDie(NinjaConstant.applicationCookiePrefix);
        this.sessionCookieName = applicationCookiePrefix + ninja.utils.NinjaConstant.SESSION_SUFFIX;
    }

    @Override
    public void init(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean shouldExpire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setExpiryTime(Long expiryTimeMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkExpire() {
        if (sessionExpireTimeInMs != null) {
            if (shouldExpire()) {
                sessionDataHasBeenChanged = true;
                data.clear();
            } else {
                // Everything's alright => prolong session
                data.put(TIMESTAMP_KEY, "" + time.currentTimeMillis());
            }
        }
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAuthenticityToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void save(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String remove(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Cookie.Builder createApplicationCookie(String sessionCookieName, String value, Context context) {
        Cookie.Builder cookie = Cookie.builder(sessionCookieName, value);
        cookie.setPath(context.getContextPath() + "/");
        if (applicationCookieDomain != null) {
            cookie.setDomain(applicationCookieDomain);
        }
        if (sessionTransferredOverHttpsOnly != null) {
            cookie.setSecure(sessionTransferredOverHttpsOnly);
        }
        if (sessionHttpOnly != null) {
            cookie.setHttpOnly(sessionHttpOnly);
        }
        return cookie;
    }
}
