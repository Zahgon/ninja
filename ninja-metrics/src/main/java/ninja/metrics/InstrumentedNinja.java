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
package ninja.metrics;

import ninja.Context;
import ninja.NinjaDefault;
import ninja.Result;
import ninja.Route;
import ninja.exceptions.BadRequestException;
import com.codahale.metrics.Counter;
import com.codahale.metrics.Meter;
import com.codahale.metrics.MetricRegistry;
import com.google.inject.Inject;

/**
 * An implementation of DefaultNinja instrumented for collecting request
 * metrics.
 *
 * @author James Moger
 */
public class InstrumentedNinja extends NinjaDefault {

    @Inject
    protected MetricsService metricsService;

    protected Meter allRequestsMeter;

    protected Counter activeRequests;

    protected Meter badRequests;

    protected Meter internalServerErrors;

    protected Meter routesNotFound;

    @Override
    public void onFrameworkStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Timed
    public void onRouteRequest(Context.Impl context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
