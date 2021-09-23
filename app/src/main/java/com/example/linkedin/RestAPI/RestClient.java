package com.example.linkedin.RestAPI;

import java.io.IOException;
import java.security.cert.CertificateException;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RestClient {

//	public static final String BASE_URL = "https://10.0.2.2:8181/";
	public static final String BASE_URL = "http://10.0.2.2:8080/";
	private static Retrofit retrofit = null;
	private static String userJWT;

	public static void setJWT(String JWT) {
		userJWT = JWT;
	}

	public static Retrofit getClient() {
		if (retrofit == null) {

			HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
			logging.setLevel(HttpLoggingInterceptor.Level.BODY);

			OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
			httpClient.addInterceptor(logging);

			OkHttpClient.Builder unsafeOkHttpClient = getUnsafeOkHttpClient();

			//userJWT = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJwb3N0bWFuIiwiZXhwIjoxNjMyOTM3NDAzfQ.F5hLwK1d4QH3pvwB_s9J6-RkXh5KPmwOCqYRdvkpY5iVQZI5sXazuN3D-w4Vr5V-OEsyVDDiE1m0g2qzfJN2EQ";
			userJWT = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhbGJlcnRvMUBnbWFpbC5jb20iLCJleHAiOjE2MzI5Njg3MTh9.-jy2i6retAWTcY9oBcytiNaLh9JtXpgVVohXTU28TgnwO1V9GB3j1HP1mIL4qrdSokYq8lENxCJMhpjjQ6Jyjw";
			unsafeOkHttpClient.addInterceptor(new Interceptor() {
				@Override
				public Response intercept(Chain chain) throws IOException {
					Request newRequest  = chain.request().newBuilder()
							.addHeader("Authorization", "Bearer " + userJWT)
							.build();
					return chain.proceed(newRequest);
				}
			});

			retrofit = new Retrofit.Builder()
					.baseUrl(BASE_URL)
					.addConverterFactory(GsonConverterFactory.create())
					.client(unsafeOkHttpClient.build())
//					.client(httpClient.build())
					.build();
		}
		return retrofit;
	}

	public static OkHttpClient.Builder getUnsafeOkHttpClient() {
		try {
			// Create a trust manager that does not validate certificate chains
			final TrustManager[] trustAllCerts = new TrustManager[]{
					new X509TrustManager() {
						@Override
						public void checkClientTrusted(java.security.cert.X509Certificate[] chain, String authType) throws CertificateException {
						}

						@Override
						public void checkServerTrusted(java.security.cert.X509Certificate[] chain, String authType) throws CertificateException {
						}

						@Override
						public java.security.cert.X509Certificate[] getAcceptedIssuers() {
							return new java.security.cert.X509Certificate[]{};
						}
					}
			};

			// Install the all-trusting trust manager
			final SSLContext sslContext = SSLContext.getInstance("SSL");
			sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

			// Create an ssl socket factory with our all-trusting manager
			final SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();

			OkHttpClient.Builder builder = new OkHttpClient.Builder();
			builder.sslSocketFactory(sslSocketFactory, (X509TrustManager) trustAllCerts[0]);
			builder.hostnameVerifier(new HostnameVerifier() {
				@Override
				public boolean verify(String hostname, SSLSession session) {
					return true;
				}
			});
			return builder;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

}