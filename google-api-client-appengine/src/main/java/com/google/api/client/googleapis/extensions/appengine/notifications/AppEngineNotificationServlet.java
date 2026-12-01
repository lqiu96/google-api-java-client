/*
 * Copyright 2013 Google Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
 * in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License
 * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied. See the License for the specific language governing permissions and limitations under
 * the License.
 */

package com.google.api.client.googleapis.extensions.appengine.notifications;

import com.google.api.client.extensions.appengine.datastore.AppEngineDataStoreFactory;
import com.google.api.client.googleapis.extensions.servlet.notifications.WebhookUtils;
import com.google.api.client.util.Beta;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * {@link Beta} <br>
 * Thread-safe Webhook App Engine Servlet to receive notifications.
 *
 * <p>In order to use this servlet you need to register the servlet in your web.xml. You may
 * optionally extend {@link AppEngineNotificationServlet} with custom behavior.
 *
 * <p>It is a simple wrapper around {@link
 * com.google.api.client.googleapis.extensions.servlet.notifications.WebhookUtils#processWebhookNotification(javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,com.google.api.client.util.store.DataStoreFactory)}
 * that uses {@link AppEngineDataStoreFactory#getDefaultInstance()}, so you may alternatively call
 * that method instead from your {@link HttpServlet#doPost} with no loss of functionality. <b>Sample
 * web.xml setup:</b>
 *
 * <pre><code>
 * &lt;servlet&gt;
 * &lt;servlet-name&gt;AppEngineNotificationServlet&lt;/servlet-name&gt;
 * &lt;servlet-class&gt;com.google.api.client.googleapis.extensions.appengine.notifications.AppEngineNotificationServlet&lt;/servlet-class&gt;
 * &lt;/servlet&gt;
 * &lt;servlet-mapping&gt;
 * &lt;servlet-name&gt;AppEngineNotificationServlet&lt;/servlet-name&gt;
 * &lt;url-pattern&gt;/notifications&lt;/url-pattern&gt;
 * &lt;/servlet-mapping&gt;
 * </code></pre>
 *
 * @author Yaniv Inbar
 * @since 1.16
 */
@Beta
public class AppEngineNotificationServlet extends HttpServlet {

  private static final long serialVersionUID = 1L;

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    WebhookUtils.processWebhookNotification(
        req, resp, AppEngineDataStoreFactory.getDefaultInstance());
  }
}
