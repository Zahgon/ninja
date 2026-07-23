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

import static ninja.utils.NinjaConstant.HTTP_CACHE_CONTROL;
import static ninja.utils.NinjaConstant.HTTP_CACHE_CONTROL_DEFAULT;
import static ninja.utils.NinjaConstant.HTTP_USE_ETAG;
import static ninja.utils.NinjaConstant.HTTP_USE_ETAG_DEFAULT;
import java.util.Date;
import java.util.Optional;
import ninja.Context;
import ninja.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.inject.Inject;

public class HttpCacheToolkitImpl implements HttpCacheToolkit {

    private static final Logger logger = LoggerFactory.getLogger(HttpCacheToolkitImpl.class);

    private final NinjaProperties ninjaProperties;

    @Inject
    public HttpCacheToolkitImpl(NinjaProperties ninjaProperties) {
        this.ninjaProperties = ninjaProperties;
    }

    public boolean isModified(Optional<String> etag, Optional<Long> lastModified, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEtag(Context context, Result result, Long lastModified) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
