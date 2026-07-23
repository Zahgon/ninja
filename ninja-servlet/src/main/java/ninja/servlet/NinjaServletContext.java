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
package ninja.servlet;

import ninja.utils.AbstractContext;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import ninja.Cookie;
import ninja.Result;
import ninja.bodyparser.BodyParserEngineManager;
import ninja.params.ParamParsers;
import ninja.servlet.async.AsyncStrategy;
import ninja.servlet.async.AsyncStrategyFactoryHolder;
import ninja.session.FlashScope;
import ninja.session.Session;
import ninja.uploads.FileItem;
import ninja.uploads.FileItemProvider;
import ninja.uploads.FileProvider;
import ninja.uploads.NoFileItemProvider;
import ninja.utils.HttpHeaderUtils;
import ninja.utils.NinjaConstant;
import ninja.utils.NinjaProperties;
import ninja.utils.ResponseStreams;
import ninja.validation.Validation;
import org.apache.commons.fileupload.FileItemIterator;
import org.apache.commons.fileupload.FileItemStream;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.fileupload.util.Streams;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import com.google.inject.Inject;
import com.google.inject.Injector;
import ninja.utils.ResultHandler;

/**
 * Ninja context for servlet environments.
 *
 * When modifying functionality for this class please carefully consider adding
 * it to <code>AbstractContext</code> first.  For example, instead of relying on
 * <code>httpServletRequest.getHeader()</code> you could reuse the existing
 * <code>this.getHeader()</code> and be able to implement your feature entirely
 * in <code>AbstractContext</code>.
 */
public class NinjaServletContext extends AbstractContext {

    static final private Logger logger = LoggerFactory.getLogger(NinjaServletContext.class);

    private final ResultHandler resultHandler;

    private ServletContext servletContext;

    private HttpServletRequest httpServletRequest;

    private HttpServletResponse httpServletResponse;

    private AsyncStrategy asyncStrategy;

    private final Object asyncLock = new Object();

    private boolean formFieldsProcessed = false;

    private Map<String, List<String>> formFieldsMap;

    private Map<String, List<FileItem>> fileFieldsMap;

    @Inject
    public NinjaServletContext(BodyParserEngineManager bodyParserEngineManager, FlashScope flashScope, NinjaProperties ninjaProperties, ResultHandler resultHandler, Session session, Validation validation, Injector injector, ParamParsers paramParsers) {
        super(bodyParserEngineManager, flashScope, ninjaProperties, session, validation, injector, paramParsers);
        this.resultHandler = resultHandler;
    }

    public void init(ServletContext servletContext, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    @Override
    public String getRequestUri() {
        return httpServletRequest.getRequestURI();
    }

    @Override
    public String getRequestParameterString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHostname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getParameter(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getParameterValues(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getScheme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRealRemoteAddr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getAttribute(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAttribute(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FileItem getParameterAsFileItem(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FileItem> getParameterAsFileItems(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<FileItem>> getParameterFileItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String[]> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHeader(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getHeaders(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<String>> getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cookie getCookie(String cookieName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasCookie(String cookieName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Cookie> getCookies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCookie(Cookie cookie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void returnResultAsync(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handleAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result controllerReturned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream getInputStream() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BufferedReader getReader() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ResponseStreams finalizeHeaders(Result result, Boolean handleFlashAndSessionCookie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRequestContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMultipart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FileItemIterator getFileItemIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String performGetRequestPath() {
        // http://stackoverflow.com/questions/966077/java-reading-undecoded-url-from-servlet
        // this one is unencoded:
        String unencodedContextPath = httpServletRequest.getContextPath();
        // this one is unencoded, too, but may containt the context:
        String fullUnencodedUri = httpServletRequest.getRequestURI();
        String result = fullUnencodedUri.substring(unencodedContextPath.length());
        return result;
    }

    /**
     * When a servlet engine gets a content type like: "application/json" it
     * assumes a default encoding of iso-xxxxx.
     *
     * That is not what Ninja does (and is not consistent with default encodings
     * of application/json and application/xml).
     *
     * Therefore we'll set utf-8 as request encoding if it is not set.
     */
    private void enforceCorrectEncodingOfRequest() {
        String charset = NinjaConstant.UTF_8;
        String contentType = getHeader(CONTENT_TYPE);
        if (contentType != null) {
            charset = HttpHeaderUtils.getCharsetOfContentTypeOrUtf8(contentType);
        }
        try {
            httpServletRequest.setCharacterEncoding(charset);
        } catch (UnsupportedEncodingException e) {
            logger.error("Server does not support charset of content type: " + contentType);
        }
    }

    public ServletContext getServletContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpServletRequest getHttpServletRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HttpServletResponse getHttpServletResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void processFormFields() {
        if (formFieldsProcessed)
            return;
        formFieldsProcessed = true;
        // return if not multipart
        if (!ServletFileUpload.isMultipartContent(httpServletRequest))
            return;
        // get fileProvider from route method/class, or defaults to an injected one
        // if none injected, then we do not process form fields this way and let the user
        // call classic getFileItemIterator() by himself
        FileProvider fileProvider = null;
        if (route != null) {
            if (fileProvider == null) {
                fileProvider = route.getControllerMethod().getAnnotation(FileProvider.class);
            }
            if (fileProvider == null) {
                fileProvider = route.getControllerClass().getAnnotation(FileProvider.class);
            }
        }
        // get file item provider from file provider or default one
        FileItemProvider fileItemProvider = null;
        if (fileProvider == null) {
            fileItemProvider = injector.getInstance(FileItemProvider.class);
        } else {
            fileItemProvider = injector.getInstance(fileProvider.value());
        }
        if (fileItemProvider instanceof NoFileItemProvider)
            return;
        // Initialize maps and other constants
        ArrayListMultimap<String, String> formMap = ArrayListMultimap.create();
        ArrayListMultimap<String, FileItem> fileMap = ArrayListMultimap.create();
        // Include any query string parameters as part of "formMap"
        final Map<String, String[]> parameterMap = this.httpServletRequest.getParameterMap();
        if (parameterMap != null) {
            parameterMap.forEach((parameter, values) -> {
                for (String value : values) {
                    formMap.put(parameter, value);
                }
            });
        }
        // This is the iterator we can use to iterate over the contents of the request.
        try {
            FileItemIterator fileItemIterator = getFileItemIterator();
            while (fileItemIterator.hasNext()) {
                FileItemStream item = fileItemIterator.next();
                if (item.isFormField()) {
                    String charset = NinjaConstant.UTF_8;
                    String contentType = item.getContentType();
                    if (contentType != null) {
                        charset = HttpHeaderUtils.getCharsetOfContentTypeOrUtf8(contentType);
                    }
                    // save the form field for later use from getParameter
                    String value = Streams.asString(item.openStream(), charset);
                    formMap.put(item.getFieldName(), value);
                } else {
                    // process file as input stream and save for later use in getParameterAsFile or getParameterAsInputStream
                    FileItem fileItem = fileItemProvider.create(item);
                    fileMap.put(item.getFieldName(), fileItem);
                }
            }
        } catch (FileUploadException | IOException e) {
            throw new RuntimeException("Failed to parse multipart request data", e);
        }
        // convert both multimap<K,V> to map<K,List<V>>
        formFieldsMap = toUnmodifiableMap(formMap);
        fileFieldsMap = toUnmodifiableMap(fileMap);
    }

    /**
     * Utility method to convert a Guava Multimap to an unmodifiable Map that
     * uses a List<T> as a value. Optimized for the case where values are already
     * internally stored as a List<T> (e.g. ArrayListMultimap).
     * @param <T> The value type
     * @param multimap The multimap to convert from
     * @return The unmodifiable converted map
     */
    private <T> Map<String, List<T>> toUnmodifiableMap(Multimap<String, T> multimap) {
        Map<String, List<T>> map = new HashMap<>(multimap.size());
        for (Entry<String, Collection<T>> entry : multimap.asMap().entrySet()) {
            Collection<T> value = entry.getValue();
            if (value == null) {
                Collections.emptyList();
            } else if (value instanceof List) {
                map.put(entry.getKey(), (List<T>) value);
            } else {
                map.put(entry.getKey(), new ArrayList<>(value));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    @Override
    public void cleanup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
