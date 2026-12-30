package bankware.corebanking.service;

import java.io.IOException;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;

import org.apache.commons.lang.exception.ExceptionUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.config.SocketConfig;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.TrustSelfSignedStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.ssl.SSLContextBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("deprecation")
public class AfsHttpClient implements HttpClient {

	private static final Logger logger = LoggerFactory.getLogger(AfsHttpClient.class);
	private static final class Singleton {
		private static final AfsHttpClient afsHttpClient = new AfsHttpClient();
	}
	public static AfsHttpClient getInstance() {
		return Singleton.afsHttpClient;
	}

	private CloseableHttpClient closeableHttpClient;

	public AfsHttpClient() {
		super();
		// TODO Auto-generated constructor stub
		if (logger.isInfoEnabled()) {
			logger.info("AfsHttpClient");
		}
		Properties properties = AfsUtils.newProperties("AfsHttpClient.xml");
		if (logger.isInfoEnabled()) {
			Set<String> propertyNameSet = new TreeSet<String>(properties.stringPropertyNames());
			for (String propertyName : propertyNameSet) {
				logger.info("afsHttpClient.{} = {}", propertyName, System.getProperty("afsHttpClient." + propertyName, properties.getProperty(propertyName)));
			}
		}
		int soTimeout = NumberUtils.toInt(System.getProperty("afsHttpClient.soTimeout", properties.getProperty("soTimeout", "63000")));
		int maxConnTotal = NumberUtils.toInt(System.getProperty("afsHttpClient.maxConnTotal", properties.getProperty("maxConnTotal", "20")));
		int maxConnPerRoute = NumberUtils.toInt(System.getProperty("afsHttpClient.maxConnPerRoute", properties.getProperty("maxConnPerRoute", "2")));
		HttpClientBuilder httpClientBuilder = HttpClients.custom();
		httpClientBuilder.setSSLHostnameVerifier(NoopHostnameVerifier.INSTANCE);
		try {
			httpClientBuilder.setSSLContext(SSLContextBuilder.create().loadTrustMaterial(new TrustSelfSignedStrategy()).build());
		}
		catch (Throwable t) {
			// TODO Auto-generated catch block
			if (logger.isErrorEnabled()) {
				logger.error(ExceptionUtils.getMessage(t), t);
			}
		}
		httpClientBuilder.setDefaultSocketConfig(SocketConfig.custom()
			.setSoKeepAlive(true)
			.setSoLinger(0)
			.setSoReuseAddress(true)
			.setSoTimeout(soTimeout)
			.setTcpNoDelay(true)
		.build());
		httpClientBuilder.setMaxConnTotal(maxConnTotal);
		httpClientBuilder.setMaxConnPerRoute(maxConnPerRoute);
		closeableHttpClient = httpClientBuilder.build();
	}

	@Override
	public HttpParams getParams() {
		// TODO Auto-generated method stub
		return closeableHttpClient.getParams();
	}

	@Override
	public ClientConnectionManager getConnectionManager() {
		// TODO Auto-generated method stub
		return closeableHttpClient.getConnectionManager();
	}

	@Override
	public HttpResponse execute(HttpUriRequest paramHttpUriRequest) throws IOException, ClientProtocolException {
		// TODO Auto-generated method stub
		return closeableHttpClient.execute(paramHttpUriRequest);
	}

	@Override
	public HttpResponse execute(HttpUriRequest paramHttpUriRequest, HttpContext paramHttpContext) throws IOException, ClientProtocolException {
		// TODO Auto-generated method stub
		return closeableHttpClient.execute(paramHttpUriRequest, paramHttpContext);
	}

	@Override
	public HttpResponse execute(HttpHost paramHttpHost, HttpRequest paramHttpRequest) throws IOException, ClientProtocolException {
		// TODO Auto-generated method stub
		return closeableHttpClient.execute(paramHttpHost, paramHttpRequest);
	}

	@Override
	public HttpResponse execute(HttpHost paramHttpHost, HttpRequest paramHttpRequest, HttpContext paramHttpContext) throws IOException, ClientProtocolException {
		// TODO Auto-generated method stub
		return closeableHttpClient.execute(paramHttpHost, paramHttpRequest, paramHttpContext);
	}

	@Override
	public <T> T execute(HttpUriRequest paramHttpUriRequest, ResponseHandler<? extends T> paramResponseHandler) throws IOException, ClientProtocolException {
		// TODO Auto-generated method stub
		return closeableHttpClient.execute(paramHttpUriRequest, paramResponseHandler);
	}

	@Override
	public <T> T execute(HttpUriRequest paramHttpUriRequest, ResponseHandler<? extends T> paramResponseHandler, HttpContext paramHttpContext) throws IOException, ClientProtocolException {
		// TODO Auto-generated method stub
		return closeableHttpClient.execute(paramHttpUriRequest, paramResponseHandler, paramHttpContext);
	}

	@Override
	public <T> T execute(HttpHost paramHttpHost, HttpRequest paramHttpRequest, ResponseHandler<? extends T> paramResponseHandler) throws IOException, ClientProtocolException {
		// TODO Auto-generated method stub
		return closeableHttpClient.execute(paramHttpHost, paramHttpRequest, paramResponseHandler);
	}

	@Override
	public <T> T execute(HttpHost paramHttpHost, HttpRequest paramHttpRequest, ResponseHandler<? extends T> paramResponseHandler, HttpContext paramHttpContext) throws IOException, ClientProtocolException {
		// TODO Auto-generated method stub
		return closeableHttpClient.execute(paramHttpHost, paramHttpRequest, paramResponseHandler, paramHttpContext);
	}

}
